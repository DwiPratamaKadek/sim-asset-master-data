package com.dimata.service.masterdata.model.entity;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "master_tax_period")
@Data
public class TaxPeriod{
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "TAX_PERIOD_ID")
    public Long id;

    @Column(name = "TAX_PERIOD_TITLE")
    public String taxPeriodTitle;

    @Column(name = "START_DATE")
    public LocalDate startDate;

    @Column(name = "END_DATE")
    public LocalDate endDate;

    @Column(name = "TAX_PERIOD_STATUS")
    public String categoryCode;
    
    @CreationTimestamp
    @Column(name = "CREATED_AT")
    public Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    public Date updatedAt;

    @Column(name = "XK_APPLICATION_ID")
    public Long applicationId;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
