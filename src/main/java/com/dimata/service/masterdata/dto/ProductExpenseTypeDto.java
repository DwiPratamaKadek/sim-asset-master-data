package com.dimata.service.masterdata.dto;

import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ProductExpenseTypeDto(
        @ProjectedFieldName("pet.id.productId") Long productId,
        @ProjectedFieldName("pet.productName") String productName,
        @ProjectedFieldName("et.id") Long expenseTypeId,
        @ProjectedFieldName("et.name") String expenseTypeName
) {

    public static final String SQL_AND_JOIN = "FROM ProductExpenseType pet" +
            " JOIN pet.id.expenseType et";
}
