package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Budget;

import java.util.Optional;

public record BudgetUpdateBody(
        Long id,
        String name,
        CommonStatus status,
        Double price,
        Long divisionId,
        String divisionName,
        Long itemId,
        String itemName,
        Long periodId,
        String periodName,
        Long accountNumberId,
        String accountNumberName,
        String unit,
        Double unitPrice,
        Long countUnit
) {
    public BudgetUpdateBody withId(long id){
        return new BudgetUpdateBody(
                id,
                name,
                status,
                price,
                divisionId,
                divisionName,
                itemId,
                itemName,
                periodId,
                periodName,
                accountNumberId,
                accountNumberName,
                unit,
                unitPrice,
                countUnit
        );
    }

    public Budget mapToUpdate(Budget budget){
       budget.setName(Optional.ofNullable(name).orElse(budget.getName()));
       budget.setStatus(Optional.ofNullable(status).orElse(budget.getStatus()));
       budget.setPrice(Optional.ofNullable(price).orElse(budget.getPrice()));
       budget.setDivisionId(Optional.ofNullable(divisionId).orElse(budget.getDivisionId()));
       budget.setDivisionName(Optional.ofNullable(divisionName).orElse(budget.getDivisionName()));
       budget.setItemId(Optional.ofNullable(itemId).orElse(budget.getItemId()));
       budget.setItemName(Optional.ofNullable(itemName).orElse(budget.getItemName()));
       budget.setPeriodId(Optional.ofNullable(periodId).orElse(budget.getPeriodId()));
       budget.setPeriodName(Optional.ofNullable(periodName).orElse(budget.getPeriodName()));
       budget.setAccountNumberName(Optional.ofNullable(accountNumberName).orElse(budget.getAccountNumberName()));
       budget.setAccountNumberId(Optional.ofNullable(accountNumberId).orElse(budget.getAccountNumberId()));
       budget.setUnit(Optional.ofNullable(unit).orElse(budget.getUnit()));
       budget.setCountUnit(Optional.ofNullable(countUnit).orElse(budget.getCountUnit()));
       budget.setUnitPrice(Optional.ofNullable(unitPrice).orElse(budget.getUnitPrice()));
        return budget;
    }

}
