# Deployment

复制 `.env.example` 为 `.env` 并替换全部密钥，执行 `docker compose up -d --build`。MySQL/Redis 只在内部网络；唯一外部入口为 Nginx 80。生产应在负载均衡器启用 TLS，使用外部托管 MySQL/Redis、密钥管理系统、镜像签名、只读根文件系统与定期备份。

