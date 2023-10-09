package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentSystem;

public record PaymentSystemUpdateBody(
    Long id,
    String accountNumber,
    String name,
    String bankName,
    String bankLocation,
    String swiftCode,
    Boolean isDownPayment,
    String rakAccountNumber,
    Long applicationId,
    CommonStatus status
) {
    public PaymentSystemUpdateBody withId(long id){
        return new PaymentSystemUpdateBody(
            id,
            accountNumber,
            name,
            bankName,
            bankLocation,
            swiftCode,
            isDownPayment,
            rakAccountNumber,
            applicationId,
            status
        );
    }

    public PaymentSystem mapToUpdate(PaymentSystem paymentSystem){
        paymentSystem.setAccountNumber(Optional.ofNullable(accountNumber).orElse(paymentSystem.getAccountNumber()));
        paymentSystem.setName(Optional.ofNullable(name).orElse(paymentSystem.getName()));
        paymentSystem.setBankName(Optional.ofNullable(bankName).orElse(paymentSystem.getBankName()));
        paymentSystem.setBankLocation(Optional.ofNullable(bankLocation).orElse(paymentSystem.getBankLocation()));
        paymentSystem.setSwiftCode(Optional.ofNullable(swiftCode).orElse(paymentSystem.getSwiftCode()));
        paymentSystem.setIsDownPayment(Optional.ofNullable(isDownPayment).orElse(paymentSystem.getIsDownPayment()));
        paymentSystem.setRakAccountNumber(Optional.ofNullable(rakAccountNumber).orElse(paymentSystem.getRakAccountNumber()));
        paymentSystem.setApplicationId(Optional.ofNullable(applicationId).orElse(paymentSystem.getApplicationId()));
        paymentSystem.setStatus(Optional.ofNullable(status).orElse(paymentSystem.getStatus()));
        return paymentSystem;
    }
    
}
