package com.example.tokenplatform.common;
import jakarta.validation.ConstraintViolationException;
import java.time.OffsetDateTime;
import java.util.Map;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.springframework.http.*;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 private static final Logger log=LoggerFactory.getLogger(GlobalExceptionHandler.class);
 @ExceptionHandler(BusinessException.class) ResponseEntity<?> business(BusinessException e){return ResponseEntity.status(e.status()).body(new ApiResponse<>(e.code(),e.getMessage(),null,RequestIds.current(),OffsetDateTime.now()));}
 @ExceptionHandler({MethodArgumentNotValidException.class,ConstraintViolationException.class}) ResponseEntity<?> validation(Exception e){return ResponseEntity.badRequest().body(new ApiResponse<>(40000,"参数校验失败",null,RequestIds.current(),OffsetDateTime.now()));}
 @ExceptionHandler(Exception.class) ResponseEntity<?> unknown(Exception e){log.error("Unhandled request error requestId={}",RequestIds.current(),e);return ResponseEntity.status(500).body(new ApiResponse<>(50000,"内部服务错误",null,RequestIds.current(),OffsetDateTime.now()));}
 public static Map<String,Object> openAiError(String message,String type,String code){return Map.of("error",Map.of("message",message,"type",type,"param","","code",code));}
}

