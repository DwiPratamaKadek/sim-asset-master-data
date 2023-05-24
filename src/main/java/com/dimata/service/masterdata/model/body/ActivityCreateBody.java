package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Activity;

import jakarta.validation.constraints.NotNull;

public record ActivityCreateBody(
    Long id,
    @NotNull(message = "Name Is Required")
    String activityName,
    String activityDesc,
    @NotNull(message = "Category Name Is Required")
    String activityCategoryName,
    @NotNull(message = "Category ID Is Required")
    Long activityCategoryId,
    CommonStatus status
) {
    public ActivityCreateBody withId(long id){
        return new ActivityCreateBody(
            id,
            activityName,
            activityDesc,
            activityCategoryName,
            activityCategoryId,
            status
        );
    }

    public Activity mapToCreate(){
        var activity = new Activity();
        activity.setActivityName(activityName);
        activity.setActivityDesc(activityDesc);
        activity.setActivityCategoryId(activityCategoryId);
        activity.setActivityCategoryName(activityCategoryName);
        activity.setStatus(status);
        return activity;
    }
}
