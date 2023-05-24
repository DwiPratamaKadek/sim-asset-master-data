package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record DocumentDto(
    Long id,
    Long storageId,
    String title,
    String desc,
    Integer size,
    String type
) {
}
