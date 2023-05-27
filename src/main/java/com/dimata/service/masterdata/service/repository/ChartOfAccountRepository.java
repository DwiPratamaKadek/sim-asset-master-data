package com.dimata.service.masterdata.service.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.dimata.service.masterdata.client.OrganizationClient;
import com.dimata.service.masterdata.dto.ChartOfAccountDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.ChartOfAccountParam;
import com.dimata.service.masterdata.model.body.ChartOfAccountCreateBody;
import com.dimata.service.masterdata.model.body.ChartOfAccountUpdateBody;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;
import com.dimata.service.masterdata.model.entity.ChartOfAccount;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

@ApplicationScoped
public class ChartOfAccountRepository implements PanacheRepository<ChartOfAccount>{

    @Inject
    @RestClient
    OrganizationClient organizationClient;
    
    @Inject
	ChartOfAccountRepository chartOfAccountRepository;

    public ChartOfAccount create(@Valid ChartOfAccountCreateBody body){
        Objects.requireNonNull(body, "createInput");

        var organization = organizationClient.getOrganization(
        		body.companyId(),
                body.divisionId(),
        		body.departmentId(),
                body.locationId(),
        		body.applicationId()
		);

        return createInput(body, organization);
    }

    private ChartOfAccount createInput(ChartOfAccountCreateBody input, OrganizationClientRes res){
        var coa = input.mapToCreate(res);
        chartOfAccountRepository.persist(coa);
        return coa;
    }

    public ChartOfAccount update(@Valid ChartOfAccountUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var coa = getById(body.id());
        var organization = organizationClient.getOrganization(
        		body.companyId(),
                body.divisionId(),
        		body.departmentId(),
                body.locationId(),
        		body.applicationId()
		);
        return updateInput(coa, body, organization);
    }

    public ChartOfAccount getById(long id){
        return chartOfAccountRepository.findById(id);
    }

    private ChartOfAccount updateInput(ChartOfAccount chartOfAccount, ChartOfAccountUpdateBody body, OrganizationClientRes res){
        return body.mapToUpdate(chartOfAccount, res);
    }

    public List<ChartOfAccount> getAll(){
        var panacheQuery = chartOfAccountRepository.findAll();
        return panacheQuery.list();
    }

    public List<ChartOfAccountDto> findAllUsingParameter(ChartOfAccountParam parameter, boolean activeOnly) {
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

		return find.project(ChartOfAccountDto.class).list();
	}
}
