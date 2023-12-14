package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

public record PaymentSystemVendorDto(
        Long id,
        String accountNumber,
        String name,
        String bankName,
        String bankLocation,
        String swiftCode,
        CommonStatus status
) {}
