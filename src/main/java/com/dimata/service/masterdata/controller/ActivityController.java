package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.ActivityDto;
import com.dimata.service.masterdata.dto.request.ActivityParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.ActivityCreateBody;
import com.dimata.service.masterdata.model.body.ActivityUpdateBody;
import com.dimata.service.masterdata.model.entity.Activity;
import com.dimata.service.masterdata.service.repository.ActivityRepository;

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

@Path(CommonStatic.V1)
public class ActivityController {
    
    public static final String BASE_URL = "/activity";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record ActivityCont(long activityId){}

    @Inject
    ActivityRepository activityRepository;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public ActivityCont protectCreate(@Context SecurityContext identity, ActivityCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activity = activityRepository.create(body);
        return new ActivityCont(activity.id);
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Activity protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activity = activityRepository.getById(id);
        return activity;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public ActivityCont protectUpdate(@Context SecurityContext identity, ActivityUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var activity = activityRepository.update(updateBody);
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
    public List<ActivityDto> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        ActivityParam param = new ActivityParam();
        param.setIsActive(true);
        return activityRepository.findAllUsingParameter(param);
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<ActivityDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam ActivityParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return activityRepository.findAllUsingParameter(param);
    	//return activityCrud.getActivity(param);
    }
    
    // Maintainer Section
    
    @GET
    @Path(MAINTAINER + "/ids")
    public List<ActivityDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return activityRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(MAINTAINER + "/id")
    public ActivityDto maintainerFindById(@RestQuery Long id) {
        return activityRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
    
}
