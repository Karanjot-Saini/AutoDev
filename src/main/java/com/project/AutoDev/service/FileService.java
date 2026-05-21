package com.project.AutoDev.service;

import com.project.AutoDev.dto.project.FileContentResponse;
import com.project.AutoDev.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long userId, Long projectId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
