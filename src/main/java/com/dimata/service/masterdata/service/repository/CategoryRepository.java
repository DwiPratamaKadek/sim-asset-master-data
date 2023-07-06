package com.dimata.service.masterdata.service.repository;

import com.dimata.service.masterdata.client.JournalClient;
import com.dimata.service.masterdata.dto.CategoryDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.CategoryParam;
import com.dimata.service.masterdata.exception.FormatException;
import com.dimata.service.masterdata.model.body.CategoryCreateBody;
import com.dimata.service.masterdata.model.body.CategoryUpdateBody;
import com.dimata.service.masterdata.model.entity.Category;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Validator;
import org.apache.commons.lang3.StringUtils;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.*;
import java.util.stream.Collectors;

@ApplicationScoped
public class CategoryRepository implements PanacheRepository<Category>{

    @Inject
    @RestClient
    JournalClient journalClient;

    @Inject
    Validator validator;

    public Category create(CategoryCreateBody body){
        Objects.requireNonNull(body, "createInput");
        FormatException.validateObject(body, validator);
        return createInput(body);
    }

    private Category createInput(CategoryCreateBody input){
        var parent = Optional.ofNullable(input.categoryParent())
                .flatMap(id -> findByIdAndTenantId(id, input.tenantId()))
                .orElse(null);

        var coa = Optional.ofNullable(input.coaId())
                .map(id -> journalClient.getDetail(id, input.tenantId()))
                .orElse(null);

        var category = input.mapToCreate(parent, coa);
        persist(category);
        return category;
    }

    public Category update(long id, CategoryUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        FormatException.validateObject(body, validator);
        var category = getById(id);
        return updateInput(category, body);
    }

    public Category getById(long id){
        return findById(id);
    }

    /**
     * Mengambil category sesuai id dan tenantId. Hasil akan diprojected ke dtoClazz.
     * Jika selectQuery == null || selectQuery.isBlank() maka query default akan digunakan yaitu
     * <b>FROM Category c</b>.
     *
     * @param dtoClazz class projection
     * @param selectQuery select query. NOTE : Ini sampai join aja tidak boleh ada WHERE
     * @param id id category
     * @param tenantId id tenant
     * @return Optional category yang sudah diprojection.
     * @param <T> class projection
     */
    public <T> Optional<T> findByIdAndTenantIdAsDto(Class<T> dtoClazz, String selectQuery, long id, long tenantId) {
        var tempQuery = selectQuery;
        if(StringUtils.isBlank(selectQuery)) {
            tempQuery = "FROM Category c";
        }
        return find(tempQuery + " WHERE c.id = ?1 AND c.tenantId = ?2", id, tenantId)
                .project(dtoClazz)
                .firstResultOptional();
    }

    /**
     * Mengambil semua category sesuai tenantId. Hasil akan diprojected ke dtoClazz.
     * Jika selectQuery == null || selectQuery.isBlank() maka query default akan digunakan yaitu
     * <b>FROM Category c</b>.
     *
     * @param dtoClazz class projection
     * @param selectQuery select query. NOTE : Ini sampai join aja tidak boleh ada WHERE
     * @param tenantId id tenant
     * @return List category yang sudah diprojection.
     * @param <T> class projection
     */
    public <T> List<T> findAllByTenantIdAsDto(Class<T> dtoClazz, String selectQuery, long tenantId) {
        var tempQuery = selectQuery;
        if(StringUtils.isBlank(selectQuery)) {
            tempQuery = "FROM Category c";
        }
        return find(tempQuery + " WHERE c.tenantId = ?1", tenantId)
                .project(dtoClazz)
                .list();
    }

    public Category updateInput(Category category, CategoryUpdateBody body){
        var parent = Optional.ofNullable(body.categoryParent())
                .flatMap(id -> findByIdAndTenantId(id, body.tenantId()))
                .orElse(null);
        var coa = Optional.ofNullable(body.coaId())
                .map(id -> journalClient.getDetail(id, body.tenantId()))
                .orElse(null);
        return body.mapToUpdate(category, parent, coa);
    }

    public List<Category> getAll(){
        var panacheQuery = findAll();
        return panacheQuery.list();
    }

    public Optional<Category> findByIdAndTenantId(long id, long tenantId) {
        return find("id = ?1 AND tenantId = ?2", id, tenantId)
                .firstResultOptional();
    }

    public List<CategoryDto> findAllUsingParameter(CategoryParam parameter, boolean activeOnly, long tenantId) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
        queryBuilder.append(CategoryDto.SQL_AND_JOIN);
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getCategoryName())) {
				whereList.add("c.categoryName like :categoryName");
				sqlArgs.put("categoryName", "%" + parameter.getCategoryName() + "%");
			}

            whereList.add("c.tenantId = :tenantId");
            sqlArgs.put("tenantId", tenantId);

            if(activeOnly) {
                whereList.add("c.status = :status");
                sqlArgs.put("status", CommonStatus.ACTIVE);
            }

			var whereQuery = String.join(" and ", whereList);
			queryBuilder.append(" where ").append(whereQuery);
		}
        
		var find = find(queryBuilder.toString(), sqlArgs);

		if(parameter.getPage() != null) {
			find.page(parameter.getPage());
		}

		return find.project(CategoryDto.class).list();
	}
}