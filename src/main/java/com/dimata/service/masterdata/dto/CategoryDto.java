package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record CategoryDto(
    @ProjectedFieldName("c.id") Long id,
    @ProjectedFieldName("c.categoryCode") String categoryCode,
    @ProjectedFieldName("c.categoryName") String categoryName,
    @ProjectedFieldName("c.categoryPoint") Integer categoryPoint,
    @ProjectedFieldName("c.categoryDesc") String categoryDesc,
    @ProjectedFieldName("cc.id") Long parentId,
    @ProjectedFieldName("cc.categoryName") String parentName,
    @ProjectedFieldName("c.categoryType") String categoryType,
    @ProjectedFieldName("c.status") CommonStatus status,
    @ProjectedFieldName("c.coaId") Long coaId,
    @ProjectedFieldName("c.coaName") String coaName
) {

    public static final String SQL_AND_JOIN = "FROM Category c LEFT JOIN c.categoryParent cc ";
}
