# Acceptance Test

全新环境执行：

```bash
docker compose down -v
cp .env.example .env
docker compose up -d --build
bash scripts/health-check.sh
bash scripts/smoke-test.sh
cd backend && mvn test
cd ../frontend && npm install && npm run type-check && npm run build
```

冒烟脚本验证入口、健康检查、登录、项目、模型授权、Key 创建、模型列表、非流式、流式 `[DONE]`、Token=15、日志和看板。测试完全使用本地 Mock，不调用付费 API。

