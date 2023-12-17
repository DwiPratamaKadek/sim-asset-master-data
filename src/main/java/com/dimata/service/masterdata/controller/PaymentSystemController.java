package com.dimata.service.masterdata.controller;

import java.util.List;

import com.dimata.service.masterdata.client.OrganizationClient;
import com.dimata.service.masterdata.core.security.mechanism.DimataUserPrincipal;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.PaymentSystemDto;
import com.dimata.service.masterdata.dto.request.PaymentSystemParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.PaymentSystemCreateBody;
import com.dimata.service.masterdata.model.body.PaymentSystemUpdateBody;
import com.dimata.service.masterdata.model.entity.PaymentSystem;
import com.dimata.service.masterdata.service.repository.PaymentSystemRepository;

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
public class PaymentSystemController {
        
    public static final String BASE_URL = "/paymentSystem";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record PaymentSystemCont(long id){}
    
    @Inject
    PaymentSystemRepository paymentSystemRepository;
    
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public PaymentSystemCont protectCreate(@Context SecurityContext sc, PaymentSystemCreateBody body){
        var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        PaymentSystemCreateBody bodyWithAppId = body.withApplicationId(principal.getTenantId());
        var paymentSystem = paymentSystemRepository.create(bodyWithAppId);
        return new PaymentSystemCont(paymentSystem.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public PaymentSystem protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var paymentSystem = paymentSystemRepository.getById(id);
        return paymentSystem;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public PaymentSystemCont protectUpdate(@Context SecurityContext sc, PaymentSystemUpdateBody body, @RestPath long id){
        var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        var updateBody = body.withId(id, principal.getTenantId());
        var paymentSystem = paymentSystemRepository.update(updateBody);
        return new PaymentSystemCont(paymentSystem.getId());
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<PaymentSystemDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam PaymentSystemParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return paymentSystemRepository.findAllUsingParameter(param, param.getIsActive());
    }

       @GET
    @Path(PROTECTED + "/list-all")
    public List<PaymentSystemDto> protectGetLocationListAll(@Context SecurityContext sc, @BeanParam PaymentSystemParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return paymentSystemRepository.findAllWithoutParameter(param, true);
    }
    
    // Maintainer Section
    
    @GET
    @Path(MAINTAINER + "/ids")
    public List<PaymentSystemDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return paymentSystemRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(MAINTAINER + "/id")
    public PaymentSystemDto maintainerFindById(@RestQuery Long id) {
        return paymentSystemRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
}
