package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

import com.dimata.service.masterdata.dto.enums.CoaType;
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
    //TODO READ ME TOLONG YANG MAKE PAYMENT SYSTEM//
    /**
     * TOLONG DI PERHATIIN KOMENNYA YA, KARENA GA ADA WAKTU UNTUK REFRACTOR, JADI NAMANYA DI BIARIN AJA
     *
     * PAYMENT SYSTEM INI SEKARANG JADI COA, DIMANA COA INI NANTI MEWAKILI 3 MASTER
     * 1. PAJAK (TIPE PAJAK)
     * 2. SISTEM PEMBAYARAN / SUMBER PEMBAYARAN
     * 3. KATEGORI
     * JADI, KLO ADA FORM YANG MAKE SALAH DARI DARI KETIGA DATA ITU, SILAHKAN DI FILTER AJA SESUAI KEBUTUHAN
     * MISAL KLO DIA PERLU SISTEM PEMBAYARAN, FILTER JADI SISTEM PEMBAYARAN AJA, PERLU PAJAK FILTER JADI PAJAK AJA, SO ON SO FORTH
     */

    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "PAYMENT_SYSTEM_ID")
    public Long id; // ID COA //

    @Column(name = "XK_APPLICATION_ID")
    public Long applicationId;

    @Column(name = "ACCOUNT_NUMBER")
    @NotNull
    private String accountNumber; // NO AKUN COA //

    @Column(name = "NAME")
    @NotNull
    private String name; // NAMA COA //

    @Column(name = "BANK_NAME")
    private String bankName; // UNUSED, GA DI PAKE //

    @Column(name = "BANK_LOCATION")
    private String bankLocation; // COA LOCATION //

    @Column(name = "SWIFT_CODE")
    private String swiftCode; // UNUSED, GA DI PAKE //

    @Column(name = "IS_DOWN_PAYMENT")
    private Boolean isDownPayment; // FLAG UNTUK SUMBER PEMBAYARAN / PAYMENT PANJAR //

    @Column(name = "RAK_ACCOUNT_NUMBER")
    private String rakAccountNumber; // RAK NUMBER UNTUK PAYMENT PANJAR //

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

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "TYPE")
    private CoaType coaType;

    @Column(name = "BRANCH_CODE")
    public String branchCode;

    @Column(name = "IS_COA")
    public Boolean isCoa;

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