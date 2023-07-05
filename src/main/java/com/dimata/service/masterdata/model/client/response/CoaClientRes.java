package com.dimata.service.masterdata.model.client.response;

import com.dimata.service.masterdata.core.util.TableStatus;
import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;

import java.math.BigDecimal;

public record CoaClientRes(
        Long id,
        String code,
        String name,
        Long companyId,
        String companyName,
        Long divisionId,
        String divisionName,
        Long departmentId,
        String departmentName,
        Long locationId,
        String locationName,
        Integer groupAccount,
        String normalSign,
        BigDecimal budget,
        Integer level,
        Integer type,
        Long parentId,
        String parentName,
        TableStatus status
) {
}
