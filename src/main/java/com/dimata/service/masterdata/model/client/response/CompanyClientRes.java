package com.dimata.service.masterdata.model.client.response;

public record CompanyClientRes(
    Long id,
    String name,
    String address,
    String city,
    String businessType,
    String zipCode,
    String telephone,
    String fax,
    String leaderName,
    String leaderPosition,
    String npwp
) {
    
}
