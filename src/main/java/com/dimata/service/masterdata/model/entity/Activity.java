package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "master_activity")
@Data
@EqualsAndHashCode(callSuper=false)
public class Activity{
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "ACTIVITY_ID")
    public Long id;

    @Column(name = "ACTIVITY_NAME")
    @NotNull
    public String activityName;

    @Column(name = "ACTIVITY_DESC")
    public String activityDesc;

    @Column(name = "ACTIVITY_CATEGORY_NAME")
    @NotNull
    public String activityCategoryName;

    @Column(name = "ACTIVITY_CATEGORY_ID")
    @NotNull
    public Long activityCategoryId;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    public Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    public Date updatedAt;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
