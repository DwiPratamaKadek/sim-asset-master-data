package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Document;

public record DocumentCreateBody(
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
    public DocumentCreateBody withId(long id){
        return new DocumentCreateBody(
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

    public Document mapToCreate(){
        var document = new Document();
        document.setStorageId(storageId);
        document.setTitle(title);
        document.setDesc(desc);
        document.setSize(size);
        document.setType(type);
        document.setUploadBy(uploadBy);
        document.setApplicationId(applicationId);
        document.setStatus(status);
        return document;
    }
    
}
