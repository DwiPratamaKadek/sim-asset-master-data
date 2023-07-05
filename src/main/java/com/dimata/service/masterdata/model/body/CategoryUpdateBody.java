package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.client.response.CoaClientRes;
import com.dimata.service.masterdata.model.entity.Category;
import jakarta.validation.constraints.NotNull;
import lombok.With;

public record CategoryUpdateBody(
        String categoryCode,
        String categoryName,
        Integer categoryPoint,
        String categoryDesc,
        Long categoryParent,
        String categoryType,
        CommonStatus status,
        Long coaId,
        @With @NotNull Long tenantId
) {
    public Category mapToUpdate(Category category, Category parent, CoaClientRes coa) {
        category.setCategoryCode(Optional.ofNullable(categoryCode).orElse(category.getCategoryCode()));
        category.setCategoryName(Optional.ofNullable(categoryName).orElse(category.getCategoryName()));
        category.setCategoryPoint(Optional.ofNullable(categoryPoint).orElse(category.getCategoryPoint()));
        category.setCategoryDesc(Optional.ofNullable(categoryDesc).orElse(category.getCategoryDesc()));
        if (parent != null) {
            category.setCategoryParent(parent);
        }
        if(coa != null) {
            category.setCoaId(coa.id());
            category.setCoaName(coa.name());
        }
        category.setCategoryType(Optional.ofNullable(categoryType).orElse(category.getCategoryType()));
        category.setStatus(Optional.ofNullable(status()).orElse(category.getStatus()));
        return category;
    }

}
