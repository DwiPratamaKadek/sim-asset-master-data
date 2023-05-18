package com.dimata.service.masterdata.model.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "master_activity")
public class Activity extends PanacheEntityBase{
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "ACTIVITY_ID")
    public Long id;

    @Column(name = "ACTIVITY_NAME")
    public String activityName;

    @Column(name = "ACTIVITY_DESC")
    public String activityDesc;

    @Column(name = "ACTIVITY_CATEGORY_NAME")
    public String activityCategoryName;

    @Column(name = "ACTIVITY_CATEGORY_ID")
    public Long activityCategoryId;
}
