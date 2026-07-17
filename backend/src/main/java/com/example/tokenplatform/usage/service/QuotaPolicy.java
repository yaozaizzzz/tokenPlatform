package com.example.tokenplatform.usage.service;
import java.math.BigDecimal;import org.springframework.stereotype.Component;
@Component public class QuotaPolicy {public boolean exceeded(long tokenLimit,long usedTokens,BigDecimal costLimit,BigDecimal usedCost){return tokenLimit>0&&usedTokens>=tokenLimit||costLimit!=null&&costLimit.signum()>0&&usedCost.compareTo(costLimit)>=0;}}

