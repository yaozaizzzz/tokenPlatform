# Database

Flyway `V1` 建立用户、项目、成员、API Key、模型、渠道、授权、别名、请求日志和月度汇总；`V2` 写入 BCrypt 管理员；`V3` 写入 Mock/DeepSeek 模型与全局别名。所有业务时间由应用按 UTC 写入，费用为 `DECIMAL(20,8)`。Prompt 和回复不入库，只保存请求体 SHA-256。

