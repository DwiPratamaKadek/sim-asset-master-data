package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ActivityCategoryDto(
    Long id,
    String activityCategoryName,
    CommonStatus status
) {
    
}
