package com.dimata.service.masterdata.service.crud;

import java.util.List;
import java.util.Objects;

import com.dimata.service.masterdata.model.body.TaxTypeBody;
import com.dimata.service.masterdata.model.entity.TaxType;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

@ApplicationScoped

public class TaxTypeCrud {
    public TaxType create(@Valid TaxTypeBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private TaxType createInput(TaxTypeBody input){
        var taxType = input.mapToCreate();
        taxType.persist();
        return taxType;
    }

    public TaxType update(@Valid TaxTypeBody body){
        Objects.requireNonNull(body, "updateInput");
        var taxType = getById(body.id());
        return updateInput(taxType, body);
    }

    public TaxType getById(long id){
        return TaxType.findById(id);
    }

    public TaxType updateInput(TaxType taxType, TaxTypeBody body){
        return body.mapToUpdate(taxType);
    }

    public List<TaxType> getAll(){
        var panacheQuery = TaxType.findAll();
        return panacheQuery.list();
    }
    
}
