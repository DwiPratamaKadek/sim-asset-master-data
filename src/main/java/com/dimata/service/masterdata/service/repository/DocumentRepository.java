package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.dimata.service.masterdata.core.db.QueryWrapper;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.DocumentDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.DocumentParam;
import com.dimata.service.masterdata.model.body.DocumentCreateBody;
import com.dimata.service.masterdata.model.body.DocumentUpdateBody;
import com.dimata.service.masterdata.model.entity.Document;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class DocumentRepository implements PanacheRepository<Document>{
    
    @Inject
	DocumentRepository documentRepository;
    
    public Document create(@Valid DocumentCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Document createInput(DocumentCreateBody input){
        var document = input.mapToCreate();
        documentRepository.persist(document);
        return document;
    }

    public Document update(@Valid DocumentUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var document = getById(body.id());
        return updateInput(document, body);
    }

    public Document getById(long id){
        return documentRepository.findById(id);
    }

    private Document updateInput(Document document, DocumentUpdateBody body){
        return body.mapToUpdate(document);
    }

    public List<Document> getAll(){
        var panacheQuery = documentRepository.findAll();
        return panacheQuery.list();
    }

    public <T> List<T> findByQueryWrapper(Class<T> dtoClazz, QueryWrapper wrapper) {
        Objects.requireNonNull(dtoClazz);
        Objects.requireNonNull(wrapper);

        PanacheQuery<Document> find;

        if(wrapper.getSort() != null) {
            find = find(wrapper.generateQuery(), wrapper.getSort(), wrapper.getArgs());
        }else {
            find = find(wrapper.generateQuery(), wrapper.getArgs());
        }

        if(wrapper.getPage() != null) {
            find.page(wrapper.getPage());
        }

        return find.project(dtoClazz).list();
    }

    public List<DocumentDto> findAllUsingParameter(DocumentParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getTitle())) {
				whereList.add("title like :title");
				sqlArgs.put("title", "%" + parameter.getTitle() + "%");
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

		return find.project(DocumentDto.class).list();
	}
}
