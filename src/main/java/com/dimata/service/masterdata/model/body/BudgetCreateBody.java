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
        String itemName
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
                itemName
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

        return budget;
    }

}
