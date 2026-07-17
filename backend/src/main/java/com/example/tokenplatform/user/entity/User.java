package com.example.tokenplatform.user.entity;
import jakarta.persistence.*;import lombok.*;import java.time.Instant;
@Entity @Table(name="tp_user") @Getter @Setter @NoArgsConstructor
public class User { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @Column(nullable=false,unique=true) String username; @Column(name="password_hash",nullable=false) String passwordHash; String displayName; String email; String department; @Column(nullable=false) String role; @Column(nullable=false) String status; Instant lastLoginAt; @Column(nullable=false) Instant createdAt; @Column(nullable=false) Instant updatedAt; }

