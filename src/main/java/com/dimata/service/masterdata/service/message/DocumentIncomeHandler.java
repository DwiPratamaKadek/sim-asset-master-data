package com.dimata.service.masterdata.service.message;

import com.dimata.service.masterdata.model.message.DocumentSnapMessage;
import com.dimata.service.masterdata.service.repository.DocumentRepository;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class DocumentIncomeHandler {

    @Inject
    DocumentRepository documentRepository;

    @Incoming("document-snap")
    public void consume(JsonObject object) {
        var message = object.mapTo(DocumentSnapMessage.class);

    }
}
