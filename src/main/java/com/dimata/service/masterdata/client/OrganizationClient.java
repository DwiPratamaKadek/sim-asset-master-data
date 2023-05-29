package com.dimata.service.masterdata.client;

import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jboss.resteasy.reactive.RestQuery;

import com.dimata.service.masterdata.client.headers.OrganizationClientHeaders;
import com.dimata.service.masterdata.model.client.response.CompanyClientRes;
import com.dimata.service.masterdata.model.client.response.DepartmentClientRes;
import com.dimata.service.masterdata.model.client.response.DivisionClientRes;
import com.dimata.service.masterdata.model.client.response.LocationClientRes;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@RegisterRestClient(configKey = "organization")
@RegisterClientHeaders(OrganizationClientHeaders.class)
public interface OrganizationClient {

    @GET
    @Path("/api/v1/maintainer/companies/id")
    @Retry(maxRetries = 3)
    CompanyClientRes getCompanyById(@RestQuery long id, @RestQuery long applicationId);

    @GET
    @Path("/api/v1/maintainer/divisions/id")
    @Retry(maxRetries = 3)
    DivisionClientRes getDivisionById(@RestQuery long id, @RestQuery long applicationId);

    @GET
    @Path("/api/v1/maintainer/departments/id")
    @Retry(maxRetries = 3)
    DepartmentClientRes getDepartmentById(@RestQuery long id, @RestQuery long applicationId);

    @GET
    @Path("/api/v1/maintainer/location/id")
    @Retry(maxRetries = 3)
    LocationClientRes getLocationById(@RestQuery long id, @RestQuery long applicationId);
    

    default OrganizationClientRes getOrganization(
    		long companyId,
            long divisionId,
            long departmentId,
            long locationId,
            long applicationId
	) {
    	var company = getCompanyById(companyId, applicationId);
        var division = getDivisionById(divisionId, applicationId);
        var department = getDepartmentById(departmentId, applicationId);
        var location = getLocationById(locationId, applicationId);
        return new OrganizationClientRes(company, department, division, location);
    }
}
