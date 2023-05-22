package com.dimata.service.masterdata.dto;

public record TaxTypeDto(
    Long id,
    String taxTypeTitle,
    Long taxTypeValue,
    String detail
) {
}
