package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.CategoryDto;
import com.dimata.service.masterdata.dto.request.CategoryParam;
import com.dimata.service.masterdata.model.body.CategoryCreateBody;
import com.dimata.service.masterdata.model.body.CategoryUpdateBody;
import com.dimata.service.masterdata.model.entity.Category;
import com.dimata.service.masterdata.service.repository.CategoryRepository;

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
public class CategoryController {
    public static final String BASE_URL = "/category";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    private record CategoryCont(long CategoryId){}

    @Inject
    CategoryRepository categoryCrud;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public CategoryCont protectCreate(@Context SecurityContext identity, CategoryCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var category = categoryCrud.create(body);
        return new CategoryCont(category.id);
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Category protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var category = categoryCrud.getById(id);
        return category;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public CategoryCont protectUpdate(@Context SecurityContext identity, CategoryUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var category = categoryCrud.update(updateBody);
        return new CategoryCont(category.id);
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<Category> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var category = categoryCrud.getAll();
        return category;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<CategoryDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam CategoryParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return categoryCrud.findAllUsingParameter(param, true);
    	//return activityCrud.getActivity(param);
    }
}