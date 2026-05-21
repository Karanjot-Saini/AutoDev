package com.project.AutoDev.dto.project;

import java.time.Instant;

public record FileNode(
        String path,
        Instant modifiedAt,
        Long Size,
         String type){


}
