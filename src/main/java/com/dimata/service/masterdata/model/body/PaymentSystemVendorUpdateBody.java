package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentSystem;
import com.dimata.service.masterdata.model.entity.PaymentSystemVendor;

public record PaymentSystemVendorUpdateBody(
    Long id,
    String accountNumber,
    String name,
    String bankName,
    String bankLocation,
    String swiftCode,
    Long applicationId,
    CommonStatus status
) {
    public PaymentSystemVendorUpdateBody withId(long id){
        return new PaymentSystemVendorUpdateBody(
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

    public PaymentSystemVendor mapToUpdate(PaymentSystemVendor paymentSystemVendor){
        paymentSystemVendor.setAccountNumber(Optional.ofNullable(accountNumber).orElse(paymentSystemVendor.getAccountNumber()));
        paymentSystemVendor.setName(Optional.ofNullable(name).orElse(paymentSystemVendor.getName()));
        paymentSystemVendor.setBankName(Optional.ofNullable(bankName).orElse(paymentSystemVendor.getBankName()));
        paymentSystemVendor.setBankLocation(Optional.ofNullable(bankLocation).orElse(paymentSystemVendor.getBankLocation()));
        paymentSystemVendor.setSwiftCode(Optional.ofNullable(swiftCode).orElse(paymentSystemVendor.getSwiftCode()));
        paymentSystemVendor.setApplicationId(Optional.ofNullable(applicationId).orElse(paymentSystemVendor.getApplicationId()));
        paymentSystemVendor.setStatus(Optional.ofNullable(status).orElse(paymentSystemVendor.getStatus()));
        return paymentSystemVendor;
    }
    
}
