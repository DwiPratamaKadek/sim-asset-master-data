package com.dimata.service.masterdata.model.entity;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "master_category")
@Data
public class Category{
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "CATEGORY_ID")
    private Long id;

    @Column(name = "CATEGORY_CODE")
    private String categoryCode;

    @Column(name = "CATEGORY_NAME")
    private String categoryName;

    @Column(name = "CATEGORY_POINT")
    private Integer categoryPoint;

    @NotBlank
    @Column(name = "CATEGORY_DESC")
    private String categoryDesc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CATEGORY_PARENT")
    private Category categoryParent;

    @Column(name = "CATEGORY_TYPE")
    private String categoryType;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    @NotNull
    @Column(name = "XK_TENANT_ID")
    private Long tenantId;

    @Column(name = "XK_COA_ID")
    private Long coaId;

    @Column(name = "XK_COA_NAME")
    private String coaName;

    @Column(name = "XK_COA_CODE")
    public String coaCode;

    @Column(name = "XK_COA_BUDGET")
    public BigDecimal coaBudget;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
