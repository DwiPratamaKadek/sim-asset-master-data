package com.dimata.service.masterdata.service.repository;

import com.dimata.service.masterdata.core.db.QueryWrapper;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.exception.FormatException;
import com.dimata.service.masterdata.model.body.ExpenseTypeCreationBody;
import com.dimata.service.masterdata.model.body.ExpenseTypeUpdateBody;
import com.dimata.service.masterdata.model.entity.ExpenseType;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Validator;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@ApplicationScoped
public class ExpenseTypeRepository implements PanacheRepository<ExpenseType> {

    public static final String EXPENSE_TYPE_FROM = "FROM ExpenseType et";

    @Inject
    Validator validator;

    public ExpenseType create(ExpenseTypeCreationBody body) {
        Objects.requireNonNull(body);
        FormatException.validateObject(body, validator);

        var expense = body.mapToEntity();
        persist(expense);
        return expense;
    }

    public ExpenseType update(long id, ExpenseTypeUpdateBody body) {
        Objects.requireNonNull(body);

        var expense = findByIdOptional(id)
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.EXPENSE_TYPE_NOT_FOUND));

        body.update(expense);
        return expense;
    }

    public <T> Optional<T> findByIdAsDto(Class<T> clazzDto, String query, long id) {
        Objects.requireNonNull(clazzDto);
        Objects.requireNonNull(query);

        var tempQuery = query;

        if(StringUtils.isBlank(query)) {
            tempQuery = EXPENSE_TYPE_FROM;
        }

        return find(tempQuery + " WHERE et.id = ?1", id)
                .project(clazzDto)
                .firstResultOptional();
    }

    public <T> List<T> findUseWrapperAsDto(Class<T> clazzDto, QueryWrapper wrapper) {
        Objects.requireNonNull(clazzDto);
        Objects.requireNonNull(wrapper);

        var query = wrapper.generateQuery();
        var panache = find(query, wrapper.getSort(), wrapper.getArgs());

        if(wrapper.getPage() != null) {
            panache.page(wrapper.getPage());
        }

        return panache.project(clazzDto).list();
    }
}
