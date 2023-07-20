package com.dimata.service.masterdata.core.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

public abstract class ClientExceptionMapper implements ResponseExceptionMapper<RuntimeException> {

    @Override
    public RuntimeException toThrowable(Response response) {
        if(response.getStatus() != 200) {
            var body = response.getEntity();
            try {
                if(body != null) {
                    var messageNode = getObjectMapper().valueToTree(body);
                    var exceptionMessage = messageNode.path("message").asText();
                    var exceptionCode = exceptionMessage.split(" ")[0];
                    return throwError(exceptionCode, exceptionMessage);
                }
            }catch (Exception e) {
                return throwError("Service Error", "Problem with organization Service Comunication");
            }
        }
        return null;
    }

    protected abstract ObjectMapper getObjectMapper();
    protected abstract RuntimeException throwError(String message, String fullMessage);
    
}
