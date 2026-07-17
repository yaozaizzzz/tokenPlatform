package com.example.tokenplatform.project.entity;
import jakarta.persistence.*;import lombok.*;import java.time.Instant;
@Entity @Table(name="tp_project_model") @Getter @Setter @NoArgsConstructor public class ProjectModel { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; Long projectId; Long modelId; Boolean enabled=true; Instant createdAt; }

