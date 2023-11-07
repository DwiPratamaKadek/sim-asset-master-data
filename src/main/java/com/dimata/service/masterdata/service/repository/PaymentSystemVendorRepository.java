package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.PaymentSystemVendorDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.PaymentSystemParam;
import com.dimata.service.masterdata.model.body.PaymentSystemVendorCreateBody;
import com.dimata.service.masterdata.model.body.PaymentSystemVendorUpdateBody;
import com.dimata.service.masterdata.model.entity.PaymentSystemVendor;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class PaymentSystemVendorRepository implements PanacheRepository<PaymentSystemVendor>{
    
    @Inject
	PaymentSystemVendorRepository paymentSystemVendorRepository;
    
    public PaymentSystemVendor create(@Valid PaymentSystemVendorCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private PaymentSystemVendor createInput(PaymentSystemVendorCreateBody input){
        var paymentSystemVendor = input.mapToCreate();
        paymentSystemVendorRepository.persist(paymentSystemVendor);
        return paymentSystemVendor;
    }

    public PaymentSystemVendor update(@Valid PaymentSystemVendorUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var paymentSystemVendor = getById(body.id());
        return updateInput(paymentSystemVendor, body);
    }

    public PaymentSystemVendor getById(long id){
        return paymentSystemVendorRepository.findById(id);
    }

    private PaymentSystemVendor updateInput(PaymentSystemVendor paymentSystemVendor, PaymentSystemVendorUpdateBody body){
        return body.mapToUpdate(paymentSystemVendor);
    }

    public List<PaymentSystemVendorDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(PaymentSystemVendorDto.class).list();
    }

    public Optional<PaymentSystemVendorDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(PaymentSystemVendorDto.class)
            .firstResultOptional();
    }

    public List<PaymentSystemVendorDto> findAllUsingParameter(PaymentSystemParam parameter, boolean activeOnly) {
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

		return find.project(PaymentSystemVendorDto.class).list();
	}


    public List<PaymentSystemVendorDto> findAllWithoutParameter(PaymentSystemParam parameter, boolean activeOnly) {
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

		// if(parameter.getPage() != null) {
		// 	find.page(parameter.getPage());
		// }

		return find.project(PaymentSystemVendorDto.class).list();
	}
    
}
