package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record BudgetDTO(
        Long id,
        String name,
        Double price,
        Long divisionId,
        String divisionName,
        Long itemId,
        String itemName,
        CommonStatus status,
        String periodName,
        Long accountNumberId
) {

}
