package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record DocStatusDto(
    Long id,
    String name
) {
    
}