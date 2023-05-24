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
@Table(name = "master_document")
@Data
@EqualsAndHashCode(callSuper=false)
public class Document {
    
    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "DOCUMENT_ID")
    public Long id;
    
    @Column(name = "XK_STORAGE_ID")
    public Long storageId;

    @Column(name = "TITLE")
    @NotNull
    private String title;

    @Column(name = "DESCRIPTION")
    @NotNull
    private String desc;

    @Column(name = "SIZE")
    @NotNull
    private Integer size;

    @Column(name = "TYPE")
    @NotNull
    private String type;

    @CreationTimestamp
    @Column(name = "CREATED_AT")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    private Date updatedAt;

    @Column(name = "XK_APPLICATION_ID")
    private Long applicationId;

    @CreationTimestamp
    @Column(name = "UPLOADED_DATE")
    private Date uploadDate;

    @Column(name = "UPLOADED_BY")
    @NotNull
    private String uploadBy;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }
    
}
