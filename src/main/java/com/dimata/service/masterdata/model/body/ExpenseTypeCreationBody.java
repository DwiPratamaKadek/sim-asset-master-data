package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.ExpenseType;
import jakarta.validation.constraints.NotBlank;

public record ExpenseTypeCreationBody(
        @NotBlank String name
) {

    public ExpenseType mapToEntity() {
        var type = new ExpenseType();
        type.setName(name);
        type.setStatus(CommonStatus.ACTIVE);
        return type;
    }
}
