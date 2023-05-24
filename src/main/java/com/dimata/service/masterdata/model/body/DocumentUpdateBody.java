package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Document;

public record DocumentUpdateBody(
    Long id,
    Long storageId,
    String title,
    String desc,
    Integer size,
    String type,
    Long applicationId,
    String uploadBy,
    CommonStatus status
) {
    public DocumentUpdateBody withId(long id){
        return new DocumentUpdateBody(
            id,
            storageId,
            title,
            desc,
            size,
            type,
            applicationId,
            uploadBy,
            status
        );
    }

    public Document mapToUpdate(Document document){
        document.setStorageId(Optional.ofNullable(storageId).orElse(document.getStorageId()));
        document.setTitle(Optional.ofNullable(title).orElse(document.getTitle()));
        document.setDesc(Optional.ofNullable(desc).orElse(document.getDesc()));
        document.setSize(Optional.ofNullable(size).orElse(document.getSize()));
        document.setType(Optional.ofNullable(type).orElse(document.getType()));
        document.setUploadBy(Optional.ofNullable(uploadBy).orElse(document.getUploadBy()));
        document.setApplicationId(Optional.ofNullable(applicationId).orElse(document.getApplicationId()));
        document.setStatus(Optional.ofNullable(status).orElse(document.getStatus()));
        return document;
    }
    
}
