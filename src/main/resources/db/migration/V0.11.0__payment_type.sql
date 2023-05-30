CREATE TABLE `master_payment_type` (
    `PAYMENT_TYPE_ID` bigint(20) NOT NULL,
    `NAME` varchar(128) NOT NULL,
    `STATUS` ENUM('ACTIVE', 'DEACTIVATE', 'DRAFT'),
    `CREATED_AT` datetime,
    `UPDATED_AT` datetime,
    `XK_APPLICATION_ID` bigint(20),
    PRIMARY KEY (`PAYMENT_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;