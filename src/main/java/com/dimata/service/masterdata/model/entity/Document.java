package com.dimata.service.masterdata.model.entity;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RegisterForReflection
@Entity
@Table(name = "master_document")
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

    @Column(name = "XK_TENANT_ID")
    private Long tenantId;

    @Column(name = "UPLOADED_DATE")
    private LocalDate uploadDate;

    @Column(name = "UPLOADED_BY")
    @NotNull
    private String uploadBy;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status = CommonStatus.ACTIVE;

    public void setStatus(CommonStatus status) {
        this.status = Objects.requireNonNullElse(status, CommonStatus.ACTIVE);
    }

    @Column(name = "XK_STORAGE_REF_ID")
    private String storageRefId;

    @Column(name = "SERVICE_NAME")
    private String serviceName;

    @Column(name = "XK_SERVICE_DOCUMENT_ID")
    private Long serviceDocumentId;
    
}
