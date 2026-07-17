#!/usr/bin/env sh
set -eu
for url in http://localhost/healthz http://localhost/actuator/health; do
  echo "Checking $url"
  curl --fail --silent --show-error --retry 20 --retry-delay 3 "$url" >/dev/null
done
docker compose ps
echo "Health checks passed"

