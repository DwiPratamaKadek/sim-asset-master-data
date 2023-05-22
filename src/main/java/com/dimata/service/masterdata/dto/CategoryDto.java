package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record CategoryDto(
    Long id,
    String categoryCode,
    String categoryName,
    Integer categoryPoint,
    String categoryDesc,
    String categoryParent,
    String categoryType
) {
}
