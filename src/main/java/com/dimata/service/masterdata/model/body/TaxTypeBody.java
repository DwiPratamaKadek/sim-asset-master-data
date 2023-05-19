package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.TaxType;

public record TaxTypeBody(
    Long id,
    String taxTypeTittle,
    Long taxTypeValue,
    String detail,
    CommonStatus status
) {
    public TaxTypeBody withId(long id){
        return new TaxTypeBody(
            id, 
            taxTypeTittle, 
            taxTypeValue, 
            detail,
            status
        );
    }

    public TaxType mapToCreate(){
        var taxType = new TaxType();
        taxType.taxTypeTittle = taxTypeTittle;
        taxType.taxTypeValue = taxTypeValue;
        taxType.detail = detail;
        taxType.setStatus(status);
        return taxType;
    }

    public TaxType mapToUpdate(TaxType taxType){
        taxType.taxTypeTittle = Optional.ofNullable(taxTypeTittle).orElse(taxType.taxTypeTittle);
        taxType.taxTypeValue = Optional.ofNullable(taxTypeValue).orElse(taxType.taxTypeValue);
        taxType.detail = Optional.ofNullable(detail).orElse(taxType.detail);
        taxType.setStatus(Optional.ofNullable(status()).orElse(taxType.getStatus()));
        return taxType;
    }
    
}
