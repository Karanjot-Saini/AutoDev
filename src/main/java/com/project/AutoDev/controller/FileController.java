package com.project.AutoDev.controller;


import com.project.AutoDev.dto.project.FileContentResponse;
import com.project.AutoDev.dto.project.FileNode;
import com.project.AutoDev.dto.project.FileTreeResponse;
import com.project.AutoDev.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projects}/files")
public class FileController {

    private  final FileService fileService;


    @GetMapping
    public ResponseEntity<List<FileNode>>   getFileTree(@PathVariable Long projectId) {
        Long userId = 1L;
        return ResponseEntity.ok(fileService.getFileTree(userId, projectId));
    }

    @GetMapping("/{*path}")
    public  ResponseEntity<FileContentResponse> getFile(@PathVariable Long projectId, @PathVariable String path){
        Long userId=1L;
        return ResponseEntity.ok(fileService.getFileContent(projectId,path,userId));
    }


}
