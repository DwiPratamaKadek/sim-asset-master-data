package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.DocStatusDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.DocStatusParam;
import com.dimata.service.masterdata.model.body.DocStatusCreateBody;
import com.dimata.service.masterdata.model.body.DocStatusUpdateBody;
import com.dimata.service.masterdata.model.entity.DocStatus;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class DocStatusRepository implements PanacheRepository<DocStatus>{
    
    @Inject
	DocStatusRepository docStatusRepository;
    
    public DocStatus create(@Valid DocStatusCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private DocStatus createInput(DocStatusCreateBody input){
        var docStatus = input.mapToCreate();
        docStatusRepository.persist(docStatus);
        return docStatus;
    }

    public DocStatus update(@Valid DocStatusUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var docStatus = getById(body.id());
        return updateInput(docStatus, body);
    }

    public DocStatus getById(long id){
        return docStatusRepository.findById(id);
    }

    private DocStatus updateInput(DocStatus docStatus, DocStatusUpdateBody body){
        return body.mapToUpdate(docStatus);
    }

    public List<DocStatusDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(DocStatusDto.class).list();
    }

    public Optional<DocStatusDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(DocStatusDto.class)
            .firstResultOptional();
    }

    public List<DocStatusDto> findAllUsingParameter(DocStatusParam parameter, boolean activeOnly) {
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

		return find.project(DocStatusDto.class).list();
	}
}
