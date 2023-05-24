package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.enums.NormalSign;
import com.dimata.service.masterdata.model.client.response.CompanyClientRes;
import com.dimata.service.masterdata.model.client.response.DepartmentClientRes;
import com.dimata.service.masterdata.model.entity.ChartOfAccount;

public record ChartOfAccountCreateBody(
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
    public ChartOfAccountCreateBody withId(long id){
        return new ChartOfAccountCreateBody(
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

    public ChartOfAccount mapToCreate(){
        var coa = new ChartOfAccount();
        coa.setCompanyId(companyClientRes.id());
        coa.setCompanyName(companyClientRes.name());
        coa.setDepartmentId(departmentClientRes.id());
        coa.setDepartmentName(departmentClientRes.name());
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
