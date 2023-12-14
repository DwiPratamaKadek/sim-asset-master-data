package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.ExpenseType;

import java.util.Optional;

public record ExpenseTypeUpdateBody(
        String name,
        CommonStatus status
) {

    public void update(ExpenseType type) {
        Optional.ofNullable(name).ifPresent(type::setName);
        Optional.ofNullable(status).ifPresent(type::setStatus);
    }
}
