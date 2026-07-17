package com.example.tokenplatform.channel.dto;
import jakarta.validation.constraints.*;
public final class ChannelDtos {private ChannelDtos(){}public record Save(@NotNull Long modelId,@NotBlank String channelCode,@NotBlank String channelName,@NotBlank String providerModelName,String baseUrl,String apiKey,@Min(0)Integer priority,@Min(0)Integer weight,@Min(1)Integer maxConcurrency,@Min(1)Integer timeoutSeconds,@Min(0)Integer retryCount){}public record View(Long id,Long modelId,String channelCode,String channelName,String providerModelName,String baseUrl,Integer priority,Integer weight,Integer maxConcurrency,Integer timeoutSeconds,Integer retryCount,String healthStatus,Boolean enabled,boolean configured,String maskedApiKey){}public record Status(boolean enabled){} }

