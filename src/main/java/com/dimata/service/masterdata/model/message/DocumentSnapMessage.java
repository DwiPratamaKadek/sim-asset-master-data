package com.dimata.service.masterdata.model.message;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import com.dimata.service.masterdata.model.entity.Document;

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
        Long tenantId,
        Integer size
) {

    public Document mapToDocument() {
        var doc = new Document();
        doc.setTenantId(tenantId);
        doc.setStatus(status);
        doc.setUploadDate(uploadedDate);
        doc.setSize(size == null ? 1 : size); // TODO untuk sekarang ini.
        doc.setDesc(description);
        doc.setTitle(title);
        doc.setType(type);
        doc.setServiceDocumentId(serviceDocumentId);
        doc.setUploadBy(""); // TODO Inget di ganti
        doc.setServiceName(serviceName);
        doc.setStorageId(storageId);
        doc.setStorageRefId(storageRefId);
        return doc;
    }

}
