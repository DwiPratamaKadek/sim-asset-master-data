package com.dimata.service.masterdata.model.entity;

import java.util.Objects;

import lombok.Data;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "master_category")
@Data
public class Category extends PanacheEntityBase{
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "CATEGORY_ID")
    public Long id;

    @Column(name = "CATEGORY_CODE")
    public String categoryCode;

    @Column(name = "CATEGORY_NAME")
    public String categoryName;

    @Column(name = "CATEGORY_POINT")
    public Integer categoryPoint;

    @Column(name = "CATEGORY_DESC")
    public String categoryDesc;

    @Column(name = "CATEGORY_PARENT")
    public Long categoryParent;

    @Column(name = "CATEGORY_TYPE")
    public String categoryType;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
