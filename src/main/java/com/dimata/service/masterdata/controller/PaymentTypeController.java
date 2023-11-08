package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.PaymentTypeDto;
import com.dimata.service.masterdata.dto.request.PaymentTypeParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.PaymentTypeCreateBody;
import com.dimata.service.masterdata.model.body.PaymentTypeUpdateBody;
import com.dimata.service.masterdata.model.entity.PaymentType;
import com.dimata.service.masterdata.service.repository.PaymentTypeRepository;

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
public class PaymentTypeController {
    
    public static final String BASE_URL = "/paymentType";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record PaymentTypeCont(long id){}
    
    @Inject
    PaymentTypeRepository paymentTypeRepository;
    
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public PaymentTypeCont protectCreate(@Context SecurityContext identity, PaymentTypeCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var paymentType = paymentTypeRepository.create(body);
        return new PaymentTypeCont(paymentType.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public PaymentType protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var paymentType = paymentTypeRepository.getById(id);
        return paymentType;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public PaymentTypeCont protectUpdate(@Context SecurityContext identity, PaymentTypeUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var paymentType = paymentTypeRepository.update(updateBody);
        return new PaymentTypeCont(paymentType.getId());
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<PaymentTypeDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam PaymentTypeParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return paymentTypeRepository.findAllUsingParameter(param, true);
    }
    
    // Maintainer Section
    
    @GET
    @Path(PROTECTED + "/ids")
    public List<PaymentTypeDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return paymentTypeRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(PROTECTED + "/id")
    public PaymentTypeDto protectedFindById(@RestQuery Long id) {
        return paymentTypeRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }

    @GET
    @Path(MAINTAINER + "/id")
    public PaymentTypeDto maintainerFindById(@RestQuery Long id) {
        return paymentTypeRepository.findByIdAsDto(id)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
}
