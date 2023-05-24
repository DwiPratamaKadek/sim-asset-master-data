package com.dimata.service.masterdata.model.client.response;

public record DepartmentClientRes(
    Long id,
    String name,
    String description,
    Boolean isValid,
    Long divisionId,
    String divisionName,
    String companyId,
    String companyName
) {
    
}
