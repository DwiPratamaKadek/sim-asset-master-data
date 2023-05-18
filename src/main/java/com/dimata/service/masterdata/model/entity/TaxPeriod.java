package com.dimata.service.masterdata.model.entity;

import java.util.Date;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "master_tax_period")
public class TaxPeriod extends PanacheEntityBase{
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "TAX_PERIOD_ID")
    public Long id;

    @Column(name = "TAX_PERIOD_TITLE")
    public String taxPeriodTitle;

    @Column(name = "START_DATE")
    public Date startDate;

    @Column(name = "END_DATE")
    public Date endDate;

    @Column(name = "TAX_PERIOD_STATUS")
    public String categoryCode;
}
