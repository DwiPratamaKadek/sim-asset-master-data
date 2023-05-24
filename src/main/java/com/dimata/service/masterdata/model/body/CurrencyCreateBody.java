package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Currency;

public record CurrencyCreateBody(
    Long id,
    String name,
    String code,
    String symbol,
    Long applicationId,
    CommonStatus status
) {
    public CurrencyCreateBody withId(long id){
        return new CurrencyCreateBody(
            id,
            name,
            code,
            symbol,
            applicationId,
            status
        );
    }

    public Currency mapToCreate(){
        var currency = new Currency();
        currency.setName(name);
        currency.setCode(code);
        currency.setSymbol(symbol);
        currency.setApplicationId(applicationId);
        currency.setStatus(status);
        return currency;
    }
    
}
