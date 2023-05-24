package com.dimata.service.masterdata.dto.request;

import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ChartOfAccountParam extends CommonParam {
    
    @RestQuery
    private String name;
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(name);
 	}
}
