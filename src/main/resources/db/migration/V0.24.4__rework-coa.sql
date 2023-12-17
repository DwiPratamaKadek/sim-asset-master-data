ALTER TABLE master_payment_system ADD IS_COA tinyint(1) NULL;
ALTER TABLE master_payment_system ADD `TYPE` enum('PAYMENT', 'TAX', 'CATEGORY') NULL;
ALTER TABLE master_payment_system ADD BRANCH_CODE varchar(255) NULL;
ALTER TABLE master_payment_system MODIFY COLUMN BANK_NAME varchar(56) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL COMMENT 'UNUSED';
ALTER TABLE master_payment_system MODIFY COLUMN SWIFT_CODE varchar(56) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL COMMENT 'UNUSED';
ALTER TABLE master_payment_system MODIFY COLUMN RAK_ACCOUNT_NUMBER varchar(56) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL COMMENT 'CUMA DI ISI KLO PAYMENT PANJAR';

