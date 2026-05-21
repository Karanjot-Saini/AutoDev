package com.project.AutoDev.service;

import com.project.AutoDev.dto.project.ProjectRequest;
import com.project.AutoDev.dto.project.ProjectResponse;
import com.project.AutoDev.dto.project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects(Long userId);

    ProjectResponse getProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request, Long userId);

    void  softDelete(Long id, Long userId);
}
