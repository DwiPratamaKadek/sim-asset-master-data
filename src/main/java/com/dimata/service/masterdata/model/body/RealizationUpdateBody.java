package com.dimata.service.masterdata.model.body;

import java.util.Optional;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Realization;
import com.dimata.service.masterdata.model.enums.ExpType;

public record RealizationUpdateBody(
    Long id,
    String name,
    Long applicationId,
    CommonStatus status,
    ExpType type
) {
    public RealizationUpdateBody withId(long id){
        return new RealizationUpdateBody(
            id,
            name,
            applicationId,
            status,
            type
        );
    }

    public Realization mapToUpdate(Realization realization){
        realization.setName(Optional.ofNullable(name).orElse(realization.getName()));
        realization.setApplicationId(Optional.ofNullable(applicationId).orElse(realization.getApplicationId()));
        realization.setStatus(Optional.ofNullable(status).orElse(realization.getStatus()));
        realization.setType(Optional.ofNullable(type).orElse(realization.getType()));
        return realization;
    }
    
}
