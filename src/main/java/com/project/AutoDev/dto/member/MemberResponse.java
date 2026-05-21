package com.project.AutoDev.dto.member;

import com.project.AutoDev.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String name,
        String password,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAtl
) {

}
