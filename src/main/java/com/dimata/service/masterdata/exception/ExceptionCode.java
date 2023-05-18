package com.dimata.service.masterdata.exception;

import lombok.Getter;

public enum ExceptionCode {
	F_NV("Form not Valid"),
	CFG_R("Config is required"),
	AUTH_PROBLEM("Authentication Problem, common is token expired"),
	CFG_VALUE_NO_VALID("Config Value Not Valid"),
	JWT_PAYLOAD_NO_VALID("Jwt payload is not valid"),
	JWT_KEY_ID_NOT_FOUND("Jwt KeyId not found"),
	JWT_UNAUTHENTICATION("Jwt is not permit"),
	JWT_IS_EXPIRED("Jwt is expired"),
	JWT_SIG_NOT_VALID("Jwt signature not valid"),
	ID_ALREADY_EXIST("Id already exist"),
	//---------- HANYA MODIF DIBAGIAN BAWAH INI
	WRONG_PAYLOAD_FORMAT("Wrong payload format"),
	SCOPE_ALREADY_REGISTERED("Scope already registered"),
	NOTIF_TOKEN_NOT_FOUND("Notif token not found"),
	NOT_APP_NOTIF_KEY("Not app notif key"),
	USER_FM_TOKEN_NOT_FOUND("User fm token not found");

	@Getter
	private final String message;

	ExceptionCode(String message) {
		this.message = message;
	}
	
}
