package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record RealizationDto(
    Long id,
    String name
) {
    
}
