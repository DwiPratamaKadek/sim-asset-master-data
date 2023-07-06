package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.client.response.CoaClientRes;
import com.dimata.service.masterdata.model.entity.Category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.With;

import java.math.BigDecimal;

public record CategoryCreateBody(
        @NotNull(message = "Category Code Is Required")
        String categoryCode,
        @NotNull(message = "Category Name Is Required")
        String categoryName,
        @NotNull(message = "Category Point Is Required")
        Integer categoryPoint,
        @NotBlank String categoryDesc,
        Long categoryParent,
        @NotNull(message = "Category Type Is Required")
        String categoryType,
        CommonStatus status,
        Long coaId,
        @With @NotNull Long tenantId
) {

    public Category mapToCreate(Category parent, CoaClientRes coa) {
        var category = new Category();
        category.setCategoryCode(categoryCode);
        category.setCategoryName(categoryName);
        category.setCategoryPoint(categoryPoint);
        category.setCategoryDesc(categoryDesc);
        category.setCategoryParent(parent);
        category.setCategoryType(categoryType);
        category.setStatus(status);
        category.setTenantId(tenantId);
        if(coa != null) {
            category.setCoaId(coa.id());
            category.setCoaName(coa.name());
            category.setCoaCode(coa.code());
            category.setCoaBudget(coa.budget());
        }
        return category;
    }

}
