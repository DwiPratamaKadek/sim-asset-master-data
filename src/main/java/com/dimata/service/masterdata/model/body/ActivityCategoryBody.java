package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.ActivityCategory;

public record ActivityCategoryBody(
    Long id,
    String activityCategoryName,
    CommonStatus status
) {
    public ActivityCategoryBody withId(long id){
        return new ActivityCategoryBody(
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

    public ActivityCategory mapToUpdate(ActivityCategory activityCategory){
        activityCategory.activityCategoryName = Optional.ofNullable(activityCategoryName).orElse(activityCategory.activityCategoryName);
        activityCategory.setStatus(Optional.ofNullable(status()).orElse(activityCategory.getStatus()));
        return activityCategory;
    }
}
