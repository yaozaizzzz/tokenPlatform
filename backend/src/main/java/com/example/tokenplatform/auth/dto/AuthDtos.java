package com.example.tokenplatform.auth.dto;
import jakarta.validation.constraints.NotBlank;
public final class AuthDtos {private AuthDtos(){} public record LoginRequest(@NotBlank String username,@NotBlank String password){} public record RefreshRequest(@NotBlank String refreshToken){} public record TokenResponse(String accessToken,String refreshToken,long expiresIn){} public record Me(Long id,String username,String displayName,String role){} }

