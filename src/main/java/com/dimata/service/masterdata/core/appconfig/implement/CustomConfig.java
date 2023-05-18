package com.dimata.service.masterdata.core.appconfig.implement;

import com.dimata.service.masterdata.core.appconfig.AppConfig;
import com.dimata.service.masterdata.core.appconfig.AppConfigSpec;


public class CustomConfig implements AppConfigSpec {

    @Override
    public AppConfig validate(AppConfig entity) {
        validateInput(entity);
        return entity;
    }
    
}
