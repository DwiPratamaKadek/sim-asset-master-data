package com.dimata.service.masterdata.service.repository;

import com.dimata.service.masterdata.client.ProductClient;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.exception.FormatException;
import com.dimata.service.masterdata.model.body.ProductExpenseTypeCreationBody;
import com.dimata.service.masterdata.model.entity.ProductExpenseType;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Validator;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.Objects;

@ApplicationScoped
public class ProductExpenseTypeRepository implements PanacheRepository<ProductExpenseType> {

    @Inject
    Validator validator;

    @Inject
    ExpenseTypeRepository expenseTypeRepository;

    @Inject
    @RestClient
    ProductClient productClient;

    public ProductExpenseType create(ProductExpenseTypeCreationBody body) {
        Objects.requireNonNull(body);
        FormatException.validateObject(body, validator);

        var product = productClient.getDetailProduct(body.productId(), body.tenantId());
        var expense = expenseTypeRepository.findByIdOptional(body.expenseTypeId())
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.EXPENSE_TYPE_NOT_FOUND));

        var entity = body.mapToEntity(product, expense);
        persist(entity);
        return entity;
    }
}
