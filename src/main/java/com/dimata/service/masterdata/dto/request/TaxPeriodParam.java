package com.dimata.service.masterdata.dto.request;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TaxPeriodParam extends CommonParam {
    
    @RestQuery
    private String taxPeriodTitle;
    @RestQuery
    private Date startDate;
    @RestQuery
    private Date endDate;
    @RestQuery
    private String categoryCode;
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(taxPeriodTitle)
        || startDate != null
        || endDate != null;
 	}
    
    
}
