package com.dimata.service.masterdata.service.message;

import com.dimata.service.masterdata.model.entity.Document;
import com.dimata.service.masterdata.model.message.DocumentSnapMessage;
import com.dimata.service.masterdata.service.repository.DocumentRepository;
import io.quarkus.logging.Log;
import io.smallrye.reactive.messaging.annotations.Blocking;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class DocumentIncomeHandler {

    @Inject
    DocumentRepository documentRepository;

    @Incoming("document-snap")
    @Transactional
    @Blocking
    public void consume(JsonObject object) {
        var message = object.mapTo(DocumentSnapMessage.class);
        Log.info("Document Snap Payload = " + message.toString());
        var document = message.mapToDocument();
        documentRepository.persist(document);
    }
}
