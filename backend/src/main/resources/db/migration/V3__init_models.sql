INSERT INTO tp_model(model_code,display_name,provider,model_type,context_window,max_output_tokens,input_price_per_million,output_price_per_million,currency,enabled,created_at,updated_at)
VALUES ('mock-model','本地 Mock 模型','MOCK','CHAT',32768,4096,1.00000000,2.00000000,'CNY',TRUE,UTC_TIMESTAMP(6),UTC_TIMESTAMP(6)),
('deepseek-chat','DeepSeek Chat','DEEPSEEK','CHAT',65536,8192,0,0,'CNY',TRUE,UTC_TIMESTAMP(6),UTC_TIMESTAMP(6));
INSERT INTO tp_model_alias(alias_code,model_id,project_id,enabled,created_at,updated_at)
SELECT 'company-default',id,NULL,TRUE,UTC_TIMESTAMP(6),UTC_TIMESTAMP(6) FROM tp_model WHERE model_code='mock-model';

