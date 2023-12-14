package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.enums.ExpType;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record RealizationDto(
    Long id,
    String name,
    ExpType type,
    CommonStatus status
) {
    
}
