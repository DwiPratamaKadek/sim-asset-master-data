package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "master_payment_system")
@Data
@EqualsAndHashCode(callSuper=false)
public class PaymentSystem {
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "PAYMENT_SYSTEM_ID")
    public Long id;

    @Column(name = "XK_APPLICATION_ID")
    public Long applicationId;

    @Column(name = "ACCOUNT_NUMBER")
    @NotNull
    private String accountNumber;

    @Column(name = "NAME")
    @NotNull
    private String name;

    @Column(name = "BANK_NAME")
    @NotNull
    private String bankName;

    @Column(name = "BANK_LOCATION")
    @NotNull
    private String bankLocation;

    @Column(name = "SWIFT_CODE")
    @NotNull
    private String swiftCode;

    @Column(name = "IS_DOWN_PAYMENT")
    private Boolean isDownPayment;

    @Column(name = "RAK_ACCOUNT_NUMBER")
    private String rakAccountNumber;

    @Column(name = "XK_COMPANY_ID")
    @NotNull
    public Long companyId;

    @Column(name = "COMPANY_NAME", length = 128)
    @NotBlank
    public String companyName;

    @Column(name = "XK_DIVISION_ID")
    @NotNull
    public Long divisionId;

    @Column(name = "DIVISION_NAME", length = 128)
    @NotBlank
    public String divisionName;

    @Column(name = "XK_DEPARTMENT_ID")
    public Long departmentId;

    @Column(name = "DEPARTMENT_NAME", length = 128)
    public String departmentName;

    @Column(name = "XK_LOCATION_ID")
    public Long locationId;

    @Column(name = "LOCATION_NAME", length = 128)
    public String locationName;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    private Date updatedAt;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}