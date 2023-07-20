package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.model.entity.ExpenseType;

import java.util.Optional;

public record ExpenseTypeUpdateBody(
        String name
) {

    public void update(ExpenseType type) {
        Optional.ofNullable(name).ifPresent(type::setName);
    }
}
