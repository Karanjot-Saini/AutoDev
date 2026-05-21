package com.project.AutoDev.dto.subscription;

public record PlanResponse(
        Long  id,
        String name,

        Integer maxProjects,
        Integer maxTokenPerDay,

        Boolean unilimitedAi,
        String price

) {


}
