package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.RealizationDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.RealizationParam;
import com.dimata.service.masterdata.model.body.RealizationCreateBody;
import com.dimata.service.masterdata.model.body.RealizationUpdateBody;
import com.dimata.service.masterdata.model.entity.Realization;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class RealizationRepository implements PanacheRepository<Realization> {
    
    @Inject
	RealizationRepository realizationRepository;
    
    public Realization create(@Valid RealizationCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Realization createInput(RealizationCreateBody input){
        var realization = input.mapToCreate();
        realizationRepository.persist(realization);
        return realization;
    }

    public Realization update(@Valid RealizationUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var realization = getById(body.id());
        return updateInput(realization, body);
    }

    public Realization getById(long id){
        return realizationRepository.findById(id);
    }

    private Realization updateInput(Realization realization, RealizationUpdateBody body){
        return body.mapToUpdate(realization);
    }

    public List<RealizationDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(RealizationDto.class).list();
    }

    public Optional<RealizationDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(RealizationDto.class)
            .firstResultOptional();
    }

    public List<RealizationDto> findAllUsingParameter(RealizationParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getName())) {
				whereList.add("name like :name");
				sqlArgs.put("name", "%" + parameter.getName() + "%");
			}

            if (parameter.getType() != null) {
                whereList.add("type = :type");
                sqlArgs.put("type", parameter.getType());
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

		return find.project(RealizationDto.class).list();
	}
}
