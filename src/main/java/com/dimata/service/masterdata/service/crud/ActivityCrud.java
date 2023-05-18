package com.dimata.service.masterdata.service.crud;

import java.util.List;
import java.util.Objects;

import com.dimata.service.masterdata.model.body.ActivityBody;
import com.dimata.service.masterdata.model.entity.Activity;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

@ApplicationScoped
public class ActivityCrud {
    public Activity create(@Valid ActivityBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Activity createInput(ActivityBody body){
        var activity = body.mapToCreate();
        activity.persist();
        return activity;
    }

    public Activity update(@Valid ActivityBody body){
        Objects.requireNonNull(body, "updateInput");
        var activity = getById(body.id());
        return updateInput(activity, body);
    }

    public Activity getById(long id){
        return Activity.findById(id);
    }

    private Activity updateInput(Activity activity, ActivityBody body){
        return body.mapToUpdate(activity);
    }

    public List<Activity> getAll(){
        var panacheQuery = Activity.findAll();
        return panacheQuery.list();
    }
}
