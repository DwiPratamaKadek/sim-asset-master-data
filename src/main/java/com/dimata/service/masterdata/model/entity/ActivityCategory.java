package com.dimata.service.masterdata.model.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "master_activity_category")
public class ActivityCategory extends PanacheEntityBase{
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "ACTIVITY_CATEGORY_ID")
    public Long id;

    @Column(name = "ACTIVITY_CATEGORY_NAME")
    public String activityCategoryName;
}
