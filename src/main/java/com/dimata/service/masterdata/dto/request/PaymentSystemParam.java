package com.dimata.service.masterdata.dto.request;

import com.dimata.service.masterdata.core.rest.CommonParam;
import com.dimata.service.masterdata.dto.enums.CoaType;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import jakarta.ws.rs.DefaultValue;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentSystemParam extends CommonParam {

    @RestQuery
    private String name;

	@RestQuery
	private Boolean isDownPayment;

	@RestQuery
	private List<CoaType> coaTypes;


	public String buildQuery() {
		StringBuilder query = new StringBuilder();
		Boolean firstQuery = true; // jank ass solution but whatever lol //

		if (getIsActive()) {
			query.append("status = ").append(CommonStatus.ACTIVE.toString());
			firstQuery = false;
		}

		if (coaTypes != null && !coaTypes.isEmpty()) {
			Boolean isFirst = true;
			for (CoaType nahidaSyg : coaTypes) {
				if (isFirst) {
					isFirst = false;
					if (firstQuery) {
						query.append("coaType = ").append(nahidaSyg.toString());
						firstQuery = false;
					}
					else query.append(" AND coaType = ").append(nahidaSyg.toString());
				} else {
					query.append(" OR coaType = ").append(nahidaSyg.toString());
				}
			}
		}

		if (isDownPayment != null && isDownPayment) {
			if (firstQuery) {
				query.append("isDownPayment = ").append(true);
				firstQuery = false;
			} else {
				query.append(" AND isDownPayment = ").append(true);
			}

		}

		return query.toString();
	}
	
	public boolean isOneFilled() {
		return StringUtils.isNotBlank(name) || isDownPayment != null || coaTypes != null;
 	}
}
