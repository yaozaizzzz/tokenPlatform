package com.example.tokenplatform.model.entity;
import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="tp_model") @Getter @Setter @NoArgsConstructor public class Model { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @Column(unique=true) String modelCode; String displayName; String provider; String modelType; Long contextWindow; Long maxOutputTokens; BigDecimal inputPricePerMillion=BigDecimal.ZERO; BigDecimal outputPricePerMillion=BigDecimal.ZERO; String currency="CNY"; Boolean enabled=true; Instant createdAt; Instant updatedAt; }

