package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.PaymentTypeDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.PaymentTypeParam;
import com.dimata.service.masterdata.model.body.PaymentTypeCreateBody;
import com.dimata.service.masterdata.model.body.PaymentTypeUpdateBody;
import com.dimata.service.masterdata.model.entity.PaymentType;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class PaymentTypeRepository implements PanacheRepository<PaymentType> {
    
    @Inject
	PaymentTypeRepository paymentTypeRepository;
    
    public PaymentType create(@Valid PaymentTypeCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private PaymentType createInput(PaymentTypeCreateBody input){
        var paymentType = input.mapToCreate();
        paymentTypeRepository.persist(paymentType);
        return paymentType;
    }

    public PaymentType update(@Valid PaymentTypeUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var paymentType = getById(body.id());
        return updateInput(paymentType, body);
    }

    public PaymentType getById(long id){
        return paymentTypeRepository.findById(id);
    }

    private PaymentType updateInput(PaymentType paymentType, PaymentTypeUpdateBody body){
        return body.mapToUpdate(paymentType);
    }

    public List<PaymentTypeDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(PaymentTypeDto.class).list();
    }

    public Optional<PaymentTypeDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(PaymentTypeDto.class)
            .firstResultOptional();
    }

    public List<PaymentTypeDto> findAllUsingParameter(PaymentTypeParam parameter, boolean activeOnly) {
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

		return find.project(PaymentTypeDto.class).list();
	}
}
