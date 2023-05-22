package com.dimata.service.masterdata.model.body;

import java.time.LocalDate;
import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.TaxPeriod;

public record TaxPeriodBody(
    Long id,
    String taxPeriodTitle,
    LocalDate startDate,
    LocalDate endDate,
    String categoryCode,
    CommonStatus status
) {
    public TaxPeriodBody withId(long id){
        return new TaxPeriodBody(
            id,
            taxPeriodTitle,
            startDate,
            endDate,
            categoryCode,
            status
        );
    }

    public TaxPeriod mapToCreate(){
        var taxPeriod = new TaxPeriod();
        taxPeriod.taxPeriodTitle = taxPeriodTitle;
        taxPeriod.startDate = startDate;
        taxPeriod.endDate = endDate;
        taxPeriod.categoryCode = categoryCode;
        taxPeriod.setStatus(status);
        return taxPeriod;
    }

    public TaxPeriod mapToUpdate(TaxPeriod taxPeriod){
        taxPeriod.taxPeriodTitle = Optional.ofNullable(taxPeriodTitle).orElse(taxPeriod.taxPeriodTitle);
        taxPeriod.startDate = Optional.ofNullable(startDate).orElse(taxPeriod.startDate);
        taxPeriod.endDate = Optional.ofNullable(endDate).orElse(taxPeriod.endDate);
        taxPeriod.categoryCode = Optional.ofNullable(categoryCode).orElse(taxPeriod.categoryCode);
        taxPeriod.setStatus(Optional.ofNullable(status()).orElse(taxPeriod.getStatus()));
        return taxPeriod;
    }
}
