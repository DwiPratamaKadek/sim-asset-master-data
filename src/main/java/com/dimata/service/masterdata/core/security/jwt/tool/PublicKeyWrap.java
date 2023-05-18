package com.dimata.service.masterdata.core.security.jwt.tool;

import lombok.Data;

@Data
public class PublicKeyWrap {
    private final String id;
    private final String publicKey;
}
