package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.TaxType;

public record TaxTypeUpdateBody(
    Long id,
    String taxTypeTitle,
    Long taxTypeValue,
    String detail,
    CommonStatus status
) {
    public TaxTypeUpdateBody withId(long id){
        return new TaxTypeUpdateBody(
            id, 
            taxTypeTitle, 
            taxTypeValue, 
            detail,
            status
        );
    }

    public TaxType mapToUpdate(TaxType taxType){
        taxType.taxTypeTitle = Optional.ofNullable(taxTypeTitle).orElse(taxType.taxTypeTitle);
        taxType.taxTypeValue = Optional.ofNullable(taxTypeValue).orElse(taxType.taxTypeValue);
        taxType.detail = Optional.ofNullable(detail).orElse(taxType.detail);
        taxType.setStatus(Optional.ofNullable(status()).orElse(taxType.getStatus()));
        return taxType;
    }
    
}
