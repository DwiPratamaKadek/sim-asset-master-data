package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.CategoryDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.CategoryParam;
import com.dimata.service.masterdata.model.body.CategoryCreateBody;
import com.dimata.service.masterdata.model.body.CategoryUpdateBody;
import com.dimata.service.masterdata.model.entity.Category;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class CategoryRepository implements PanacheRepository<Category>{

	@Inject
	CategoryRepository categoryCrud;

    public Category create(@Valid CategoryCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Category createInput(CategoryCreateBody input){
        var category = input.mapToCreate();
        categoryCrud.persist(category);
        return category;
    }

    public Category update(@Valid CategoryUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var category = getById(body.id());
        return updateInput(category, body);
    }

    public Category getById(long id){
        return categoryCrud.findById(id);
    }

    public Category updateInput(Category category, CategoryUpdateBody body){
        return body.mapToUpdate(category);
    }

    public List<Category> getAll(){
        var panacheQuery = categoryCrud.findAll();
        return panacheQuery.list();
    }

    public List<CategoryDto> findAllUsingParameter(CategoryParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getCategoryName())) {
				whereList.add("categoryName like :categoryName");
				sqlArgs.put("categoryName", "%" + parameter.getCategoryName() + "%");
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

		return find.project(CategoryDto.class).list();
	}
}