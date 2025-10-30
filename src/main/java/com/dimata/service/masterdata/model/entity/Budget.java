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
@Table(name = "master_budget")
@Data
@EqualsAndHashCode(callSuper=false)
public class Budget {

    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "BUDGET_ID")
    public Long id;

    @Column(name = "NAME")
    @NotNull
    private String name;

    @Column(name = "PRICE")
    @NotNull
    private Double price;

    @Column(name="DIVISION_ID")
    @NotNull
    private Long divisionId;

    @Column(name="DIVISION_NAME")
    @NotNull
    private String divisionName;

    @Column(name="ITEM_ID")
    @NotNull
    private  Long itemId;

    @Column(name="ITEM_NAME")
    @NotNull
    private String itemName;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    @Column(name="PERIOD_ID")
    @NotNull
    private Long periodId;

    @Column(name="PERIOD_NAME")
    @NotNull
    private String periodName;

    @Column(name="ACCOUNT_NUMBER_ID")
    @NotNull
    private Long accountNumberId;

    @Column(name="ACCOUNT_NUMBER_NAME")
    @NotNull
    private String accountNumberName;


    @Column(name="UNIT")
    @NotNull
    private String unit;

    @Column(name="UNIT_PRICE")
    @NotNull
    private Double unitPrice;

    @Column(name="COUNT_UNIT")
    @NotNull
    private Long countUnit;



    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
