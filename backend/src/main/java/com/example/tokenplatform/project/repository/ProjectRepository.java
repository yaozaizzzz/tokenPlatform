package com.example.tokenplatform.project.repository;
import com.example.tokenplatform.project.entity.Project;import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
public interface ProjectRepository extends JpaRepository<Project,Long>{Optional<Project> findByProjectCode(String code);}

