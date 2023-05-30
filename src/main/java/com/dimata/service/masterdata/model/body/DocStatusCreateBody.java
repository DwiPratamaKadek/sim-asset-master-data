package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.DocStatus;

import jakarta.validation.constraints.NotNull;

public record DocStatusCreateBody(
    Long id,
    @NotNull(message = "Name is Required")
    String name,
    Long applicationId,
    CommonStatus status
) {
    public DocStatusCreateBody withId(long id){
        return new DocStatusCreateBody(
            id,
            name,
            applicationId,
            status
        );
    }

    public DocStatus mapToCreate(){
        var docStatus = new DocStatus();
        docStatus.setName(name);
        docStatus.setApplicationId(applicationId);
        docStatus.setStatus(status);
        return docStatus;
    }
}