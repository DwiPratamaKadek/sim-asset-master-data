package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.model.client.response.ProductClientRes;
import com.dimata.service.masterdata.model.entity.ExpenseType;
import com.dimata.service.masterdata.model.entity.ProductExpenseType;
import com.dimata.service.masterdata.model.entity.embedded.ProductExpenseTypeId;
import jakarta.validation.constraints.NotNull;
import lombok.With;

public record ProductExpenseTypeCreationBody(
        @NotNull Long productId,
        @NotNull Long expenseTypeId,
        @With @NotNull Long tenantId
) {

    public ProductExpenseType mapToEntity(ProductClientRes product, ExpenseType expenseType) {
        var entity = new ProductExpenseType();
        entity.setId(new ProductExpenseTypeId(product.id(), expenseType));
        entity.setProductName(product.productName());
        return entity;
    }
}
