package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.TaxType;

public record TaxTypeCreateBody(
    Long id,
    String taxTypeTitle,
    Long taxTypeValue,
    String detail,
    CommonStatus status
) {
    public TaxTypeCreateBody withId(long id){
        return new TaxTypeCreateBody(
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
    
}
