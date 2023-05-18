package com.dimata.service.masterdata.service.crud;

import java.util.List;
import java.util.Objects;

import com.dimata.service.masterdata.model.body.TaxPeriodBody;
import com.dimata.service.masterdata.model.entity.TaxPeriod;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

@ApplicationScoped
public class TaxPeriodCrud {
    public TaxPeriod create(@Valid TaxPeriodBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }

    private TaxPeriod createInput(TaxPeriodBody input){
        var taxPeriod = input.mapToCreate();
        taxPeriod.persist();
        return taxPeriod;
    }

    public TaxPeriod update(@Valid TaxPeriodBody body){
        Objects.requireNonNull(body, "updateInput");
        var taxPeriod = getById(body.id());
        return updateInput(taxPeriod, body);
    }

    public TaxPeriod getById(long id){
        return TaxPeriod.findById(id);
    }

    public TaxPeriod updateInput(TaxPeriod taxPeriod, TaxPeriodBody body){
        return body.mapToUpdate(taxPeriod);
    }

    public List<TaxPeriod> getAll(){
        var panacheQuery = TaxPeriod.findAll();
        return panacheQuery.list();
    }
}
