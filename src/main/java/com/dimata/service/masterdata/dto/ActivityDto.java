package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ActivityDto(
    Long id,
    String activityName,
    String activityDesc,
    String activityCategoryName,
    Long activityCategoryId
) {
    
}
