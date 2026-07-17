#!/usr/bin/env sh
set -eu
BASE=${BASE_URL:-http://localhost}
TMP=${TMPDIR:-/tmp}/token-platform-smoke-$$
mkdir -p "$TMP"
trap 'rm -rf "$TMP"' EXIT
json_field(){ python -c "import json,sys; d=json.load(sys.stdin); print($1)"; }
echo "[1/10] Nginx and backend health"
curl -fsS "$BASE/healthz" >/dev/null
curl -fsS "$BASE/actuator/health" | grep -q '"status":"UP"'
echo "[2/10] Administrator login"
LOGIN=$(curl -fsS "$BASE/api/auth/login" -H 'Content-Type: application/json' -d '{"username":"admin","password":"admin123456"}')
JWT=$(printf '%s' "$LOGIN" | json_field "d['data']['accessToken']")
AUTH="Authorization: Bearer $JWT"
STAMP=$(date +%s)
echo "[3/10] Create project"
PROJECT=$(curl -fsS "$BASE/api/projects" -H "$AUTH" -H 'Content-Type: application/json' -d "{\"projectCode\":\"smoke-$STAMP\",\"projectName\":\"Smoke Test\",\"ownerUserId\":1,\"monthlyTokenLimit\":100000,\"monthlyCostLimit\":100,\"currency\":\"CNY\"}")
PROJECT_ID=$(printf '%s' "$PROJECT" | json_field "d['data']['id']")
echo "[4/10] Find initialized mock model"
MODELS=$(curl -fsS "$BASE/api/models?page=0&size=200" -H "$AUTH")
MODEL_ID=$(printf '%s' "$MODELS" | json_field "next(x['id'] for x in d['data']['content'] if x['modelCode']=='mock-model')")
echo "[5/10] Authorize model"
curl -fsS -X PUT "$BASE/api/projects/$PROJECT_ID/models" -H "$AUTH" -H 'Content-Type: application/json' -d "{\"modelIds\":[$MODEL_ID]}" >/dev/null
echo "[6/10] Create platform API Key"
KEY_RESPONSE=$(curl -fsS "$BASE/api/api-keys" -H "$AUTH" -H 'Content-Type: application/json' -d "{\"keyName\":\"smoke\",\"projectId\":$PROJECT_ID,\"monthlyTokenLimit\":1000,\"monthlyCostLimit\":10,\"rpmLimit\":60,\"concurrencyLimit\":3}")
API_KEY=$(printf '%s' "$KEY_RESPONSE" | json_field "d['data']['apiKey']")
KEY_AUTH="Authorization: Bearer $API_KEY"
echo "[7/10] OpenAI models"
curl -fsS "$BASE/v1/models" -H "$KEY_AUTH" | grep -q 'mock-model'
echo "[8/10] Non-streaming mock completion"
CHAT=$(curl -fsS "$BASE/v1/chat/completions" -H "$KEY_AUTH" -H 'Content-Type: application/json' -d '{"model":"mock-model","messages":[{"role":"user","content":"hello"}],"stream":false}')
printf '%s' "$CHAT" | grep -q 'mock response'
printf '%s' "$CHAT" | grep -q '"total_tokens":15'
echo "[9/10] Streaming mock completion"
curl -fsSN "$BASE/v1/chat/completions" -H "$KEY_AUTH" -H 'Content-Type: application/json' -d '{"model":"mock-model","messages":[{"role":"user","content":"hello"}],"stream":true,"stream_options":{"include_usage":true}}' | grep -q '\[DONE\]'
echo "[10/10] Logs and dashboard"
curl -fsS "$BASE/api/request-logs?page=0&size=20&projectId=$PROJECT_ID" -H "$AUTH" | grep -q 'SUCCESS'
curl -fsS "$BASE/api/dashboard/summary" -H "$AUTH" | grep -q 'todayRequests'
echo "Smoke test passed"

