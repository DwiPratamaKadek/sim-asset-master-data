CREATE TABLE `master_payment_system_vendor` (
    `PAYMENT_SYSTEM_VENDOR_ID` bigint(20) NOT NULL,
    `ACCOUNT_NUMBER` varchar(56) NOT NULL,
    `NAME` varchar(56) NOT NULL,
    `BANK_NAME` varchar(56) NOT NULL,
    `BANK_LOCATION` varchar(56) NOT NULL,
    `SWIFT_CODE` varchar(56) NOT NULL,
    `STATUS` ENUM('ACTIVE', 'DEACTIVATE', 'DRAFT'),
    `CREATED_AT` datetime,
    `UPDATED_AT` datetime,
    `XK_APPLICATION_ID` bigint(20),
    PRIMARY KEY (`PAYMENT_SYSTEM_VENDOR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;