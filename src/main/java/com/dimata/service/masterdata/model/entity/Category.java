package com.dimata.service.masterdata.model.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "master_category")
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
    public String categoryPoint;

    @Column(name = "CATEGORY_DESC")
    public String categoryDesc;

    @Column(name = "CATEGORY_PARENT")
    public Long categoryParent;

    @Column(name = "CATEGORY_TYPE")
    public String categoryType;
}
