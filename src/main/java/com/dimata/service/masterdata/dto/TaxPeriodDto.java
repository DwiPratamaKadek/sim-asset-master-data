package com.dimata.service.masterdata.dto;

import java.time.LocalDate;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record TaxPeriodDto(
    Long id,
    String taxPeriodTitle,
    LocalDate startDate,
    LocalDate endDate,
    String categoryCode
) {
    
}
