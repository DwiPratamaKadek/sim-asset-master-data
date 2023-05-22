package com.dimata.service.masterdata.model.body;

import java.time.LocalDate;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.TaxPeriod;

import jakarta.validation.constraints.NotNull;

public record TaxPeriodCreateBody(
    Long id,
    @NotNull(message = "Tax Period Title Is Required")
    String taxPeriodTitle,
    @NotNull(message = "Start Date Is Required")
    LocalDate startDate,
    @NotNull(message = "End Date Is Required")
    LocalDate endDate,
    String categoryCode,
    CommonStatus status
) {
    public TaxPeriodCreateBody withId(long id){
        return new TaxPeriodCreateBody(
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
}
