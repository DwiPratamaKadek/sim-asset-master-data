package com.dimata.service.masterdata.controller;

import com.dimata.service.masterdata.core.security.mechanism.DimataUserPrincipal;
import com.dimata.service.masterdata.core.util.CommonStatic;
import com.dimata.service.masterdata.core.util.JustId;
import com.dimata.service.masterdata.dto.ExpenseTypeDto;
import com.dimata.service.masterdata.dto.ProductExpenseTypeDto;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.model.body.ExpenseTypeCreationBody;
import com.dimata.service.masterdata.model.body.ExpenseTypeUpdateBody;
import com.dimata.service.masterdata.model.body.ProductExpenseTypeCreationBody;
import com.dimata.service.masterdata.model.param.ExpenseTypeParam;
import com.dimata.service.masterdata.service.repository.ExpenseTypeRepository;
import com.dimata.service.masterdata.service.repository.ProductExpenseTypeRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.SecurityContext;
import org.jboss.resteasy.reactive.RestPath;

import java.util.List;

@Path(CommonStatic.V1)
public class ExpenseTypeController {

    @Inject
    ExpenseTypeRepository expenseTypeRepository;

    @Inject
    ProductExpenseTypeRepository productExpenseTypeRepository;

    @POST
    @Path("/protect/expense-type")
    @Transactional
    public JustId protectCreateExpenseType(ExpenseTypeCreationBody body) {
        var entity = expenseTypeRepository.create(body);
        return new JustId(entity.getId());
    }

    @POST
    @Path("/protect/expense-type/product")
    @Transactional
    public void protectCreateProductExpenseType(@Context SecurityContext sc, ProductExpenseTypeCreationBody body) {
        var principal = (DimataUserPrincipal) sc.getUserPrincipal();
        productExpenseTypeRepository.create(body.withTenantId(principal.getTenantId()));
    }

    @PUT
    @Path("/protect/expense-type/{id}")
    @Transactional
    public JustId protectUpdateExpenseType(@RestPath long id, ExpenseTypeUpdateBody body) {
        var entity = expenseTypeRepository.update(id, body);
        return new JustId(entity.getId());
    }

    @GET
    @Path("/protect/expense-type/list")
    public List<ExpenseTypeDto> protectGetForList(@BeanParam ExpenseTypeParam param) {
        return expenseTypeRepository.findUseWrapperAsDto(ExpenseTypeDto.class, ExpenseTypeDto.getWrapper(param));
    }

    @GET
    @Path("/protect/expense-type/{id}")
    public ExpenseTypeDto protectGetDetail(@RestPath long id) {
        return expenseTypeRepository.findByIdAsDto(ExpenseTypeDto.class, "", id)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.EXPENSE_TYPE_NOT_FOUND));
    }

    @GET
    @Path("/protect/expense-type/product/{productId}")
    public ProductExpenseTypeDto protectGetProductExpenseType(@RestPath long productId) {
        return productExpenseTypeRepository.findByProductIdAsDto(
                        ProductExpenseTypeDto.class,
                        ProductExpenseTypeDto.SQL_AND_JOIN,
                        productId
                )
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.PRODUCT_EXPENSE_TYPE_NOT_FOUND));
    }

    // Maintiner

    @GET
    @Path("/maintainer/expense-type/{id}")
    public ExpenseTypeDto maintainerGetDetail(@RestPath long id) {
        return expenseTypeRepository.findByIdAsDto(ExpenseTypeDto.class, "", id)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.EXPENSE_TYPE_NOT_FOUND));
    }

    @GET
    @Path("/maintainer/expense-type/product/{productId}")
    public ProductExpenseTypeDto maintainerGetProductExpenseType(@RestPath long productId) {
        return productExpenseTypeRepository.findByProductIdAsDto(
                        ProductExpenseTypeDto.class,
                        ProductExpenseTypeDto.SQL_AND_JOIN,
                        productId
                )
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.PRODUCT_EXPENSE_TYPE_NOT_FOUND));
    }

}
