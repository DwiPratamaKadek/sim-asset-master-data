package com.dimata.service.masterdata.dto.request;

import com.dimata.service.masterdata.model.enums.ExpType;
import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class RealizationParam extends CommonParam {
    @RestQuery
    private String name;

	@RestQuery
	private ExpType type;

	@RestQuery
	private Boolean isActive;
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(name) || type != null;
 	}
}
