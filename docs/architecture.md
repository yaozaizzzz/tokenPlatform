# Architecture

管理请求使用 JWT，模型请求只接受 `sk-tp-*`。网关按 API Key→项目→别名/模型→项目授权→RPM→并发→额度顺序校验。非流式响应读取 usage 后结算；流式响应逐个 DataBuffer 转发，解析最终 usage，并在 complete、error 或 cancel 信号中释放并发计数。MySQL 保存审计账本，Redis Lua 保证 RPM 和并发原子性。

