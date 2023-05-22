package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.ActivityCategory;

import jakarta.validation.constraints.NotNull;

public record ActivityCategoryUpdateBody(
    Long id,
    String activityCategoryName,
    CommonStatus status
) {
    public ActivityCategoryUpdateBody withId(long id){
        return new ActivityCategoryUpdateBody(
            id,
            activityCategoryName,
            status
        );
    }

    public ActivityCategory mapToUpdate(ActivityCategory activityCategory){
        activityCategory.activityCategoryName = Optional.ofNullable(activityCategoryName).orElse(activityCategory.activityCategoryName);
        activityCategory.setStatus(Optional.ofNullable(status()).orElse(activityCategory.getStatus()));
        return activityCategory;
    }
}
