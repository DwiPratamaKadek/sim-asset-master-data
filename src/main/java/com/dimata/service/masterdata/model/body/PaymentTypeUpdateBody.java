package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentType;

public record PaymentTypeUpdateBody(
    Long id,
    String name,
    Long applicationId,
    CommonStatus status
) {
    public PaymentTypeUpdateBody withId(long id){
        return new PaymentTypeUpdateBody(
            id,
            name,
            applicationId,
            status
        );
    }

    public PaymentType mapToUpdate(PaymentType paymentType){
        paymentType.setName(Optional.ofNullable(name).orElse(paymentType.getName()));
        paymentType.setApplicationId(Optional.ofNullable(applicationId).orElse(paymentType.getApplicationId()));
        paymentType.setStatus(Optional.ofNullable(status).orElse(paymentType.getStatus()));
        return paymentType;
    }
    
}
