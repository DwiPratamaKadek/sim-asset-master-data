package com.dimata.service.masterdata.service.crud;

import java.util.List;
import java.util.Objects;

import com.dimata.service.masterdata.model.body.CategoryBody;
import com.dimata.service.masterdata.model.entity.Category;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

@ApplicationScoped
public class CategoryCrud {
    public Category create(@Valid CategoryBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Category createInput(CategoryBody input){
        var category = input.mapToCreate();
        category.persist();
        return category;
    }

    public Category update(@Valid CategoryBody body){
        Objects.requireNonNull(body, "updateInput");
        var category = getById(body.id());
        return updateInput(category, body);
    }

    public Category getById(long id){
        return Category.findById(id);
    }

    public Category updateInput(Category category, CategoryBody body){
        return body.mapToUpdate(category);
    }

    public List<Category> getAll(){
        var panacheQuery = Category.findAll();
        return panacheQuery.list();
    }
}
