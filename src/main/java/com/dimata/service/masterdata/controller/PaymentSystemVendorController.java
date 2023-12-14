package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.PaymentSystemVendorDto;
import com.dimata.service.masterdata.dto.request.PaymentSystemParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.PaymentSystemVendorCreateBody;
import com.dimata.service.masterdata.model.body.PaymentSystemVendorUpdateBody;
import com.dimata.service.masterdata.model.entity.PaymentSystemVendor;
import com.dimata.service.masterdata.service.repository.PaymentSystemVendorRepository;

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
public class PaymentSystemVendorController {
        
    public static final String BASE_URL = "/paymentSystemVendor";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record PaymentSystemVendorCont(long id){}
    
    @Inject
    PaymentSystemVendorRepository paymentSystemVendorRepository;
    
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public PaymentSystemVendorCont protectCreate(@Context SecurityContext identity, PaymentSystemVendorCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var paymentSystemVendor = paymentSystemVendorRepository.create(body);
        return new PaymentSystemVendorCont(paymentSystemVendor.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public PaymentSystemVendor protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var paymentSystem = paymentSystemVendorRepository.getById(id);
        return paymentSystem;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public PaymentSystemVendorCont protectUpdate(@Context SecurityContext identity, PaymentSystemVendorUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var paymentSystemVendor = paymentSystemVendorRepository.update(updateBody);
        return new PaymentSystemVendorCont(paymentSystemVendor.getId());
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<PaymentSystemVendorDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam PaymentSystemParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return paymentSystemVendorRepository.findAllUsingParameter(param, param.getIsActive());
    }

       @GET
    @Path(PROTECTED + "/list-all")
    public List<PaymentSystemVendorDto> protectGetLocationListAll(@Context SecurityContext sc, @BeanParam PaymentSystemParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return paymentSystemVendorRepository.findAllWithoutParameter(param, true);
    }
    
    // Maintainer Section
    
    @GET
    @Path(MAINTAINER + "/ids")
    public List<PaymentSystemVendorDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return paymentSystemVendorRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(MAINTAINER + "/id")
    public PaymentSystemVendorDto maintainerFindById(@RestQuery Long id) {
        return paymentSystemVendorRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
}
