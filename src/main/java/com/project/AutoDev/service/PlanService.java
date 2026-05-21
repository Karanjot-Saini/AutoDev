package com.project.AutoDev.service;

import com.project.AutoDev.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
     List<PlanResponse> getAllActivePlans();
}
