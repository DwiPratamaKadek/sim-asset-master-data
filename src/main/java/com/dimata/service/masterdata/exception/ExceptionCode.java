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
	SERVICE_COMM_PROBLEM("Service communication problem"),
	//---------- HANYA MODIF DIBAGIAN BAWAH INI
	ACTIVITY_NOT_FOUND("Activity not found"),
	CATEGORY_NOT_FOUND("Category not found"),
	EXPENSE_TYPE_NOT_FOUND("Expense type not found"),
	PRODUCT_EXPENSE_TYPE_NOT_FOUND("Product expense type not found"),
	CURRENCY_NOT_FOUND("Currency not found"),
	BUDGET_NOT_FOUND("Currency not found"),

	//---------- PRODUCT CLIENT
	PRODUCT_NOT_FOUND("Product not found"),
	TAX_PERIOD_NOT_FOUND("Tax period not found")
	;

	@Getter
	private final String message;

	ExceptionCode(String message) {
		this.message = message;
	}
	
}
