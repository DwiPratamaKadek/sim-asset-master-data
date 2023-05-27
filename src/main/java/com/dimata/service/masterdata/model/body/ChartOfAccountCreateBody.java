package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.enums.NormalSign;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;
import com.dimata.service.masterdata.model.entity.ChartOfAccount;

import jakarta.validation.constraints.NotNull;

public record ChartOfAccountCreateBody(
    Long id,
    @NotNull(message = "companyId is required") 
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
    public ChartOfAccountCreateBody withId(long id){
        return new ChartOfAccountCreateBody(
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

    public ChartOfAccount mapToCreate(OrganizationClientRes res){
        var coa = new ChartOfAccount();
        coa.setCompanyId(res.companyClientRes().id());
        coa.setCompanyName(res.companyClientRes().name());
        coa.setDivisionId(res.divisionClientRes().id());
        coa.setDivisionName(res.divisionClientRes().name());
        coa.setDepartmentId(res.departmentClientRes().id());
        coa.setDepartmentName(res.departmentClientRes().name());
        coa.setLocationId(res.locationClientRes().id());
        coa.setLocationName(res.locationClientRes().locationName());
        coa.setGroupAccount(groupAccount);
        coa.setNormalSign(normalSign);
        coa.setCode(code);
        coa.setName(name);
        coa.setBudget(budget);
        coa.setLevel(level);
        coa.setType(type);
        coa.setParentId(parentId);
        coa.setApplicationId(applicationId);
        coa.setStatus(status);
        return coa;
    }
}
