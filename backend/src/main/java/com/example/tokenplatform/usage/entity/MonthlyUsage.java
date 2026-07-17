package com.example.tokenplatform.usage.entity;
import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="tp_monthly_usage") @Getter @Setter @NoArgsConstructor public class MonthlyUsage { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; String usageMonth; Long projectId; Long apiKeyId; Long modelId; @Column(unique=true) String dimensionKey; Long requestCount=0L; Long successCount=0L; Long failedCount=0L; Long promptTokens=0L; Long completionTokens=0L; Long totalTokens=0L; BigDecimal totalCost=BigDecimal.ZERO; String currency; Instant updatedAt; }

