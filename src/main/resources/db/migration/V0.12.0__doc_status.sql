CREATE TABLE `master_doc_status` (
    `DOC_STATUS_ID` bigint(20) NOT NULL,
    `NAME` varchar(56) NOT NULL,
    `STATUS` ENUM('ACTIVE', 'DEACTIVATE', 'DRAFT'),
    `CREATED_AT` datetime,
    `UPDATED_AT` datetime,
    `XK_APPLICATION_ID` bigint(20),
    PRIMARY KEY (`DOC_STATUS_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;