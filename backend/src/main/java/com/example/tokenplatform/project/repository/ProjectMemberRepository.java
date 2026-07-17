package com.example.tokenplatform.project.repository;
import com.example.tokenplatform.project.entity.ProjectMember;import java.util.List;import org.springframework.data.jpa.repository.JpaRepository;
public interface ProjectMemberRepository extends JpaRepository<ProjectMember,Long>{List<ProjectMember> findByProjectId(Long projectId);void deleteByProjectIdAndUserId(Long projectId,Long userId);boolean existsByProjectIdAndUserId(Long projectId,Long userId);}

