package com.dimata.service.masterdata.model.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "master_tax_type")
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
}