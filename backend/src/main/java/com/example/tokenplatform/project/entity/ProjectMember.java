package com.example.tokenplatform.project.entity;
import jakarta.persistence.*;import lombok.*;import java.time.Instant;
@Entity @Table(name="tp_project_member") @Getter @Setter @NoArgsConstructor public class ProjectMember { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; Long projectId; Long userId; String memberRole; Instant createdAt; }

