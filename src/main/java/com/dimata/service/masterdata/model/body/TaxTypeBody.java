package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.TaxType;

public record TaxTypeBody(
    Long id,
    String taxTypeTitle,
    Long taxTypeValue,
    String detail,
    CommonStatus status
) {
    public TaxTypeBody withId(long id){
        return new TaxTypeBody(
            id, 
            taxTypeTitle, 
            taxTypeValue, 
            detail,
            status
        );
    }

    public TaxType mapToCreate(){
        var taxType = new TaxType();
        taxType.taxTypeTitle = taxTypeTitle;
        taxType.taxTypeValue = taxTypeValue;
        taxType.detail = detail;
        taxType.setStatus(status);
        return taxType;
    }

    public TaxType mapToUpdate(TaxType taxType){
        taxType.taxTypeTitle = Optional.ofNullable(taxTypeTitle).orElse(taxType.taxTypeTitle);
        taxType.taxTypeValue = Optional.ofNullable(taxTypeValue).orElse(taxType.taxTypeValue);
        taxType.detail = Optional.ofNullable(detail).orElse(taxType.detail);
        taxType.setStatus(Optional.ofNullable(status()).orElse(taxType.getStatus()));
        return taxType;
    }
    
}
