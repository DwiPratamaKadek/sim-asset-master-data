package com.dimata.service.masterdata.dto.request;

import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record CategorySimpleDto(
        @ProjectedFieldName("c.id") Long id,
        @ProjectedFieldName("c.categoryCode") String categoryCode,
        @ProjectedFieldName("c.categoryName") String categoryName
) {
}
