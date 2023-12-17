package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CoaType;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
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
    Long companyId,
    String companyName,
    Long divisionId,
    String divisionName,
    Long departmentId,
    String departmentName,
    Long locationId,
    String locationName,
    CoaType coaType,
    Boolean isCoa,
    String branchCode,
    CommonStatus status
) {}
