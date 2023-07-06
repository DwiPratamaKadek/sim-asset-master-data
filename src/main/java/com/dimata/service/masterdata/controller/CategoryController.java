package com.dimata.service.masterdata.controller;

import com.dimata.service.masterdata.core.security.mechanism.DimataUserPrincipal;
import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.CategoryDto;
import com.dimata.service.masterdata.dto.request.CategoryParam;
import com.dimata.service.masterdata.dto.request.CategorySimpleDto;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.CategoryCreateBody;
import com.dimata.service.masterdata.model.body.CategoryUpdateBody;
import com.dimata.service.masterdata.model.entity.Category;
import com.dimata.service.masterdata.service.repository.CategoryRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.SecurityContext;
import org.jboss.resteasy.reactive.RestPath;

import java.util.List;

@Path(CommonStatic.V1)
public class CategoryController {
    public static final String BASE_URL = "/category";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;

    private record CategoryCont(long CategoryId) {
    }

    @Inject
    CategoryRepository categoryCrud;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public CategoryCont protectCreate(@Context SecurityContext identity, CategoryCreateBody body) {
        var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var category = categoryCrud.create(body.withTenantId(principal.getTenantId()));
        return new CategoryCont(category.getId());
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public CategoryCont protectUpdate(@Context SecurityContext identity, CategoryUpdateBody body, @RestPath long id) {
        var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var category = categoryCrud.update(id, body.withTenantId(principal.getTenantId()));
        return new CategoryCont(category.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public CategoryDto protectGetById(@Context SecurityContext identity, @RestPath long id) {
        var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        return categoryCrud.findByIdAndTenantIdAsDto(
                        CategoryDto.class,
                        CategoryDto.SQL_AND_JOIN,
                        id,
                        principal.getTenantId()
                )
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.CATEGORY_NOT_FOUND));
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
        var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        return categoryCrud.findAllUsingParameter(param, true, principal.getTenantId());
    }

    @GET
    @Path(PROTECTED + "/drop-down")
    public List<CategorySimpleDto> protectGetDropdown(@Context SecurityContext sc) {
        var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        return categoryCrud.findAllByTenantIdAsDto(CategorySimpleDto.class, "", principal.getTenantId());
    }
}