package com.dimata.service.masterdata.exception;

public class ServiceCommException extends ServiceBaseException {

    public ServiceCommException(ExceptionCode code) {
        super(code);
    }

    public ServiceCommException(ExceptionCode code, String message) {
        super(code, message);
    }
    
}
