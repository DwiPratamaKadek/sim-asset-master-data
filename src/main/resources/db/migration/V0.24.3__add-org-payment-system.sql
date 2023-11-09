ALTER TABLE master_payment_system ADD XK_COMPANY_ID bigint NOT NULL;
ALTER TABLE master_payment_system ADD COMPANY_NAME varchar(128) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system ADD XK_DIVISION_ID bigint NOT NULL;
ALTER TABLE master_payment_system ADD DIVISION_NAME varchar(128) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system ADD XK_DEPARTMENT_ID bigint NULL;
ALTER TABLE master_payment_system ADD DEPARTMENT_NAME varchar(128) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
ALTER TABLE master_payment_system ADD XK_LOCATION_ID bigint NULL;
ALTER TABLE master_payment_system ADD LOCATION_NAME varchar(128) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL;
