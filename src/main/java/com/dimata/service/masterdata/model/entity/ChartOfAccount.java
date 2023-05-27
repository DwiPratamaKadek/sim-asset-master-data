package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.dto.enums.NormalSign;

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
@Table(name = "master_chart_of_account")
@Data
@EqualsAndHashCode(callSuper=false)
public class ChartOfAccount {
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "CHART_OF_ACCOUNT_ID")
    private Long id;

    @Column(name = "XK_COMPANY_ID")
    @NotNull
    private Long companyId;

    @Column(name = "COMPANY_NAME")
    @NotNull
    private String companyName;

    @Column(name = "XK_DIVISION_ID")
    @NotNull
    private Long divisionId;

    @Column(name = "DIVISION_NAME")
    @NotNull
    private String divisionName;

    @Column(name = "XK_LOCATION_ID")
    @NotNull
    private Long locationId;

    @Column(name = "LOCATION_NAME")
    @NotNull
    private String LocationName;

    @Column(name = "XK_DEPARTMENT_ID")
    @NotNull
    private Long departmentId;

    @Column(name = "DEPARMENT_NAME")
    @NotNull
    private String departmentName;

    @Column(name = "GROUP_ACCOUNT")
    private Integer groupAccount;

    
    @Column(name = "NORMAL_SIGN")
    @Enumerated(EnumType.STRING)
    @NotNull
    private NormalSign normalSign;

    public void setNormalSign(NormalSign normalSign) {
        this.normalSign = Objects.requireNonNullElse(normalSign, NormalSign.DEBET);
    }

    @Column(name = "CODE")
    @NotNull
    private String code;

    @Column(name = "NAME")
    @NotNull
    private String name;

    @Column(name = "BUDGET")
    private Double budget;

    @Column(name = "LEVEL")
    @NotNull
    private Integer level;

    @Column(name = "TYPE")
    @NotNull
    private Integer type;
    
    @Column(name = "PARENT_ID")
    private Long parentId;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    private Date updatedAt;

    @Column(name = "XK_APPLICATION_ID")
    private Long applicationId;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }

}
