package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.model.entity.ActivityCategory;

public record ActivityCategoryBody(
    Long id,
    String activityCategoryName
) {
    public ActivityCategoryBody withId(long id){
        return new ActivityCategoryBody(
            id,
            activityCategoryName
        );
    }

    public ActivityCategory mapToCreate(){
        var activityCategory = new ActivityCategory();
        activityCategory.activityCategoryName = activityCategoryName;
        return activityCategory;
    }

    public ActivityCategory mapToUpdate(ActivityCategory activityCategory){
        activityCategory.activityCategoryName = Optional.ofNullable(activityCategoryName).orElse(activityCategory.activityCategoryName);
        return activityCategory;
    }
}
