package com.example.tokenplatform.project.repository;
import com.example.tokenplatform.project.entity.ProjectModel;import java.util.List;import org.springframework.data.jpa.repository.JpaRepository;
public interface ProjectModelRepository extends JpaRepository<ProjectModel,Long>{boolean existsByProjectIdAndModelIdAndEnabledTrue(Long projectId,Long modelId);List<ProjectModel> findByProjectId(Long projectId);void deleteByProjectId(Long projectId);}

