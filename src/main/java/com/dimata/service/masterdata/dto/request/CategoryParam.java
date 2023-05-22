package com.dimata.service.masterdata.dto.request;

import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CategoryParam extends CommonParam {
    
    @RestQuery
    private String categoryCode;
    @RestQuery
    private String categoryName;
    @RestQuery
    private Integer categoryPoint;
    @RestQuery
    private String categoryDesc;
    @RestQuery
    private String categoryParent;
    @RestQuery
    private String categoryType;
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(categoryCode)
                || StringUtils.isNotBlank(categoryName)
                || StringUtils.isNotBlank(categoryParent)
                || StringUtils.isNotBlank(categoryType);
 	}
    
}
