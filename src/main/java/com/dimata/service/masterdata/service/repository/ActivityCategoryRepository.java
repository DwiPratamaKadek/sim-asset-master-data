package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.ActivityCategoryDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.ActivityCategoryParam;
import com.dimata.service.masterdata.model.body.ActivityCategoryCreateBody;
import com.dimata.service.masterdata.model.body.ActivityCategoryUpdateBody;
import com.dimata.service.masterdata.model.entity.ActivityCategory;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class ActivityCategoryRepository implements PanacheRepository<ActivityCategory>{

	@Inject
	ActivityCategoryRepository activityCategoryCrud;

    public ActivityCategory create(@Valid ActivityCategoryCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private ActivityCategory createInput(ActivityCategoryCreateBody input){
        var activityCategory = input.mapToCreate();
        activityCategoryCrud.persist(activityCategory);
        return activityCategory;
    }

    public ActivityCategory update(@Valid ActivityCategoryUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var activityCategory = getById(body.id());
        return updateInput(activityCategory, body);
    }

    public ActivityCategory getById(long id){
        return activityCategoryCrud.findById(id);
    }

    private ActivityCategory updateInput(ActivityCategory activityCategory, ActivityCategoryUpdateBody body){
        return body.mapToUpdate(activityCategory);
    }

    public List<ActivityCategory> getAll(){
        var panacheQuery = activityCategoryCrud.findAll();
        return panacheQuery.list();
    }

    public List<ActivityCategoryDto> findAllUsingParameter(ActivityCategoryParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getActivityCategoryName())) {
				whereList.add("activityCategoryName like :activityCategoryName");
				sqlArgs.put("activityCategoryName", "%" + parameter.getActivityCategoryName() + "%");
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

		return find.project(ActivityCategoryDto.class).list();
	}
}
