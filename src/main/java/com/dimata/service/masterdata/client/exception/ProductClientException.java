package com.dimata.service.masterdata.client.exception;

import com.dimata.service.masterdata.core.util.ClientExceptionMapper;
import com.dimata.service.masterdata.exception.DataNotFoundException;
import com.dimata.service.masterdata.exception.ExceptionCode;
import com.dimata.service.masterdata.exception.ServiceCommException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductClientException extends ClientExceptionMapper {

    @Inject
    ObjectMapper objectMapper;

    @Override
    protected ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    @Override
    protected RuntimeException throwError(String message, String fullMessage) {
        return switch (message) {
            case "PRODUCT_NOT_FOUND" -> new DataNotFoundException(ExceptionCode.PRODUCT_NOT_FOUND);
            default -> new ServiceCommException(ExceptionCode.SERVICE_COMM_PROBLEM);
        };
    }
}
