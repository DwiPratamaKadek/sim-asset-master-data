package com.dimata.service.masterdata.dto;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.LocalDate;
import java.util.Date;

@RegisterForReflection
public record DocumentDto(
        Long id,
        Long storageId,
        String title,
        String desc,
        Integer size,
        String type,
        Date createdAt,
        Date updatedAt,
        Long tenantId,
        LocalDate uploadDate,
        String uploadBy,
        CommonStatus status,
        String storageRefId,
        String serviceName,
        Long serviceDocumentId
) {
}
