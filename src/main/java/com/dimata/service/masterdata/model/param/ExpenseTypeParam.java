package com.dimata.service.masterdata.model.param;

import com.dimata.service.masterdata.core.rest.CommonParam;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jboss.resteasy.reactive.RestQuery;

@Data
@EqualsAndHashCode(callSuper = true)
public class ExpenseTypeParam extends CommonParam {
    @RestQuery
    private String name;
}
