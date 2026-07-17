package com.example.tokenplatform.apikey.entity;
import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="tp_api_key") @Getter @Setter @NoArgsConstructor public class ApiKey { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; String keyName; String keyPrefix; @Column(unique=true) String keyHash; Long projectId; Long createdBy; Long monthlyTokenLimit=0L; BigDecimal monthlyCostLimit=BigDecimal.ZERO; Integer rpmLimit=60; Integer concurrencyLimit=10; Instant expiresAt; Instant lastUsedAt; String status="ENABLED"; Instant createdAt; Instant updatedAt; }

