package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.TaxTypeDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.TaxTypeParam;
import com.dimata.service.masterdata.model.body.TaxTypeCreateBody;
import com.dimata.service.masterdata.model.body.TaxTypeUpdateBody;
import com.dimata.service.masterdata.model.entity.TaxType;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped

public class TaxTypeRepository implements PanacheRepository<TaxType>{
    
    @Inject
    TaxTypeRepository taxTypeCrud;

    public TaxType create(@Valid TaxTypeCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private TaxType createInput(TaxTypeCreateBody input){
        var taxType = input.mapToCreate();
        taxTypeCrud.persist(taxType);
        return taxType;
    }

    public TaxType update(@Valid TaxTypeUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var taxType = getById(body.id());
        return updateInput(taxType, body);
    }

    public TaxType getById(long id){
        return taxTypeCrud.findById(id);
    }

    public TaxType updateInput(TaxType taxType, TaxTypeUpdateBody body){
        return body.mapToUpdate(taxType);
    }

    public List<TaxType> getAll(){
        var panacheQuery = taxTypeCrud.findAll();
        return panacheQuery.list();
    }

    public List<TaxTypeDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(TaxTypeDto.class).list();
    }

    public Optional<TaxTypeDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(TaxTypeDto.class)
            .firstResultOptional();
    }
    
    public List<TaxTypeDto> findAllUsingParameter(TaxTypeParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getTaxTypeTitle())) {
				whereList.add("taxTypeTitle = :taxTypeTitle");
				sqlArgs.put("taxTypeTitle", parameter.getTaxTypeTitle());
			}

            if (parameter.getTaxTypeValue() != null) {
				whereList.add("taxTypeValue = :taxTypeValue");
				sqlArgs.put("taxTypeValue", parameter.getTaxTypeValue());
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

		return find.project(TaxTypeDto.class).list();
	}
    
}
