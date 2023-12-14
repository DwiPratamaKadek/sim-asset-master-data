package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.TaxPeriodDto;
import com.dimata.service.masterdata.dto.request.TaxPeriodParam;
import com.dimata.service.masterdata.model.body.TaxPeriodCreateBody;
import com.dimata.service.masterdata.model.body.TaxPeriodUpdateBody;
import com.dimata.service.masterdata.model.entity.TaxPeriod;
import com.dimata.service.masterdata.service.repository.TaxPeriodRepository;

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
public class TaxPeriodController {
    public static final String BASE_URL = "/taxPeriod";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record TaxPeriodCont(long taxPeriodId){}

    @Inject
    TaxPeriodRepository taxPeriodCrud;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public TaxPeriodCont protectCreate(@Context SecurityContext identity, TaxPeriodCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var taxPeriod = taxPeriodCrud.create(body);
        return new TaxPeriodCont(taxPeriod.id);
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public TaxPeriod protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var taxPeriod = taxPeriodCrud.getById(id);
        return taxPeriod;
    }

    @GET
    @Path(MAINTAINER + "/{id}")
    public TaxPeriodDto maintainerGetById(@RestPath long id) {
        return taxPeriodCrud.getByIdAsDto(id);
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public TaxPeriodCont protectUpdate(@Context SecurityContext identity, TaxPeriodUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var taxPeriod = taxPeriodCrud.update(updateBody);
        return new TaxPeriodCont(taxPeriod.id);
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<TaxPeriodDto> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        TaxPeriodParam param = new TaxPeriodParam();
        param.setNoLmt(true);
        param.setIsActive(true); // harusnya pass dari FE, tapi bodo lah //
        return taxPeriodCrud.findAllUsingParameter(param, param.getIsActive());
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<TaxPeriodDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam TaxPeriodParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
        param.setIsActive(false);
    	return taxPeriodCrud.findAllUsingParameter(param, param.getIsActive());
    	//return activityCrud.getActivity(param);
    }
    
}
