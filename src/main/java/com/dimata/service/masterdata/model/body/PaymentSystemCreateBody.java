package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentSystem;

import jakarta.validation.constraints.NotNull;

public record PaymentSystemCreateBody(
    Long id,
    @NotNull(message = "Account Number is Required")
    String accountNumber,
    String name,
    String bankName,
    String bankLocation,
    String swiftCode,
    Long applicationId,
    CommonStatus status
) {
    public PaymentSystemCreateBody withId(long id){
        return new PaymentSystemCreateBody(
            id,
            accountNumber,
            name,
            bankName,
            bankLocation,
            swiftCode,
            applicationId,
            status
        );
    }

    public PaymentSystem mapToCreate(){
        var paymentSystem = new PaymentSystem();
        paymentSystem.setAccountNumber(accountNumber);
        paymentSystem.setName(name);
        paymentSystem.setBankName(bankName);
        paymentSystem.setBankLocation(bankLocation);
        paymentSystem.setSwiftCode(swiftCode);
        paymentSystem.setApplicationId(applicationId);
        paymentSystem.setStatus(status);
        return paymentSystem;
    }
}