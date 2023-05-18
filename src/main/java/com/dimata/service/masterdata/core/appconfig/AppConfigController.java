package com.dimata.service.masterdata.core.appconfig;

import com.dimata.service.masterdata.core.util.CommonStatic;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path(CommonStatic.V1)
public class AppConfigController {
    public static final String BASE_URL = "/app-conf";
    public static final String ADMIN_URL = CommonStatic.ADMIN + BASE_URL;
    public static final String MAINTAINER_URL = CommonStatic.MAINTAINER + BASE_URL;

    @Inject
    protected AppConfigFactory factory;

    //----------- MAINTAINER SEC

    @POST
    @Path(MAINTAINER_URL)
    @Transactional
    public AppConfig insertConfig(AppConfig config) {
        return factory.validateThenSave(config);
    }
}
