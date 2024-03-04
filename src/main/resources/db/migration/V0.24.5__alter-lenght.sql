ALTER TABLE master_activity MODIFY COLUMN ACTIVITY_NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_activity MODIFY COLUMN ACTIVITY_CATEGORY_NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_activity_category MODIFY COLUMN ACTIVITY_CATEGORY_NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_doc_status MODIFY COLUMN NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_document MODIFY COLUMN TITLE varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_fiscal_correction MODIFY COLUMN TITLE varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system MODIFY COLUMN ACCOUNT_NUMBER varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system MODIFY COLUMN NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system MODIFY COLUMN BANK_NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL COMMENT 'UNUSED';
ALTER TABLE master_payment_system MODIFY COLUMN BANK_LOCATION varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system MODIFY COLUMN SWIFT_CODE varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL COMMENT 'UNUSED';
ALTER TABLE master_payment_system_vendor MODIFY COLUMN ACCOUNT_NUMBER varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system_vendor MODIFY COLUMN NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system_vendor MODIFY COLUMN BANK_NAME varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system_vendor MODIFY COLUMN BANK_LOCATION varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_payment_system_vendor MODIFY COLUMN SWIFT_CODE varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_tax_period MODIFY COLUMN TAX_PERIOD_TITLE varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;
ALTER TABLE master_tax_type MODIFY COLUMN TAX_TYPE_TITLE varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL;

