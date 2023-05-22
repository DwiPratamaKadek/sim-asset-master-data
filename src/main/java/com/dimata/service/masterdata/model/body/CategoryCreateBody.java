package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Category;

import jakarta.validation.constraints.NotNull;

public record CategoryCreateBody(
    Long id,
    @NotNull(message = "Category Code Is Required")
    String categoryCode,
    @NotNull(message = "Category Name Is Required")
    String categoryName,
    @NotNull(message = "Category Point Is Required")
    Integer categoryPoint,
    String categoryDesc,
    Long categoryParent,
    @NotNull(message = "Category Type Is Required")
    String categoryType,
    CommonStatus status
) {
    public CategoryCreateBody withId(long id){
        return new CategoryCreateBody(
            id,
            categoryCode,
            categoryName,
            categoryPoint,
            categoryDesc,
            categoryParent,
            categoryType,
            status
        );
    }

    public Category mapToCreate(){
        var category = new Category();
        category.categoryCode = categoryCode;
        category.categoryName = categoryName;
        category.categoryPoint = categoryPoint;
        category.categoryDesc = categoryDesc;
        category.categoryParent = categoryParent;
        category.categoryType = categoryType;
        category.setStatus(status);
        return category;
    }
    
}
