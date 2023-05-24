package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.ActivityDto;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.request.ActivityParam;
import com.dimata.service.masterdata.model.body.ActivityCreateBody;
import com.dimata.service.masterdata.model.body.ActivityUpdateBody;
import com.dimata.service.masterdata.model.entity.Activity;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class ActivityRepository implements PanacheRepository<Activity>{

	@Inject
	ActivityRepository activityCrud;

    private static final String ACTIVITY_DTO_SELECT_QUERY = 
			"select *"
			+ " from Activity";

    public Activity create(@Valid ActivityCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private Activity createInput(ActivityCreateBody body){
        var activity = body.mapToCreate();
        activityCrud.persist(activity);
        return activity;
    }

    public Activity update(@Valid ActivityUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var activity = getById(body.id());
        return updateInput(activity, body);
    }

    public Activity getById(long id){
        return activityCrud.findById(id);
    }

    private Activity updateInput(Activity activity, ActivityUpdateBody body){
        return body.mapToUpdate(activity);
    }

    public List<Activity> getAll(){
        var panacheQuery = activityCrud.findAll();
        return panacheQuery.list();
    }

    public List<ActivityDto> findInByIdAsDto(List<Long> ids) {
        return find("id in (?1)", ids).project(ActivityDto.class).list();
    }

    public Optional<ActivityDto> findByIdAsDto(Long id) {
        return find("id = ?1", id)
            .project(ActivityDto.class)
            .firstResultOptional();
    }

    public List<ActivityDto> findAllUsingParameter(ActivityParam parameter, boolean activeOnly) {
		Objects.requireNonNull(parameter);

		var queryBuilder = new StringBuilder();
		var sqlArgs = new HashMap<String, Object>();
		
		queryBuilder.append(ACTIVITY_DTO_SELECT_QUERY);

		if (parameter.isOneFilled()) {

			var whereList = new ArrayList<String>();

			if (StringUtils.isNotBlank(parameter.getActivityName())) {
				whereList.add("activityName like :activityName");
				sqlArgs.put("activityName", parameter.getActivityName());
			}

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

		if(parameter.getPage() != null) {
			find.page(parameter.getPage());
		}

		return find.project(ActivityDto.class).list();
	}
    
}
