package com.dimata.service.masterdata.service.crud;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.CategoryDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.CategoryParam;
import com.dimata.service.masterdata.model.body.CategoryBody;
import com.dimata.service.masterdata.model.entity.Category;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class CategoryCrud implements PanacheRepository<Category>{

	@Inject
	CategoryCrud categoryCrud;

    public Category create(@Valid CategoryBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Category createInput(CategoryBody input){
        var category = input.mapToCreate();
        categoryCrud.persist(category);
        return category;
    }

    public Category update(@Valid CategoryBody body){
        Objects.requireNonNull(body, "updateInput");
        var category = getById(body.id());
        return updateInput(category, body);
    }

    public Category getById(long id){
        return categoryCrud.findById(id);
    }

    public Category updateInput(Category category, CategoryBody body){
        return body.mapToUpdate(category);
    }

    public List<Category> getAll(){
        var panacheQuery = categoryCrud.findAll();
        return panacheQuery.list();
    }

    public List<CategoryDto> findAllUsingParameter() {
		var find = findAll();

		return find.project(CategoryDto.class).list();
	}
}
