package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CoaType;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;
import com.dimata.service.masterdata.model.entity.PaymentSystem;
import jakarta.validation.constraints.NotNull;

public record PaymentSystemUpdateBody(
    Long id,
    String accountNumber,
    String name,
    String bankName, // UNUSED //
    String bankLocation,
    String swiftCode, // UNUSED //
    Boolean isDownPayment,
    String rakAccountNumber,
    Long applicationId,
    CommonStatus status,
    @NotNull Long companyId,
    @NotNull Long divisionId,
    Long departmentId,
    Long locationId,
    CoaType coaType,
    Boolean isCoa,
    String branchCode
) {
    public PaymentSystemUpdateBody withId(long id, Long appId){
        return new PaymentSystemUpdateBody(
            id,
            accountNumber,
            name,
            bankName,
            bankLocation,
            swiftCode,
            isDownPayment,
            rakAccountNumber,
            appId,
            status,
            companyId,
            divisionId,
            departmentId,
            locationId, coaType, isCoa, branchCode
        );
    }

    public PaymentSystem mapToUpdate(PaymentSystem paymentSystem, OrganizationClientRes org){
        paymentSystem.setAccountNumber(Optional.ofNullable(accountNumber).orElse(paymentSystem.getAccountNumber()));
        paymentSystem.setName(Optional.ofNullable(name).orElse(paymentSystem.getName()));
        paymentSystem.setBankName(Optional.ofNullable(bankName).orElse(paymentSystem.getBankName()));
        paymentSystem.setBankLocation(Optional.ofNullable(bankLocation).orElse(paymentSystem.getBankLocation()));
        paymentSystem.setSwiftCode(Optional.ofNullable(swiftCode).orElse(paymentSystem.getSwiftCode()));
        paymentSystem.setIsDownPayment(Optional.ofNullable(isDownPayment).orElse(paymentSystem.getIsDownPayment()));
        paymentSystem.setRakAccountNumber(Optional.ofNullable(rakAccountNumber).orElse(paymentSystem.getRakAccountNumber()));
        paymentSystem.setApplicationId(Optional.ofNullable(applicationId).orElse(paymentSystem.getApplicationId()));
        paymentSystem.setStatus(Optional.ofNullable(status).orElse(paymentSystem.getStatus()));

        paymentSystem.setCoaType(Optional.ofNullable(coaType).orElse(paymentSystem.getCoaType()));
        paymentSystem.setBranchCode(Optional.ofNullable(branchCode).orElse(paymentSystem.getBranchCode()));
        paymentSystem.setIsCoa(Optional.ofNullable(isCoa).orElse(paymentSystem.getIsCoa()));

        paymentSystem.setCompanyId(org.companyClientRes().id());
        paymentSystem.setCompanyName(org.companyClientRes().name());

        paymentSystem.setDivisionName(org.divisionClientRes().name());
        paymentSystem.setDivisionId(org.divisionClientRes().id());

        if (org.departmentClientRes() != null) {
            paymentSystem.setDepartmentName(org.departmentClientRes().name());
            paymentSystem.setDepartmentId(org.departmentClientRes().id());
        }

        if (org.locationClientRes() != null) {
            paymentSystem.setLocationName(org.locationClientRes().locationName());
            paymentSystem.setLocationId(org.locationClientRes().id());
        }

        return paymentSystem;
    }
    
}
