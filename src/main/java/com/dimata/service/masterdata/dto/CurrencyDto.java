package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record CurrencyDto(    
    Long id,
    String name,
    String code,
    String symbol
) {
    
}
