package com.dimata.service.masterdata.client;

import com.dimata.service.masterdata.client.exception.ProductClientException;
import com.dimata.service.masterdata.client.headers.OrganizationClientHeaders;
import com.dimata.service.masterdata.client.headers.ProductClientHeaders;
import com.dimata.service.masterdata.model.client.response.*;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jboss.resteasy.reactive.RestQuery;

@RegisterRestClient(configKey = "product")
@RegisterClientHeaders(ProductClientHeaders.class)
@RegisterProvider(ProductClientException.class)
public interface ProductClient {

    @GET
    @Path("/api/v1/maintainer/product/detail")
    ProductClientRes getDetailProduct(@RestQuery Long productId, @RestQuery Long tenantId);

}
