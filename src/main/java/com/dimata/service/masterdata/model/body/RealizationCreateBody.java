package com.dimata.service.masterdata.model.body;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Realization;

import com.dimata.service.masterdata.model.enums.ExpType;
import jakarta.validation.constraints.NotNull;

public record RealizationCreateBody(
    Long id,
    @NotNull(message = "Name is Required")
    String name,
    Long applicationId,
    CommonStatus status,
    ExpType type
) {
    public RealizationCreateBody withId(long id){
        return new RealizationCreateBody(
            id,
            name,
            applicationId,
            status,
            type
        );
    }

    public Realization mapToCreate(){
        var realization = new Realization();
        realization.setName(name);
        realization.setApplicationId(applicationId);
        realization.setStatus(status);
        realization.setType(type);
        return realization;
    }
    
}
