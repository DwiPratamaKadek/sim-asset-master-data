package com.dimata.service.masterdata.model.entity;

import java.util.Date;
import java.util.Objects;

import com.dimata.service.masterdata.model.enums.ExpType;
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
@Table(name = "master_realization")
@Data
@EqualsAndHashCode(callSuper=false)
public class Realization {
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "REALIZATION_ID")
    public Long id;

    @Column(name = "XK_APPLICATION_ID")
    private Long applicationId;

    @Column(name = "NAME")
    @NotNull
    private String name;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    private Date updatedAt;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    @Column(name = "EXPENSE_TYPE")
    @Enumerated(EnumType.STRING)
    @NotNull
    private ExpType type;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
}
