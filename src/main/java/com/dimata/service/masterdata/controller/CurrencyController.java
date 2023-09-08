package com.dimata.service.masterdata.controller;

import java.util.List;

import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.CurrencyDto;
import com.dimata.service.masterdata.dto.request.CurrencyParam;
import com.dimata.service.masterdata.model.body.CurrencyCreateBody;
import com.dimata.service.masterdata.model.body.CurrencyUpdateBody;
import com.dimata.service.masterdata.model.entity.Currency;
import com.dimata.service.masterdata.service.repository.CurrencyRepository;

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
public class CurrencyController {
    
    public static final String BASE_URL = "/currency";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record CurrencyCont(long id){}
    
    @Inject
    CurrencyRepository currencyRepository;

    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public CurrencyCont protectCreate(@Context SecurityContext identity, CurrencyCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var currency = currencyRepository.create(body);
        return new CurrencyCont(currency.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Currency protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var currency = currencyRepository.getById(id);
        return currency;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public CurrencyCont protectUpdate(@Context SecurityContext identity, CurrencyUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var currency = currencyRepository.update(updateBody);
        return new CurrencyCont(currency.getId());
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<Currency> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var currency = currencyRepository.getAll();
        return currency;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<CurrencyDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam CurrencyParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return currencyRepository.findAllUsingParameter(param, true);
    }

    // MAINTAINER SEC
    @GET
    @Path(MAINTAINER + "/{id}")
    public Currency maintainerGetById(@RestPath long id) {
        return currencyRepository.findByIdOptional(id)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.CURRENCY_NOT_FOUND));
    }
    
}
