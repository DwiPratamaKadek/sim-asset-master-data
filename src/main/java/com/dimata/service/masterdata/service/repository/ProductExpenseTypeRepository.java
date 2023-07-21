package com.dimata.service.masterdata.service.repository;

import com.dimata.service.masterdata.client.ProductClient;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.exception.FormatException;
import com.dimata.service.masterdata.model.body.ProductExpenseTypeCreationBody;
import com.dimata.service.masterdata.model.entity.ExpenseType;
import com.dimata.service.masterdata.model.entity.ProductExpenseType;
import com.dimata.service.masterdata.model.entity.embedded.ProductExpenseTypeId;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Validator;
import org.apache.commons.lang3.StringUtils;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.Objects;
import java.util.Optional;

@ApplicationScoped
public class ProductExpenseTypeRepository implements PanacheRepositoryBase<ProductExpenseType, ProductExpenseTypeId> {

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

        var entity = findByProductId(body.productId())
                .orElse(null);

        if(entity != null) {
            // Kalo mirip kita return entity langsung
            if(isExpenseTypeSame(entity, body.expenseTypeId())) {
                return entity;
            }else {
                return updateExpenseType(entity, body.expenseTypeId());
            }
        }else {
            var product = productClient.getDetailProduct(body.productId(), body.tenantId());
            var expense = expenseTypeRepository.findByIdOptional(body.expenseTypeId())
                    .orElseThrow(() -> new DataNotFoundException(ExceptionCode.EXPENSE_TYPE_NOT_FOUND));

            entity = body.mapToEntity(product, expense);
            persist(entity);
            return entity;
        }
    }

    private boolean isExpenseTypeSame(ProductExpenseType pet, long expenseTypeId) {
        return pet.getExpenseType().getId().equals(expenseTypeId);
    }

    private ProductExpenseType updateExpenseType(ProductExpenseType pet, Long expenseTypeId) {
        // Karena tidak bisa update embeddedId maka kita buat ulang

        var expense = expenseTypeRepository.findByIdOptional(expenseTypeId)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.EXPENSE_TYPE_NOT_FOUND));

        delete(pet);

        var recreate = new ProductExpenseType();
        recreate.setId(new ProductExpenseTypeId(pet.getProductId(), expense));
        recreate.setProductName(pet.getProductName());
        persist(recreate);

        return pet;
    }


    public Optional<ProductExpenseType> findByProductId(long productId) {
        return find("id.productId = ?1", productId).firstResultOptional();
    }

    public <T> Optional<T> findByProductIdAsDto(Class<T> clazzDto, String query, long productId) {
        var tempQuery = query;

        if(StringUtils.isBlank(query)) {
            tempQuery = "FROM ProductExpenseType pet";
        }

        return find(tempQuery + " WHERE pet.id.productId = ?1", productId)
                .project(clazzDto)
                .firstResultOptional();
    }
}
