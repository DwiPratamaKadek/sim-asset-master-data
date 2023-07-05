package com.dimata.service.masterdata.client;

import com.dimata.service.masterdata.client.headers.JournalClientHeaders;
import com.dimata.service.masterdata.client.headers.OrganizationClientHeaders;
import com.dimata.service.masterdata.model.client.response.*;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

@RegisterRestClient(configKey = "journal")
@RegisterClientHeaders(JournalClientHeaders.class)
public interface JournalClient {

    @GET
    @Path("/api/v1/maintainer/coa/{id}/detail")
    CoaClientRes getDetail(@RestPath long id, @RestQuery long tenantId);
}
