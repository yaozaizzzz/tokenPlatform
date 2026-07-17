package com.example.tokenplatform.project.dto;
import jakarta.validation.constraints.*;import java.math.BigDecimal;import java.util.List;
public final class ProjectDtos {private ProjectDtos(){} public record Save(@NotBlank @Pattern(regexp="[A-Za-z0-9_-]+")String projectCode,@NotBlank String projectName,String description,@NotNull Long ownerUserId,@Min(0)Long monthlyTokenLimit,@DecimalMin("0")BigDecimal monthlyCostLimit,String currency){}public record Status(@Pattern(regexp="ENABLED|DISABLED")String status){}public record Member(@NotNull Long userId,@Pattern(regexp="OWNER|MANAGER|MEMBER")String memberRole){}public record Models(List<Long> modelIds){} }

