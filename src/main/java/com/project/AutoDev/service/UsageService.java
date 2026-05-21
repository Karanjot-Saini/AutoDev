package com.project.AutoDev.service;

import com.project.AutoDev.dto.subscription.PlanLimitResponse;
import com.project.AutoDev.dto.subscription.UsageTodayResponse;

public interface UsageService {

    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
