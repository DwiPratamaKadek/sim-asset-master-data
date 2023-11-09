package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import com.dimata.service.masterdata.client.OrganizationClient;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;
import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.PaymentSystemDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.PaymentSystemParam;
import com.dimata.service.masterdata.model.body.PaymentSystemCreateBody;
import com.dimata.service.masterdata.model.body.PaymentSystemUpdateBody;
import com.dimata.service.masterdata.model.entity.PaymentSystem;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class PaymentSystemRepository implements PanacheRepository<PaymentSystem>{
    
    @Inject
	PaymentSystemRepository paymentSystemRepository;

    @Inject
    @RestClient
    OrganizationClient organizationClient;
    
    public PaymentSystem create(@Valid PaymentSystemCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private PaymentSystem createInput(PaymentSystemCreateBody input){
        OrganizationClientRes org = findOrg(
                input.companyId(), input.divisionId(), input.departmentId(), input.locationId(), input.applicationId()
        );
        var paymentSystem = input.mapToCreate(org);
        paymentSystemRepository.persist(paymentSystem);
        return paymentSystem;
    }

    public PaymentSystem update(@Valid PaymentSystemUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        OrganizationClientRes org = findOrg(
                body.companyId(), body.divisionId(), body.departmentId(), body.locationId(), body.applicationId()
        );
        var paymentSystem = getById(body.id());
        return updateInput(paymentSystem, body, org);
    }

    public PaymentSystem getById(long id){
        return paymentSystemRepository.findById(id);
    }

    private PaymentSystem updateInput(PaymentSystem paymentSystem, PaymentSystemUpdateBody body, OrganizationClientRes org){
        return body.mapToUpdate(paymentSystem, org);
    }

    public List<PaymentSystemDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(PaymentSystemDto.class).list();
    }

    public Optional<PaymentSystemDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(PaymentSystemDto.class)
            .firstResultOptional();
    }

    public List<PaymentSystemDto> findAllUsingParameter(PaymentSystemParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getName())) {
				whereList.add("name like :name");
				sqlArgs.put("name", "%" + parameter.getName() + "%");
			}

            if (parameter.getIsDownPayment() != null) {
                whereList.add("isDownPayment= :isDownPayment");
                sqlArgs.put("isDownPayment", parameter.getIsDownPayment());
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

		return find.project(PaymentSystemDto.class).list();
	}

     public List<PaymentSystemDto> findAllWithoutParameter(PaymentSystemParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getName())) {
				whereList.add("name like :name");
				sqlArgs.put("name", "%" + parameter.getName() + "%");
			}

            if (parameter.getIsDownPayment() != null) {
                whereList.add("isDownPayment= :isDownPayment");
                sqlArgs.put("isDownPayment", parameter.getIsDownPayment());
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

		// if(parameter.getPage() != null) {
		// 	find.page(parameter.getPage());
		// }

		return find.project(PaymentSystemDto.class).list();
	}

    private OrganizationClientRes findOrg(Long comId, Long divId, Long depId, Long locId, Long appId) {
        return organizationClient.getOrganization(
                comId, divId, depId, locId, appId
        );
    }
}
