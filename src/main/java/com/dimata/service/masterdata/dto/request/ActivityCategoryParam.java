package com.dimata.service.masterdata.dto.request;

import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ActivityCategoryParam extends CommonParam{
    
    @RestQuery
    private String activityCategoryName;
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(activityCategoryName);
 	}
}