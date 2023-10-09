package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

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