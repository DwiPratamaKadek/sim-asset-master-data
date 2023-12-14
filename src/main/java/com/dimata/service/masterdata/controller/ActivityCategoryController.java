package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.ActivityCategoryDto;
import com.dimata.service.masterdata.dto.request.ActivityCategoryParam;
import com.dimata.service.masterdata.model.body.ActivityCategoryCreateBody;
import com.dimata.service.masterdata.model.body.ActivityCategoryUpdateBody;
import com.dimata.service.masterdata.model.entity.ActivityCategory;
import com.dimata.service.masterdata.service.repository.ActivityCategoryRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.SecurityContext;

@Path(CommonStatic.V1)
public class ActivityCategoryController {
    
    public static final String BASE_URL = "/activityCategory";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    private record ActivityCategoryCont(long activityCategoryId){}

    @Inject
    ActivityCategoryRepository activityCategoryCrud;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public ActivityCategoryCont protectCreate(@Context SecurityContext identity, ActivityCategoryCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activityCategory = activityCategoryCrud.create(body);
        return new ActivityCategoryCont(activityCategory.id);
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public ActivityCategory protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activityCategory = activityCategoryCrud.getById(id);
        return activityCategory;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public ActivityCategoryCont protectUpdate(@Context SecurityContext identity, ActivityCategoryUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var activityCategory = activityCategoryCrud.update(updateBody);
        return new ActivityCategoryCont(activityCategory.id);
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<ActivityCategoryDto> protectGetAll(@Context SecurityContext identity, @BeanParam ActivityCategoryParam param) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var activityCategory = activityCategoryCrud.findAllUsingParameter(param, true);
        return activityCategory;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<ActivityCategoryDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam ActivityCategoryParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return activityCategoryCrud.findAllUsingParameter(param, false);
    	//return activityCrud.getActivity(param);
    }
}
