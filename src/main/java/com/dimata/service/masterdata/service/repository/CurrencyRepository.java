package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.CurrencyDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.CurrencyParam;
import com.dimata.service.masterdata.model.body.CurrencyCreateBody;
import com.dimata.service.masterdata.model.body.CurrencyUpdateBody;
import com.dimata.service.masterdata.model.entity.Currency;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class CurrencyRepository implements PanacheRepository<Currency>{
        
    @Inject
	CurrencyRepository currencyRepository;
    
    public Currency create(@Valid CurrencyCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Currency createInput(CurrencyCreateBody input){
        var currency = input.mapToCreate();
        currencyRepository.persist(currency);
        return currency;
    }

    public Currency update(@Valid CurrencyUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var coa = getById(body.id());
        return updateInput(coa, body);
    }

    public Currency getById(long id){
        return currencyRepository.findById(id);
    }

    private Currency updateInput(Currency currency, CurrencyUpdateBody body){
        return body.mapToUpdate(currency);
    }

    public List<Currency> getAll(){
        var panacheQuery = currencyRepository.findAll();
        return panacheQuery.list();
    }

    public List<CurrencyDto> findAllUsingParameter(CurrencyParam parameter, boolean activeOnly) {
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

		return find.project(CurrencyDto.class).list();
	}
}
