package com.project.AutoDev.service;

import com.project.AutoDev.dto.member.InviteMemberRequest;
import com.project.AutoDev.dto.member.MemberResponse;

public interface ProjectMemberService {
    MemberResponse getProjectMembers(Long projectId, Long userId);

    InviteMemberRequest inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
