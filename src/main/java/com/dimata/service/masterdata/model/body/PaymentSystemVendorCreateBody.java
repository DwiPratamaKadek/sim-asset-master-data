package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.PaymentSystem;
import com.dimata.service.masterdata.model.entity.PaymentSystemVendor;

import jakarta.validation.constraints.NotNull;

public record PaymentSystemVendorCreateBody(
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
    public PaymentSystemVendorCreateBody withId(long id){
        return new PaymentSystemVendorCreateBody(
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

    public PaymentSystemVendor mapToCreate(){
        var paymentSystemVendor = new PaymentSystemVendor();
        paymentSystemVendor.setAccountNumber(accountNumber);
        paymentSystemVendor.setName(name);
        paymentSystemVendor.setBankName(bankName);
        paymentSystemVendor.setBankLocation(bankLocation);
        paymentSystemVendor.setSwiftCode(swiftCode);
        paymentSystemVendor.setApplicationId(applicationId);
        paymentSystemVendor.setStatus(status);
        return paymentSystemVendor;
    }
}