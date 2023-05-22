package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.ActivityCategory;

import jakarta.validation.constraints.NotNull;

public record ActivityCategoryCreateBody(
    Long id,
    @NotNull(message = "Category Name Is Required")
    String activityCategoryName,
    CommonStatus status
) {
    public ActivityCategoryCreateBody withId(long id){
        return new ActivityCategoryCreateBody(
            id,
            activityCategoryName,
            status
        );
    }

    public ActivityCategory mapToCreate(){
        var activityCategory = new ActivityCategory();
        activityCategory.activityCategoryName = activityCategoryName;
        activityCategory.setStatus(status);
        return activityCategory;
    }
}
