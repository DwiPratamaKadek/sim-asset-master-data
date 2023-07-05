package com.dimata.service.masterdata.client.headers;

import com.dimata.service.masterdata.core.security.jwt.handler.ServiceCommJwtHandler;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.eclipse.microprofile.rest.client.ext.ClientHeadersFactory;

@ApplicationScoped
public class JournalClientHeaders implements ClientHeadersFactory {

    @Inject
    ServiceCommJwtHandler serviceCommJwtHandler;

    @Override
    public MultivaluedMap<String, String> update(MultivaluedMap<String, String> incomingHeaders,
            MultivaluedMap<String, String> clientOutgoingHeaders
    ) {
        var headers = new MultivaluedHashMap<String, String>();
        var jwt = serviceCommJwtHandler.builderAccessToken("SJURNAL", null);
        headers.add("dsj-service-auth", "Bearer " + jwt.getToken());
        return headers;
    }
    
}
