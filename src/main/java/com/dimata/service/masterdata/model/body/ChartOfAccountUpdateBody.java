package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.enums.NormalSign;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;
import com.dimata.service.masterdata.model.entity.ChartOfAccount;

public record ChartOfAccountUpdateBody(
    Long id,
    Long companyId,
    Long divisionId,
    Long departmentId,
    Long locationId,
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
            companyId,
            divisionId,
            departmentId,
            locationId,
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

    public ChartOfAccount mapToUpdate(ChartOfAccount coa, OrganizationClientRes res){
        coa.setCompanyId(Optional.ofNullable(res.companyClientRes().id()).orElse(coa.getCompanyId()));
        coa.setCompanyName(Optional.ofNullable(res.companyClientRes().name()).orElse(coa.getCompanyName()));
        coa.setDivisionId((Optional.ofNullable(res.divisionClientRes().id()).orElse(coa.getDivisionId())));
        coa.setDivisionName(Optional.ofNullable(res.divisionClientRes().name()).orElse(coa.getDivisionName()));
        coa.setDepartmentId((Optional.ofNullable(res.departmentClientRes().id()).orElse(coa.getDepartmentId())));
        coa.setDepartmentName(Optional.ofNullable(res.departmentClientRes().name()).orElse(coa.getDepartmentName()));
        coa.setLocationId((Optional.ofNullable(res.locationClientRes().id()).orElse(coa.getLocationId())));
        coa.setLocationName(Optional.ofNullable(res.locationClientRes().locationName()).orElse(coa.getLocationName()));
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
