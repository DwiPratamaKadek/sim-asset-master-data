package com.dimata.service.masterdata.dto;

import java.util.Date;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record TaxPeriodDto(
    Long id,
    String taxPeriodTitle,
    Date startDate,
    Date endDate,
    String categoryCode
) {
    
}
