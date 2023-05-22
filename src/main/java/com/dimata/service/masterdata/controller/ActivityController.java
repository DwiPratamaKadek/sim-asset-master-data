package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.ActivityDto;
import com.dimata.service.masterdata.dto.request.ActivityParam;
import com.dimata.service.masterdata.model.body.ActivityCreateBody;
import com.dimata.service.masterdata.model.body.ActivityUpdateBody;
import com.dimata.service.masterdata.model.entity.Activity;
import com.dimata.service.masterdata.service.crud.ActivityCrud;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BeanParam;
//import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
//import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

@Path("api")
public class ActivityController {
    
    public static final String BASE_URL = "/activity";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    private record ActivityCont(long activityId){}

    @Inject
    ActivityCrud activityCrud;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public ActivityCont protectCreate(@Context SecurityContext identity, ActivityCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activity = activityCrud.create(body);
        return new ActivityCont(activity.id);
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Activity protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activity = activityCrud.getById(id);
        return activity;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public ActivityCont protectUpdate(@Context SecurityContext identity, ActivityUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var activity = activityCrud.update(updateBody);
        return new ActivityCont(activity.id);
    }

    // //DELETE
    // @DELETE
    // @Path(PROTECTED + "/delete/{id}")
    // @Transactional
    // public Response delete(@RestPath long id){
    //     Activity.deleteById(id);
    //     return Response.ok().build();
    // }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<Activity> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activity = activityCrud.getAll();
        return activity;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<ActivityDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam ActivityParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return activityCrud.findAllUsingParameter(param, true);
    	//return activityCrud.getActivity(param);
    }
}
