package com.dimata.service.masterdata.core.rest.client;

import com.dimata.service.masterdata.core.security.jwt.tool.PublicKeyWrap;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jboss.resteasy.reactive.RestPath;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.util.List;

@Path("api/public/public-key")
@RegisterRestClient(configKey = "public-key-client")
public interface PublicKeyClient {
    
    @GET
    @Path("/latest")
    public List<PublicKeyWrap> getLatestPublicKey();

    @GET
    @Path("/{pkId}")
    public PublicKeyWrap getPublicKey(@RestPath String pkId);
}
