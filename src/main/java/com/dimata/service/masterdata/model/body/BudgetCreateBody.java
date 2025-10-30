package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Budget;

public record BudgetCreateBody(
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
    public BudgetCreateBody withId(long id){
        return new BudgetCreateBody(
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

    public Budget mapToCreate(){
        var budget = new Budget();
        budget.setName(name);
        budget.setStatus(status);
        budget.setPrice(price);
        budget.setDivisionId(divisionId);
        budget.setDivisionName(divisionName);
        budget.setItemId(itemId);
        budget.setItemName(itemName);
        budget.setPeriodId(periodId);
        budget.setPeriodName(periodName);
        budget.setAccountNumberId(accountNumberId);
        budget.setAccountNumberName(accountNumberName);
        budget.setUnit(unit);
        budget.setUnitPrice(unitPrice);
        budget.setCountUnit(countUnit);
        return budget;
    }

}
