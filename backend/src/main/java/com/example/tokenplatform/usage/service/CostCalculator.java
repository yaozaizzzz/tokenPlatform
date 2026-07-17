package com.example.tokenplatform.usage.service;
import java.math.*;import org.springframework.stereotype.Service;
@Service public class CostCalculator {private static final BigDecimal MILLION=BigDecimal.valueOf(1_000_000);public Cost cost(long prompt,long completion,BigDecimal inputPrice,BigDecimal outputPrice){BigDecimal in=inputPrice.multiply(BigDecimal.valueOf(prompt)).divide(MILLION,8,RoundingMode.HALF_UP);BigDecimal out=outputPrice.multiply(BigDecimal.valueOf(completion)).divide(MILLION,8,RoundingMode.HALF_UP);return new Cost(in,out,in.add(out).setScale(8,RoundingMode.HALF_UP));}public record Cost(BigDecimal input,BigDecimal output,BigDecimal total){} }

