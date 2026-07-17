# API

管理 API 位于 `/api`，统一返回 `{code,message,data,requestId,timestamp}`。认证端点为 `/api/auth/login|refresh|me|logout`；资源包括 users、projects、api-keys、models、channels、request-logs、dashboard 和 usage。OpenAI 接口 `/v1/models`、`/v1/chat/completions`、`/v1/embeddings` 保持 OpenAI 响应和错误结构，不使用管理包装。

