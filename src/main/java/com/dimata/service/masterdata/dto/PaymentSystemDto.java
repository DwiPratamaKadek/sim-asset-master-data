package com.dimata.service.masterdata.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record PaymentSystemDto(
    Long id,
    String accountNumber,
    String name,
    String bankName,
    String bankLocation,
    String swiftCode,
    Boolean isDownPayment,
    String rakAccountNumber,
    String companyName,
    String divisionName,
    String departmentName,
    String locationName
) {}
