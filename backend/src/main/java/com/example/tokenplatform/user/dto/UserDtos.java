package com.example.tokenplatform.user.dto;
import jakarta.validation.constraints.*;
public final class UserDtos {private UserDtos(){}public record Save(@NotBlank String username,String displayName,@Email String email,String department,@Pattern(regexp="ADMIN|USER")String role,String password){}public record Status(@Pattern(regexp="ENABLED|DISABLED")String status){}public record Reset(@Size(min=8,max=128)String password){}public record View(Long id,String username,String displayName,String email,String department,String role,String status){} }

