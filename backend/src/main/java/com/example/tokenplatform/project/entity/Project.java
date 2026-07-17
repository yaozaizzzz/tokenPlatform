package com.example.tokenplatform.project.entity;
import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="tp_project") @Getter @Setter @NoArgsConstructor
public class Project { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @Column(nullable=false,unique=true) String projectCode; @Column(nullable=false) String projectName; String description; @Column(nullable=false) Long ownerUserId; @Column(nullable=false) Long monthlyTokenLimit=0L; @Column(nullable=false) BigDecimal monthlyCostLimit=BigDecimal.ZERO; @Column(nullable=false) String currency="CNY"; @Column(nullable=false) String status="ENABLED"; @Column(nullable=false) Instant createdAt; @Column(nullable=false) Instant updatedAt; }

