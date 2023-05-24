package com.dimata.service.masterdata.model.client.response;

public record LocationClientRes(
    Long id,
    String locationName,
    String locationCode,
    String locationAddress,
    Long companyId,
    String companyName,
    Long divisionId,
    String divisionName,
    Long departmentId,
    String departmentName,
    String status
) {
    
}
