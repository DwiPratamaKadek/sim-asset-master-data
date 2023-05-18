package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.model.entity.Activity;

public record ActivityBody(
    Long id,
    String activityName,
    String activityDesc,
    String activityCategoryName,
    Long activityCategoryId
) {
    public ActivityBody withId(long id){
        return new ActivityBody(
            id,
            activityName,
            activityDesc,
            activityCategoryName,
            activityCategoryId
        );
    }

    public Activity mapToCreate(){
        var activity = new Activity();
        activity.activityName = activityName;
        activity.activityDesc = activityDesc;
        activity.activityCategoryName = activityCategoryName;
        activity.activityCategoryId = activityCategoryId;
        return activity;
    }

    public Activity mapToUpdate(Activity activity){
        activity.activityName = Optional.ofNullable(activityName).orElse(activity.activityName);
        activity.activityDesc = Optional.ofNullable(activityDesc).orElse(activity.activityDesc);
        activity.activityCategoryName = Optional.ofNullable(activityCategoryName).orElse(activity.activityCategoryName);
        activity.activityCategoryId = Optional.ofNullable(activityCategoryId).orElse(activity.activityCategoryId);
        return activity;
    }
}
