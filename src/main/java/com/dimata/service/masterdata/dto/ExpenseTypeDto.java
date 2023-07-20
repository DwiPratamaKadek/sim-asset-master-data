package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.core.db.QueryWrapper;
import com.dimata.service.masterdata.model.param.ExpenseTypeParam;
import io.quarkus.hibernate.orm.panache.common.ProjectedFieldName;
import io.quarkus.panache.common.Sort;
import io.quarkus.runtime.annotations.RegisterForReflection;
import org.apache.commons.lang3.StringUtils;

@RegisterForReflection
public record ExpenseTypeDto(
        @ProjectedFieldName("et.id") Long id,
        @ProjectedFieldName("et.name") String name
) {

    public static QueryWrapper getWrapper(ExpenseTypeParam param) {
        var wrapper = new QueryWrapper("FROM ExpenseType et", param);
        wrapper.setSort(Sort.descending("et.createdAt"));
        if(StringUtils.isNotBlank(param.getName())) {
            wrapper.addWhere(
                    "et.name like :name", "name", "%" + param.getName() + "%");
        }
        return wrapper;
    }
}
