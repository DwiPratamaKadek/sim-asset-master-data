package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.TaxTypeDto;
import com.dimata.service.masterdata.dto.request.TaxTypeParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.TaxTypeCreateBody;
import com.dimata.service.masterdata.model.body.TaxTypeUpdateBody;
import com.dimata.service.masterdata.model.entity.TaxType;
import com.dimata.service.masterdata.service.repository.TaxTypeRepository;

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
public class TaxTypeController {
    public static final String BASE_URL = "/taxType";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record TaxTypeCont(long taxTypeId){}

    @Inject
    TaxTypeRepository taxTypeRepository;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public TaxTypeCont protectCreate(@Context SecurityContext identity, TaxTypeCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var taxType = taxTypeRepository.create(body);
        return new TaxTypeCont(taxType.id);
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public TaxType protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var taxType = taxTypeRepository.getById(id);
        return taxType;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public TaxTypeCont protectUpdate(@Context SecurityContext identity, TaxTypeUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var taxType = taxTypeRepository.update(updateBody);
        return new TaxTypeCont(taxType.id);
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<TaxType> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var taxType = taxTypeRepository.getAll();
        return taxType;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<TaxTypeDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam TaxTypeParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return taxTypeRepository.findAllUsingParameter(param, true);
    	//return activityCrud.getActivity(param);
    }
    
    // Maintainer Section
    
    @GET
    @Path(MAINTAINER + "/ids")
    public List<TaxTypeDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return taxTypeRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(MAINTAINER + "/id")
    public TaxTypeDto maintainerFindById(@RestQuery Long id) {
        return taxTypeRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
}
