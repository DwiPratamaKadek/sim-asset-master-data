package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CoaType;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.client.response.OrganizationClientRes;
import com.dimata.service.masterdata.model.entity.PaymentSystem;

import jakarta.validation.constraints.NotNull;
import lombok.With;

public record PaymentSystemCreateBody(
    Long id,
    @NotNull(message = "Account Number is Required")
    String accountNumber,
    String name,
    String bankName, // UNUSED //
    String bankLocation,
    String swiftCode,  // UNUSED //
    Boolean isDownPayment,
    String rakAccountNumber,
    @With Long applicationId,
    CommonStatus status,
    @NotNull Long companyId,
    @NotNull Long divisionId,
    Long departmentId,
    Long locationId,
    CoaType coaType,
    Boolean isCoa,
    String branchCode
) {
    public PaymentSystemCreateBody withId(long id){
        return new PaymentSystemCreateBody(
            id,
            accountNumber,
            name,
            bankName,  // UNUSED //
            bankLocation,
            swiftCode,  // UNUSED //
            isDownPayment,
            rakAccountNumber,
            applicationId,
            status,
            companyId,
            divisionId,
            departmentId,
            locationId, coaType, isCoa, branchCode
        );
    }

    public PaymentSystem mapToCreate(OrganizationClientRes org){
        var paymentSystem = new PaymentSystem();
        paymentSystem.setAccountNumber(accountNumber);
        paymentSystem.setName(name);
        paymentSystem.setBankName("-");
        paymentSystem.setBankLocation(bankLocation);
        paymentSystem.setSwiftCode("-");
        paymentSystem.setIsDownPayment(isDownPayment);
        paymentSystem.setRakAccountNumber(rakAccountNumber);
        paymentSystem.setApplicationId(applicationId);
        paymentSystem.setStatus(status);

        paymentSystem.setCoaType(coaType);
        paymentSystem.setBranchCode(branchCode);
        paymentSystem.setIsCoa(isCoa);

        paymentSystem.setCompanyId(org.companyClientRes().id());
        paymentSystem.setCompanyName(org.companyClientRes().name());

        if (org.divisionClientRes() != null) {
            paymentSystem.setDivisionName(org.divisionClientRes().name());
            paymentSystem.setDivisionId(org.divisionClientRes().id());
        }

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