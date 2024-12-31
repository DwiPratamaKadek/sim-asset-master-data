package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.dimata.service.masterdata.dto.BudgetDTO;
import com.dimata.service.masterdata.dto.request.BudgetParam;
import com.dimata.service.masterdata.model.body.BudgetCreateBody;
import com.dimata.service.masterdata.model.body.BudgetUpdateBody;
import com.dimata.service.masterdata.model.entity.Budget;
import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.body.CurrencyUpdateBody;
import com.dimata.service.masterdata.model.entity.Currency;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class BudgetRepository implements PanacheRepository<Budget>{

    @Inject
    BudgetRepository budgetRepository;

    public Budget create(@Valid BudgetCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Budget createInput(BudgetCreateBody input){
        var budget = input.mapToCreate();
        budgetRepository.persist(budget);
        return budget;
    }

    public Budget update(@Valid BudgetUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var coa = getById(body.id());
        return updateInput(coa, body);
    }

    public Budget getById(long id){
        return budgetRepository.findById(id);
    }

    private Budget updateInput(Budget budget, BudgetUpdateBody body){
        return body.mapToUpdate(budget);
    }

    public List<Budget> getAll(){
        var panacheQuery = budgetRepository.findAll();
        return panacheQuery.list();
    }




    public List<BudgetDTO> findAllUsingParameter(BudgetParam parameter, boolean activeOnly) {
        Objects.requireNonNull(parameter);

        var queryBuilder = new StringBuilder();
        var sqlArgs = new HashMap<String, Object>();

        if (parameter.isOneFilled()) {

            var whereList = new ArrayList<String>();

            if (StringUtils.isNotBlank(parameter.getName())) {
                whereList.add("name like :name");
                sqlArgs.put("name", "%" + parameter.getName() + "%");
            }

            var whereQuery = whereList.stream().collect(Collectors.joining(" and "));
            queryBuilder.append(" where ").append(whereQuery);
        }

        if(activeOnly) {
            queryBuilder.append(" and status = :status");
            sqlArgs.put("status", CommonStatus.ACTIVE);
        }

        String query = sqlArgs.entrySet().stream()
                .map(entry -> entry.getKey() + "=:" + entry.getKey() )
                .collect( Collectors.joining(" and ") );

        var find = find(query, sqlArgs);

        if(parameter.getPage() != null) {
            find.page(parameter.getPage());
        }

        return find.project(BudgetDTO.class).list();
    }
}
