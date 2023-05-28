package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentSystem;

public record PaymentSystemUpdateBody(
    Long id,
    String accountNumber,
    String name,
    String bankName,
    String bankLocation,
    String swiftCode,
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
            applicationId,
            status
        );
    }

    public PaymentSystem mapToUpdate(PaymentSystem paymentSystem){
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
