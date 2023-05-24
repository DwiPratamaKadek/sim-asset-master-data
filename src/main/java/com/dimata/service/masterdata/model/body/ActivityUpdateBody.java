package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Activity;


public record ActivityUpdateBody(
    Long id,
    String activityName,
    String activityDesc,
    String activityCategoryName,
    Long activityCategoryId,
    CommonStatus status
) {
    public ActivityUpdateBody withId(long id){
        return new ActivityUpdateBody(
            id,
            activityName,
            activityDesc,
            activityCategoryName,
            activityCategoryId,
            status
        );
    }

    public Activity mapToUpdate(Activity activity){
        activity.setActivityName(Optional.ofNullable(activityName).orElse(activity.getActivityName()));
        activity.setActivityDesc(Optional.ofNullable(activityDesc).orElse(activity.getActivityDesc()));
        activity.setActivityCategoryName(Optional.ofNullable(activityCategoryName).orElse(activity.getActivityCategoryName()));
        activity.setActivityCategoryId(Optional.ofNullable(activityCategoryId).orElse(activity.getActivityCategoryId()));
        activity.setStatus(Optional.ofNullable(status()).orElse(activity.getStatus()));
        return activity;
    }
}
