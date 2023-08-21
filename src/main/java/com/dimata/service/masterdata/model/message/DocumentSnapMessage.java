package com.dimata.service.masterdata.model.message;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import java.time.LocalDate;

/**
 * Message untuk menyimpan snap document dari service lain.
 */
public record DocumentSnapMessage(
        String payloadId,
        Long serviceDocumentId,
        String serviceName,
        String title,
        String description,
        String type,
        CommonStatus status,
        LocalDate uploadedDate,
        Long storageId,
        String storageRefId,
        Long tenantId
) {

}
