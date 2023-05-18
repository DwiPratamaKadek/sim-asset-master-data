package com.dimata.service.masterdata.dto.request;

import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ActivityParam extends CommonParam{
    
    @RestQuery
    private String activityName;
    @RestQuery
    private String activityDesc;
    @RestQuery
    private String activityCategoryName;
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(activityName)
				|| StringUtils.isNotBlank(activityDesc)
				|| StringUtils.isNotBlank(activityCategoryName);
 	}
}
