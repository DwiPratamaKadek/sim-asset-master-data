package com.dimata.service.masterdata.dto;

public record PaymentSystemVendorDto(
        Long id,
        String accountNumber,
        String name,
        String bankName,
        String bankLocation,
        String swiftCode
) {}
