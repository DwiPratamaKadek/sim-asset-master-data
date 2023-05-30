package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.DocStatus;

public record DocStatusUpdateBody(
    Long id,
    String name,
    Long applicationId,
    CommonStatus status
) {
    public DocStatusUpdateBody withId(long id){
        return new DocStatusUpdateBody(
            id,
            name,
            applicationId,
            status
        );
    }

    public DocStatus mapToUpdate(DocStatus docStatus){
        docStatus.setName(Optional.ofNullable(name).orElse(docStatus.getName()));
        docStatus.setApplicationId(Optional.ofNullable(applicationId).orElse(docStatus.getApplicationId()));
        docStatus.setStatus(Optional.ofNullable(status).orElse(docStatus.getStatus()));
        return docStatus;
    }
    
}
