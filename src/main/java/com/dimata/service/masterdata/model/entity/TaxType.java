package com.dimata.service.masterdata.model.entity;

import java.util.Objects;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "master_tax_type")
@Data
public class TaxType extends PanacheEntityBase{
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "TAX_TYPE_ID")
    public Long id;

    @Column(name = "TAX_TYPE_TITLE")
    public String taxTypeTittle;

    @Column(name = "TAX_TYPE_VALUE")
    public Long taxTypeValue;

    @Column(name = "DETAIL")
    public String detail;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}