package com.example.tokenplatform.config;
import com.example.tokenplatform.common.RequestIds;import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import org.slf4j.MDC;import org.springframework.stereotype.Component;import org.springframework.web.filter.OncePerRequestFilter;
@Component public class RequestIdFilter extends OncePerRequestFilter { protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{String id=req.getHeader("X-Request-ID");if(id==null||!id.matches("[A-Za-z0-9_-]{8,64}"))id=RequestIds.create();MDC.put("requestId",id);MDC.put("traceId",id);res.setHeader("X-Request-ID",id);try{chain.doFilter(req,res);}finally{MDC.clear();}} }

