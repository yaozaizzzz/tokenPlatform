import http from 'node:http'
const sendJson=(res,status,data)=>{res.writeHead(status,{'content-type':'application/json'});res.end(JSON.stringify(data))}
const server=http.createServer((req,res)=>{
  if(req.url==='/health'){return sendJson(res,200,{status:'ok'})}
  if(req.method==='GET'&&req.url==='/v1/models')return sendJson(res,200,{object:'list',data:[{id:'mock-model',object:'model',owned_by:'local'}]})
  if(req.method==='POST'&&req.url==='/v1/embeddings'){return sendJson(res,200,{object:'list',model:'mock-model',data:[{object:'embedding',index:0,embedding:[0.1,0.2,0.3]}],usage:{prompt_tokens:3,total_tokens:3}})}
  if(req.method!=='POST'||req.url!=='/v1/chat/completions')return sendJson(res,404,{error:{message:'Not found'}})
  let body='';req.on('data',c=>body+=c);req.on('end',()=>{
    let input={};try{input=JSON.parse(body)}catch{return sendJson(res,400,{error:{message:'Invalid JSON',type:'invalid_request_error',code:'invalid_json'}})}
    if(input.stream){res.writeHead(200,{'content-type':'text/event-stream','cache-control':'no-cache','connection':'keep-alive'});const chunks=['mock ','response'];let i=0;const timer=setInterval(()=>{if(i<chunks.length){res.write(`data: ${JSON.stringify({id:'chatcmpl_mock',object:'chat.completion.chunk',created:0,model:'mock-model',choices:[{index:0,delta:{content:chunks[i++]},finish_reason:null}]})}\n\n`)}else{res.write(`data: ${JSON.stringify({id:'chatcmpl_mock',object:'chat.completion.chunk',created:0,model:'mock-model',choices:[{index:0,delta:{},finish_reason:'stop'}],usage:{prompt_tokens:10,completion_tokens:5,total_tokens:15}})}\n\ndata: [DONE]\n\n`);clearInterval(timer);res.end()}},80);res.on('close',()=>clearInterval(timer));return}
    sendJson(res,200,{id:'chatcmpl_mock',object:'chat.completion',created:0,model:'mock-model',choices:[{index:0,message:{role:'assistant',content:'mock response'},finish_reason:'stop'}],usage:{prompt_tokens:10,completion_tokens:5,total_tokens:15}})
  })
})
server.listen(Number(process.env.PORT||8000),'0.0.0.0')
