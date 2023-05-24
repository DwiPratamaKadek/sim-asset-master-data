package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.ChartOfAccountDto;
import com.dimata.service.masterdata.dto.request.ChartOfAccountParam;
import com.dimata.service.masterdata.model.body.ChartOfAccountCreateBody;
import com.dimata.service.masterdata.model.body.ChartOfAccountUpdateBody;
import com.dimata.service.masterdata.model.entity.ChartOfAccount;
import com.dimata.service.masterdata.service.repository.ChartOfAccountRepository;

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
public class ChartOfAccountController {
    
    public static final String BASE_URL = "/coa";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    private record ChartOfAccountCont(long coaId){}
    
    @Inject
    ChartOfAccountRepository chartOfAccountRepository;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public ChartOfAccountCont protectCreate(@Context SecurityContext identity, ChartOfAccountCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var coa = chartOfAccountRepository.create(body);
        return new ChartOfAccountCont(coa.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public ChartOfAccount protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var coa = chartOfAccountRepository.getById(id);
        return coa;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public ChartOfAccountCont protectUpdate(@Context SecurityContext identity, ChartOfAccountUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var coa = chartOfAccountRepository.update(updateBody);
        return new ChartOfAccountCont(coa.getId());
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<ChartOfAccount> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var coa = chartOfAccountRepository.getAll();
        return coa;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<ChartOfAccountDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam ChartOfAccountParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return chartOfAccountRepository.findAllUsingParameter(param, true);
    	//return activityCrud.getActivity(param);
    }
}
