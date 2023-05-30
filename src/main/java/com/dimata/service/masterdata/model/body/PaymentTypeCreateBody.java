package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentType;

import jakarta.validation.constraints.NotNull;

public record PaymentTypeCreateBody(
    Long id,
    @NotNull(message = "Name is Required")
    String name,
    Long applicationId,
    CommonStatus status
) {
    public PaymentTypeCreateBody withId(long id){
        return new PaymentTypeCreateBody(
            id,
            name,
            applicationId,
            status
        );
    }

    public PaymentType mapToCreate(){
        var paymentSystem = new PaymentType();
        paymentSystem.setName(name);
        paymentSystem.setApplicationId(applicationId);
        paymentSystem.setStatus(status);
        return paymentSystem;
    }
    
}
