package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Category;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;
import java.util.Optional;

@RegisterForReflection
public record CategoryDto(
    @ProjectedFieldName("c.id") Long id,
    @ProjectedFieldName("c.categoryCode") String categoryCode,
    @ProjectedFieldName("c.categoryName") String categoryName,
    @ProjectedFieldName("c.categoryPoint") Integer categoryPoint,
    @ProjectedFieldName("c.categoryDesc") String categoryDesc,
    @ProjectedFieldName("c.categoryParent.id") Long parentId,
    @JsonIgnore @ProjectedFieldName("cc") Category parent,
    @ProjectedFieldName("c.categoryType") String categoryType,
    @ProjectedFieldName("c.status") CommonStatus status,
    @ProjectedFieldName("c.coaId") Long coaId,
    @ProjectedFieldName("c.coaName") String coaName,
    @ProjectedFieldName("c.coaCode") String code,
    @ProjectedFieldName("c.coaBudget") BigDecimal budget
) {

    public static final String SQL_AND_JOIN = "FROM Category c LEFT JOIN c.categoryParent cc ";

    public String getParentName() {
        return Optional.ofNullable(parent).map(Category::getCategoryName).orElse(null);
    }

    public Long getParentId() {
        return Optional.ofNullable(parent).map(Category::getId).orElse(null);
    }
}
