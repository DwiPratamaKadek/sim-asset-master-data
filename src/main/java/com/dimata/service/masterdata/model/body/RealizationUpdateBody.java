package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Realization;

public record RealizationUpdateBody(
    Long id,
    String name,
    Long applicationId,
    CommonStatus status
) {
    public RealizationUpdateBody withId(long id){
        return new RealizationUpdateBody(
            id,
            name,
            applicationId,
            status
        );
    }

    public Realization mapToUpdate(Realization realization){
        realization.setName(Optional.ofNullable(name).orElse(realization.getName()));
        realization.setApplicationId(Optional.ofNullable(applicationId).orElse(realization.getApplicationId()));
        realization.setStatus(Optional.ofNullable(status).orElse(realization.getStatus()));
        return realization;
    }
    
}
