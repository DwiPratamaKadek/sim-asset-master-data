package com.dimata.service.masterdata.controller;

import java.util.List;

import com.dimata.service.masterdata.core.security.mechanism.DimataUserPrincipal;
import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.dto.DocumentDto;
import com.dimata.service.masterdata.dto.request.DocumentParam;
import com.dimata.service.masterdata.model.body.DocumentCreateBody;
import com.dimata.service.masterdata.model.body.DocumentUpdateBody;
import com.dimata.service.masterdata.model.entity.Document;
import com.dimata.service.masterdata.service.repository.DocumentRepository;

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
public class DocumentController {
        
    public static final String BASE_URL = "/document";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    private record DocumentCont(long id){}
    
    @Inject
    DocumentRepository documentRepository;
    
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public DocumentCont protectCreate(@Context SecurityContext identity, DocumentCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var document = documentRepository.create(body);
        return new DocumentCont(document.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Document protectGetById(@Context SecurityContext identity,@RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var Document = documentRepository.getById(id);
        return Document;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public DocumentCont protectUpdate(@Context SecurityContext identity, DocumentUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var document = documentRepository.update(updateBody);
        return new DocumentCont(document.getId());
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<Document> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        return documentRepository.getAll();
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<DocumentDto> protectGetLocationList(@Context SecurityContext sc, @BeanParam DocumentParam param) {
    	var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        param.setTenantId(principal.getTenantId());
        return documentRepository.findByQueryWrapper(DocumentDto.class, param.getWrapper());
    }

}
