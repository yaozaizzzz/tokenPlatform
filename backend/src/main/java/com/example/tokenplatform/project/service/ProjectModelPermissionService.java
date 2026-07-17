package com.example.tokenplatform.project.service;
import com.example.tokenplatform.project.repository.ProjectModelRepository;import org.springframework.stereotype.Service;
@Service public class ProjectModelPermissionService {private final ProjectModelRepository repo;public ProjectModelPermissionService(ProjectModelRepository r){repo=r;}public boolean allowed(Long projectId,Long modelId){return repo.existsByProjectIdAndModelIdAndEnabledTrue(projectId,modelId);}}

