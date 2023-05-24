package com.dimata.service.masterdata.model.client.response;

public record DivisionClientRes(
    Long id,
    Long companyId,
    String companyName,
    String name,
    String description,
    Boolean isValid
) {
    
}
