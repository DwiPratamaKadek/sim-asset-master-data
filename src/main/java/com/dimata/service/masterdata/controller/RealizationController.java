package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.RealizationDto;
import com.dimata.service.masterdata.dto.request.RealizationParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.RealizationCreateBody;
import com.dimata.service.masterdata.model.body.RealizationUpdateBody;
import com.dimata.service.masterdata.model.entity.Realization;
import com.dimata.service.masterdata.service.repository.RealizationRepository;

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
public class RealizationController {
    
    public static final String BASE_URL = "/realization";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record RealizationCont(long id){}
    
    @Inject
    RealizationRepository realizationRepository;
    
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public RealizationCont protectCreate(@Context SecurityContext identity, RealizationCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var realization = realizationRepository.create(body);
        return new RealizationCont(realization.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Realization protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var realization = realizationRepository.getById(id);
        return realization;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public RealizationCont protectUpdate(@Context SecurityContext identity, RealizationUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var realization = realizationRepository.update(updateBody);
        return new RealizationCont(realization.getId());
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<RealizationDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam RealizationParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return realizationRepository.findAllUsingParameter(param, param.getIsActive());
    }
    
    // Maintainer Section
    
    @GET
    @Path(PROTECTED + "/ids")
    public List<RealizationDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return realizationRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(PROTECTED + "/id")
    public RealizationDto maintainerFindById(@RestQuery Long id) {
        return realizationRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
}
