package com.project.AutoDev.dto.subscription;

public record UsageTodayResponse(int tokenUsed,int tokenLimit,int previewRunning,int previewLimit) {
}
