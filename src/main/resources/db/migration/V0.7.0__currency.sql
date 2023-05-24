CREATE TABLE `master_currency` (
    `CURRENCY_ID` bigint(20) NOT NULL,
    `NAME` varchar(24) NOT NULL,
    `CODE` varchar(16) NOT NULL,
    `SYMBOL` varchar(8) NOT NULL,
    `STATUS` ENUM('ACTIVE', 'DEACTIVATE', 'DRAFT'),
    `CREATED_AT` datetime,
    `UPDATED_AT` datetime,
    `XK_APPLICATION_ID` bigint(20),
    PRIMARY KEY (`CURRENCY_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;