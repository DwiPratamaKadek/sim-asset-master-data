package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "master_tax_type")
@Data
public class TaxType{
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "TAX_TYPE_ID")
    public Long id;

    @Column(name = "TAX_TYPE_TITLE")
    public String taxTypeTitle;

    @Column(name = "TAX_TYPE_VALUE")
    public Long taxTypeValue;

    @Column(name = "DETAIL")
    public String detail;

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