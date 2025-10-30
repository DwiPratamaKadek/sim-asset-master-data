package com.dimata.service.masterdata.dto.request;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.core.rest.CommonParam;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BudgetParam extends CommonParam {

    @RestQuery
    private String name;

    @RestQuery
    private CommonStatus status;

    @RestQuery
    private Long itemId;

    @RestQuery
    private Long accountNumberId;

    @RestQuery
    private Long divisionId;

    @RestQuery
    private Double price;

    @RestQuery
    private String periodName;

    public boolean isOneFilled() {
        return StringUtils.isNotBlank(name) ||
                status != null ||
                itemId != null ||
                accountNumberId != null || // Tambahkan pemeriksaan untuk accountNumberId
                divisionId != null ||
                price != null;
    }
}
