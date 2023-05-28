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
    public String accountNumber;

    @Column(name = "NAME")
    @NotNull
    public String name;

    @Column(name = "BANK_NAME")
    @NotNull
    public String bankName;

    @Column(name = "BANK_LOCATION")
    @NotNull
    public String bankLocation;

    @Column(name = "SWIFT_CODE")
    @NotNull
    public String swiftCode;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    public Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    public Date updatedAt;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}