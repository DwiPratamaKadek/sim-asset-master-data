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
        String itemName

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
                itemName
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
        return budget;
    }

}
