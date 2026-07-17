# Token Platform

公司内部大模型 Token 聚合平台。它向业务系统提供 OpenAI 兼容接口，在请求进入 LiteLLM 前完成平台 API Key、项目模型权限、RPM、并发和月度额度校验，并记录 Token、费用、耗时与审计日志。项目可离线使用内置 Mock LLM 完成全链路验收，不需要付费模型 Key。

## 架构

```text
Client -> Nginx :80 -> Spring Boot :8080 -> LiteLLM :4000 -> Mock/Provider
                         |       |
                       MySQL   Redis
Browser -> Vue/Nginx -> Admin API
Prometheus/Grafana (optional monitoring profile)
```

Spring Boot 管理身份、权限、额度、日志和费用；LiteLLM 承担供应商协议适配、重试、路由、回退及上游流式传输。MySQL 是最终账本，Redis 是限流、并发与月度消费缓存。

## 技术与版本

- Java 21、Spring Boot 3.5.7、Maven 3.9.11
- MySQL 8.4.10、Redis 7.4.9、LiteLLM 1.77.7
- Vue 3.5.22、TypeScript 5.9.3、Vite 7.3.6、Element Plus 2.14.3、ECharts 6.1.0
- Nginx 1.29.1、Prometheus 3.6.0、Grafana 12.2.0

## 快速启动

要求 Docker Engine 24+ 和 Docker Compose v2。首次启动：

```bash
cd token-platform
cp .env.example .env
# 修改 .env 中所有 change_me 和示例密钥
docker compose up -d --build
bash scripts/health-check.sh
bash scripts/smoke-test.sh
```

入口为 `http://localhost`，OpenAPI 文档位于 `/swagger-ui.html`。默认管理员为 `admin / admin123456`。**首次登录后必须立即修改默认密码；生产环境不得保留示例 JWT、数据库、LiteLLM 和加密密钥。**

## 使用流程

登录后台后依次创建项目、模型（或使用 `mock-model`）、给项目授权模型，再创建 API Key。API Key 明文只在创建或轮换时显示一次，数据库仅保存 SHA-256；供应商渠道 Key 使用环境主密钥派生的 AES-256-GCM 加密保存。

真实供应商通过 `litellm/config.yaml` 配置，Key 只引用环境变量。例如设置 `DEEPSEEK_API_KEY` 后重建 LiteLLM。内部 OpenAI 兼容服务使用 `INTERNAL_MODEL_BASE_URL` 和 `INTERNAL_MODEL_API_KEY`，不得把真实密钥写入 YAML 或 Git。

## 调用示例

```bash
curl http://localhost/v1/chat/completions \
  -H "Authorization: Bearer sk-tp-xxx" \
  -H "Content-Type: application/json" \
  -d '{"model":"mock-model","messages":[{"role":"user","content":"你好"}],"stream":false}'

curl -N http://localhost/v1/chat/completions \
  -H "Authorization: Bearer sk-tp-xxx" \
  -H "Content-Type: application/json" \
  -d '{"model":"mock-model","messages":[{"role":"user","content":"你好"}],"stream":true,"stream_options":{"include_usage":true}}'
```

```python
from openai import OpenAI

client = OpenAI(api_key="sk-tp-xxx", base_url="http://localhost/v1")
response = client.chat.completions.create(
    model="mock-model",
    messages=[{"role": "user", "content": "你好"}],
)
print(response.choices[0].message.content)
print(response.usage)
```

## 测试与运维

```bash
cd backend && mvn test
cd ../frontend && npm install && npm run type-check && npm run build
cd .. && docker compose config
docker compose --profile monitoring up -d
docker compose logs -f backend litellm
docker compose down             # 停止，保留数据
docker compose down -v          # 删除持久化数据
```

日志默认 JSON 输出，不记录完整 Prompt、回复、JWT 或 Key。调用日志页面支持筛选和详情，用量页面可导出 CSV。Actuator 暴露 health、info、prometheus；外部 Nginx 仅允许内部地址访问 Actuator。

## 目录

```text
backend/       Spring Boot、Flyway、测试
frontend/      Vue 管理台与生产 Nginx 镜像
litellm/       LiteLLM 固定版本与模型路由
mock-llm/      本地非流式/SSE OpenAI Mock
nginx/         统一入口及 SSE 配置
monitoring/    Prometheus/Grafana 预留
scripts/       初始化、健康检查和冒烟验收
docs/          架构、API、数据库、部署与验收说明
```

## 常见问题与生产建议

- LiteLLM 不健康：检查 `LITELLM_MASTER_KEY` 与 `docker compose logs litellm`。
- 登录失败：全新数据卷的默认密码是 `admin123456`；旧卷不会被迁移脚本覆盖。
- SSE 延迟：确认没有在平台前增加响应缓冲；项目 Nginx 已对聊天接口关闭 buffering/cache。
- 生产部署应使用 Secret Manager/KMS、TLS、独立数据库账号、Redis ACL、入口 WAF、备份与恢复演练；将 refresh token 改为可撤销存储并轮换；对月度汇总增加消息队列/幂等重放；配置 LiteLLM 多副本和供应商真实回退；将 Grafana 接入企业 SSO 并为告警设置通知渠道。

