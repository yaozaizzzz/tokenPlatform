package com.example.tokenplatform.common;
import java.util.UUID;
import org.slf4j.MDC;
public final class RequestIds { private RequestIds(){} public static String create(){return "req_"+UUID.randomUUID().toString().replace("-","");} public static String current(){return MDC.get("requestId")==null?create():MDC.get("requestId");} }

