package com.dimata.service.masterdata.controller;

import java.util.List;

import com.dimata.service.masterdata.dto.BudgetDTO;
import com.dimata.service.masterdata.dto.request.BudgetParam;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.BudgetCreateBody;
import com.dimata.service.masterdata.model.body.BudgetUpdateBody;
import com.dimata.service.masterdata.model.entity.Budget;
import com.dimata.service.masterdata.service.repository.BudgetRepository;
import org.jboss.resteasy.reactive.RestPath;

import com.dimata.service.masterdata.core.util.CommonStatic;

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
public class BudgetController {

    public static final String BASE_URL = "/budget";
    public static final String PROTECTED = CommonStatic.PROTEC + BASE_URL;
    public static final String MAINTAINER = CommonStatic.MAINTAINER + BASE_URL;
    private record BudgetCont(long id){}

    @Inject
    BudgetRepository budgetRepository;
    //CREATE
    @POST
    @Path(PROTECTED + "/create")
    @Transactional
    public BudgetCont protectCreate(@Context SecurityContext identity, BudgetCreateBody body){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var budget = budgetRepository.create(body);
        return new BudgetCont(budget.getId());
    }

    //GET DATA BY ID
    @GET
    @Path(PROTECTED + "/{id}")
    public Budget protectGetById(@Context SecurityContext identity, @RestPath long id) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var budget = budgetRepository.getById(id);
        return budget;
    }

    //UPDATE
    @PUT
    @Path(PROTECTED + "/{id}/update")
    @Transactional
    public BudgetCont protectUpdate(@Context SecurityContext identity, BudgetUpdateBody body, @RestPath long id){
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var updateBody = body.withId(id);
        var budget = budgetRepository.update(updateBody);
        return new BudgetCont(budget.getId());
    }

    //GET ALL
    @GET
    @Path(PROTECTED + "/listAll")
    public List<Budget> protectGetAll(@Context SecurityContext identity) {
        //var principal = (DimataUserPrincipal) identity.getUserPrincipal();
        var budget = budgetRepository.getAll();
        return budget;
    }

    //GET BY PARAM
    @GET
    @Path(PROTECTED + "/list")
    public List<BudgetDTO> protectBudgetList(@Context SecurityContext sc, @BeanParam BudgetParam param) {
        //var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        //param.setApplicationId(principal.getAppId());
        return budgetRepository.findAllUsingParameter(param, true);
    }

    // MAINTAINER SEC
    @GET
    @Path(MAINTAINER + "/{id}")
    public Budget maintainerGetById(@RestPath long id) {
        return budgetRepository.findByIdOptional(id)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.BUDGET_NOT_FOUND));
    }

}
