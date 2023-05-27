package com.dimata.service.masterdata.model.client.response;

/**
 * Kumpulan dari company, division, department, dan location
 * 
 * @author Ade
 *
 */
public record OrganizationClientRes(
		CompanyClientRes companyClientRes,
        DepartmentClientRes departmentClientRes,
        DivisionClientRes divisionClientRes,
        LocationClientRes locationClientRes
) {

}
