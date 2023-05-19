package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Category;

public record CategoryBody(
    Long id,
    String categoryCode,
    String categoryName,
    Integer categoryPoint,
    String categoryDesc,
    Long categoryParent,
    String categoryType,
    CommonStatus status
) {
    public CategoryBody withId(long id){
        return new CategoryBody(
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

    public Category mapToUpdate(Category category){
        category.categoryCode = Optional.ofNullable(categoryCode).orElse(category.categoryCode);
        category.categoryName = Optional.ofNullable(categoryName).orElse(category.categoryName);
        category.categoryPoint = Optional.ofNullable(categoryPoint).orElse(category.categoryPoint);
        category.categoryDesc = Optional.ofNullable(categoryDesc).orElse(category.categoryDesc);
        category.categoryParent = Optional.ofNullable(categoryParent).orElse(category.categoryParent);
        category.categoryType = Optional.ofNullable(categoryType).orElse(category.categoryType);
        category.setStatus(Optional.ofNullable(status()).orElse(category.getStatus()));
        return category;
    }
    
}
