package com.project.AutoDev.dto.member;

import com.project.AutoDev.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
