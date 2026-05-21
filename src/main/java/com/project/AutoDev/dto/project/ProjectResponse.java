package com.project.AutoDev.dto.project;

import com.project.AutoDev.dto.auth.UserProfileResponse;

import java.time.Instant;

public record ProjectResponse(

        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        UserProfileResponse owner

) {
}
