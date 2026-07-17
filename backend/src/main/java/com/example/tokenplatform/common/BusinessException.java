package com.example.tokenplatform.common;
import org.springframework.http.HttpStatus;
public class BusinessException extends RuntimeException { private final int code; private final HttpStatus status; private final String openAiCode; public BusinessException(int code,HttpStatus status,String message,String openAiCode){super(message);this.code=code;this.status=status;this.openAiCode=openAiCode;} public int code(){return code;} public HttpStatus status(){return status;} public String openAiCode(){return openAiCode;} }

