package com.example.tokenplatform.common;
import java.time.OffsetDateTime;
public record ApiResponse<T>(int code,String message,T data,String requestId,OffsetDateTime timestamp){
 public static <T> ApiResponse<T> ok(T data){return new ApiResponse<>(0,"success",data,RequestIds.current(),OffsetDateTime.now());}
}

