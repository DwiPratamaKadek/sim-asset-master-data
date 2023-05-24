package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.enums.NormalSign;
import com.dimata.service.masterdata.model.client.response.CompanyClientRes;
import com.dimata.service.masterdata.model.client.response.DepartmentClientRes;
import com.dimata.service.masterdata.model.entity.ChartOfAccount;

public record ChartOfAccountUpdateBody(
    Long id,
    CompanyClientRes companyClientRes,
    DepartmentClientRes departmentClientRes,
    Integer groupAccount,
    NormalSign normalSign,
    String code,
    String name,
    Double budget,
    Integer level,
    Integer type,
    Long parentId,
    Long applicationId,
    CommonStatus status
) {
    public ChartOfAccountUpdateBody withId(long id){
        return new ChartOfAccountUpdateBody(
            id,
            companyClientRes,
            departmentClientRes,
            groupAccount,
            normalSign,
            code,
            name,
            budget,
            level,
            type,
            parentId,
            applicationId,
            status
        );
    }

    public ChartOfAccount mapToUpdate(ChartOfAccount coa){
        coa.setCompanyId(Optional.ofNullable(companyClientRes.id()).orElse(coa.getCompanyId()));
        coa.setCompanyName(Optional.ofNullable(companyClientRes.name()).orElse(coa.getCompanyName()));
        coa.setDepartmentId((Optional.ofNullable(departmentClientRes.id()).orElse(coa.getDepartmentId())));
        coa.setDepartmentName(Optional.ofNullable(departmentClientRes.name()).orElse(coa.getDepartmentName()));
        coa.setGroupAccount((Optional.ofNullable(groupAccount).orElse(coa.getGroupAccount())));
        coa.setNormalSign((Optional.ofNullable(normalSign).orElse(coa.getNormalSign())));
        coa.setCode((Optional.ofNullable(code).orElse(coa.getCode())));
        coa.setName((Optional.ofNullable(name).orElse(coa.getName())));
        coa.setBudget((Optional.ofNullable(budget).orElse(coa.getBudget())));
        coa.setLevel((Optional.ofNullable(level).orElse(coa.getLevel())));
        coa.setType((Optional.ofNullable(type).orElse(coa.getType())));
        coa.setParentId((Optional.ofNullable(parentId).orElse(coa.getParentId())));
        coa.setApplicationId((Optional.ofNullable(applicationId).orElse(coa.getApplicationId())));
        coa.setStatus((Optional.ofNullable(status).orElse(coa.getStatus())));
        return coa;
    }
}
