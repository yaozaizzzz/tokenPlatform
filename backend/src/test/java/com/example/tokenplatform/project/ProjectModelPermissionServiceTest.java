package com.example.tokenplatform.project;
import com.example.tokenplatform.project.repository.ProjectModelRepository;import com.example.tokenplatform.project.service.ProjectModelPermissionService;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.*;import static org.mockito.Mockito.*;
class ProjectModelPermissionServiceTest {@Test void onlyEnabledGrantIsAllowed(){ProjectModelRepository r=mock(ProjectModelRepository.class);when(r.existsByProjectIdAndModelIdAndEnabledTrue(1L,2L)).thenReturn(true);assertThat(new ProjectModelPermissionService(r).allowed(1L,2L)).isTrue();assertThat(new ProjectModelPermissionService(r).allowed(1L,3L)).isFalse();}}

