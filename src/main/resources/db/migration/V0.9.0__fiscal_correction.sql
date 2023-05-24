CREATE TABLE `master_fiscal_correction` (
    `FISCAL_CORRECTION_ID` bigint(20) NOT NULL,
    `TITLE` varchar(24) NOT NULL,
    `VALUE` int(11) NOT NULL,
    `STATUS` ENUM('ACTIVE', 'DEACTIVATE', 'DRAFT'),
    `CREATED_AT` datetime,
    `UPDATED_AT` datetime,
    `XK_APPLICATION_ID` bigint(20),
    PRIMARY KEY (`FISCAL_CORRECTION_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;