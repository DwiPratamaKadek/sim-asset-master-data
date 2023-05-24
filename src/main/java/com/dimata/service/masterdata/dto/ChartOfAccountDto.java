package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.NormalSign;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ChartOfAccountDto(
    Long id,
    Long companyId,
    Long departmentId,
    Integer groupAccount,
    NormalSign normalSign,
    String code,
    String name,
    Double budget,
    Integer level,
    Integer type,
    Long parentId
) {
}
