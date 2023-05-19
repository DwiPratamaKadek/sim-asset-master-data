package com.dimata.service.masterdata.model.entity;

import java.util.Objects;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "master_activity")
@Data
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

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
