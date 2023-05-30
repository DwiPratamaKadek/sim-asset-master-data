package com.dimata.service.masterdata.controller;

import java.util.List;

import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.DocStatusDto;
import com.dimata.service.masterdata.dto.request.DocStatusParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.DocStatusCreateBody;
import com.dimata.service.masterdata.model.body.DocStatusUpdateBody;
import com.dimata.service.masterdata.model.entity.DocStatus;
import com.dimata.service.masterdata.service.repository.DocStatusRepository;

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
public class DocStatusController {
    
    public static final String BASE_URL = "/docStatus";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record DocStatusCont(long id){}
    
    @Inject
    DocStatusRepository docStatusRepository;
    
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public DocStatusCont protectCreate(@Context SecurityContext identity, DocStatusCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var docStatus = docStatusRepository.create(body);
        return new DocStatusCont(docStatus.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public DocStatus protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var docStatus = docStatusRepository.getById(id);
        return docStatus;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public DocStatusCont protectUpdate(@Context SecurityContext identity, DocStatusUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var docStatus = docStatusRepository.update(updateBody);
        return new DocStatusCont(docStatus.getId());
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<DocStatusDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam DocStatusParam param) {
    	//var principal = (DimataUserPrincipal) sc.getUserPrincipal();
    	//param.setApplicationId(principal.getAppId());
    	return docStatusRepository.findAllUsingParameter(param, true);
    }
    
    // Maintainer Section
    
    @GET
    @Path(PROTECTED + "/ids")
    public List<DocStatusDto> maintainerFindByIds(@RestQuery List<Long> ids) {
        return docStatusRepository.findInByIdAsDto(ids);
    }

    @GET
    @Path(PROTECTED + "/id")
    public DocStatusDto maintainerFindById(@RestQuery Long id) {
        return docStatusRepository.findByIdAsDto(id)
            .orElseThrow(() -> new DataNotFoundException(ExceptionCode.ACTIVITY_NOT_FOUND));
    }
}
