package com.dimata.service.masterdata.client.headers;

import org.eclipse.microprofile.rest.client.ext.ClientHeadersFactory;

import com.dimata.service.masterdata.core.security.jwt.handler.ServiceCommJwtHandler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;

@ApplicationScoped
public class OrganizationClientHeaders implements ClientHeadersFactory {

    @Inject
    ServiceCommJwtHandler serviceCommJwtHandler;

    @Override
    public MultivaluedMap<String, String> update(MultivaluedMap<String, String> incomingHeaders,
            MultivaluedMap<String, String> clientOutgoingHeaders
    ) {
        var headers = new MultivaluedHashMap<String, String>();
        var jwt = serviceCommJwtHandler.builderAccessToken("ORG2", null);
        headers.add("dsj-service-auth", "Bearer " + jwt.getToken());
        return headers;
    }
    
}
