package com.dimata.service.masterdata.service.crud;

import java.util.List;
import java.util.Objects;

import com.dimata.service.masterdata.model.body.ActivityCategoryBody;
import com.dimata.service.masterdata.model.entity.ActivityCategory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

@ApplicationScoped
public class ActivityCategoryCrud {
    public ActivityCategory create(@Valid ActivityCategoryBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private ActivityCategory createInput(ActivityCategoryBody input){
        var activityCategory = input.mapToCreate();
        activityCategory.persist();
        return activityCategory;
    }

    public ActivityCategory update(@Valid ActivityCategoryBody body){
        Objects.requireNonNull(body, "updateInput");
        var activityCategory = getById(body.id());
        return updateInput(activityCategory, body);
    }

    public ActivityCategory getById(long id){
        return ActivityCategory.findById(id);
    }

    private ActivityCategory updateInput(ActivityCategory activityCategory, ActivityCategoryBody body){
        return body.mapToUpdate(activityCategory);
    }

    public List<ActivityCategory> getAll(){
        var panacheQuery = ActivityCategory.findAll();
        return panacheQuery.list();
    }
}
