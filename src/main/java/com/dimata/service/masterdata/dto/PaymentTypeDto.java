package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record PaymentTypeDto(
    Long id,
    String name
) {
    
}
