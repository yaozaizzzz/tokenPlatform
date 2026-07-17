package com.example.tokenplatform.model.dto;
import jakarta.validation.constraints.*;import java.math.BigDecimal;
public final class ModelDtos {private ModelDtos(){}public record Save(@NotBlank String modelCode,@NotBlank String displayName,@NotBlank String provider,@Pattern(regexp="CHAT|EMBEDDING|RERANK|IMAGE|AUDIO")String modelType,@Positive Long contextWindow,@Positive Long maxOutputTokens,@DecimalMin("0")BigDecimal inputPricePerMillion,@DecimalMin("0")BigDecimal outputPricePerMillion,String currency){}public record Status(boolean enabled){} }

