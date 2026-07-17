package com.example.tokenplatform.channel.entity;
import jakarta.persistence.*;import lombok.*;import java.time.Instant;
@Entity @Table(name="tp_model_channel") @Getter @Setter @NoArgsConstructor public class ModelChannel { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; Long modelId; @Column(unique=true) String channelCode; String channelName; String providerModelName; String baseUrl; @Column(columnDefinition="TEXT") String apiKeyCiphertext; String apiKeyMasked; Integer priority=100; Integer weight=100; Integer maxConcurrency=10; Integer timeoutSeconds=300; Integer retryCount=2; String healthStatus="UNKNOWN"; Boolean enabled=true; Instant lastCheckAt; Instant createdAt; Instant updatedAt; }

