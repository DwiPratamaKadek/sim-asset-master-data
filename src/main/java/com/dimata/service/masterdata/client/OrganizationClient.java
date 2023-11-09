package com.dimata.service.masterdata.client;

import com.dimata.service.masterdata.exception.FormatException;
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
    @Retry()
    CompanyClientRes getCompanyById(@RestQuery long id, @RestQuery long applicationId);

    @GET
    @Path("/api/v1/maintainer/divisions/id")
    @Retry()
    DivisionClientRes getDivisionById(@RestQuery long id, @RestQuery long applicationId);

    @GET
    @Path("/api/v1/maintainer/departments/id")
    @Retry()
    DepartmentClientRes getDepartmentById(@RestQuery long id, @RestQuery long applicationId);

    @GET
    @Path("/api/v1/maintainer/location/id")
    @Retry()
    LocationClientRes getLocationById(@RestQuery long id, @RestQuery long applicationId);

    default OrganizationClientRes getOrganization(
    		Long companyId,
            Long divisionId,
            Long departmentId,
            Long locationId,
            Long applicationId
	) {
        var company = getCompanyById(companyId, applicationId);
        var divisions = getDivisionById(divisionId, applicationId);

        // Departement dan location optional
        DepartmentClientRes department = null;
        if(departmentId != null) {
            department = getDepartmentById(departmentId, applicationId);
        }

        LocationClientRes location = null;
        if(locationId != null) {
            location = getLocationById(locationId, applicationId);
        }

        // Check apakah data valid
        if(!company.id().equals(divisions.companyId())) {
            throw new FormatException("company in division invalid."
                    + " expeted " + company.name()
                    + " found " + divisions.name()
            );
        }


        if(department != null && !divisions.id().equals(department.divisionId())) {
            throw new FormatException("division in department invalid"
                    + " expeted " + divisions.name()
                    + " found " + department.divisionName()
            );
        }

        if(location != null && !company.id().equals(location.companyId())) {
            throw new FormatException("company in location invalid"
                    + " expeted " + company.name()
                    + " found " + location.companyName()
            );
        }

        return new OrganizationClientRes(company, department, divisions, location);
    }
}
