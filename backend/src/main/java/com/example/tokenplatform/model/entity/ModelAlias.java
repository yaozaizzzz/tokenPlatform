package com.example.tokenplatform.model.entity;
import jakarta.persistence.*;import lombok.*;import java.time.Instant;
@Entity @Table(name="tp_model_alias") @Getter @Setter @NoArgsConstructor public class ModelAlias { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; String aliasCode; Long modelId; Long projectId; Boolean enabled; Instant createdAt; Instant updatedAt; }

