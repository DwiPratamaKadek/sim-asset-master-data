package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Currency;

public record CurrencyUpdateBody(
    Long id,
    String name,
    String code,
    String symbol,
    Long applicationId,
    CommonStatus status
) {
    public CurrencyUpdateBody withId(long id){
        return new CurrencyUpdateBody(
            id,
            name,
            code,
            symbol,
            applicationId,
            status
        );
    }

    public Currency mapToUpdate(Currency currency){
        currency.setName(Optional.ofNullable(name).orElse(currency.getName()));
        currency.setCode(Optional.ofNullable(code).orElse(currency.getCode()));
        currency.setSymbol(Optional.ofNullable(symbol).orElse(currency.getSymbol()));
        currency.setApplicationId(Optional.ofNullable(applicationId).orElse(currency.getApplicationId()));
        currency.setStatus(Optional.ofNullable(status).orElse(currency.getStatus()));
        return currency;
    }
}