package com.dimata.service.masterdata.service;

import java.util.Objects;

import com.dimata.service.masterdata.model.body.ActivityCategoryBody;
import com.dimata.service.masterdata.model.entity.ActivityCategory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

@ApplicationScoped
public class ActivityCategoryCrud {
    //CREATE
    public ActivityCategory create(@Valid ActivityCategoryBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private ActivityCategory createInput(ActivityCategoryBody input){
        var activityCategory = input.mapToCreate();
        activityCategory.persist();
        return activityCategory;
    }

    //UPDATE
    public ActivityCategory update(@Valid ActivityCategoryBody body){
        Objects.requireNonNull(body, "updateInput");
        var activityCategory = getById(body.id());
        return updateInput(activityCategory, body);
    }

    public ActivityCategory getById(long id){
        return ActivityCategory.findById(id);
    }

    public ActivityCategory updateInput(ActivityCategory activityCategory, ActivityCategoryBody body){
        return body.mapToUpdate(activityCategory);
    }
}
