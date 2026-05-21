package com.project.AutoDev.dto.subscription;

public record PlanLimitResponse(String planName,    int maxTokensPerDay,int maxProjects,boolean unlimitedAi) {
}
