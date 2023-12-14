package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.TaxPeriodDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.TaxPeriodParam;
import com.dimata.service.masterdata.model.body.TaxPeriodCreateBody;
import com.dimata.service.masterdata.model.body.TaxPeriodUpdateBody;
import com.dimata.service.masterdata.model.entity.TaxPeriod;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class TaxPeriodRepository implements PanacheRepository<TaxPeriod>{
    
    @Inject
    TaxPeriodRepository taxPeriodCrud;

    public TaxPeriod create(@Valid TaxPeriodCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private TaxPeriod createInput(TaxPeriodCreateBody input){
        var taxPeriod = input.mapToCreate();
        taxPeriodCrud.persist(taxPeriod);
        return taxPeriod;
    }

    public TaxPeriod update(@Valid TaxPeriodUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var taxPeriod = getById(body.id());
        return updateInput(taxPeriod, body);
    }

    public TaxPeriod getById(long id){
        return taxPeriodCrud.findById(id);
    }

    public TaxPeriodDto getByIdAsDto(long id){
        return taxPeriodCrud.find("id = ?1", id)
                .project(TaxPeriodDto.class)
                .firstResultOptional()
                .orElseThrow(() -> new DataNotFoundException(ExceptionCode.TAX_PERIOD_NOT_FOUND));
    }

    public TaxPeriod updateInput(TaxPeriod taxPeriod, TaxPeriodUpdateBody body){
        return body.mapToUpdate(taxPeriod);
    }

    public List<TaxPeriod> getAll(){
        var panacheQuery = taxPeriodCrud.findAll();
        return panacheQuery.list();
    }
    
    public List<TaxPeriodDto> findAllUsingParameter(TaxPeriodParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getTaxPeriodTitle())) {
				whereList.add("taxPeriodTitle = :taxPeriodTitle");
				sqlArgs.put("taxPeriodTitle", parameter.getTaxPeriodTitle());
			}

            if (parameter.getStartDate() != null) {
				whereList.add("startDate = :startDate");
				sqlArgs.put("startDate", parameter.getStartDate());
			}

            if (parameter.getEndDate() != null) {
				whereList.add("endDate = :endDate");
				sqlArgs.put("endDate", parameter.getEndDate());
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

        if (!parameter.isNoLmt()) {
            if(parameter.getPage() != null) {
                find.page(parameter.getPage());
            }
        }

		return find.project(TaxPeriodDto.class).list();
	}
}
