CREATE TABLE `master_document` (
    `DOCUMENT_ID` bigint(20) NOT NULL,
    `TITLE` varchar(64) NOT NULL,
    `DESCRIPTION` text DEFAULT NULL,
    `SIZE` int(11) NOT NULL,
    `TYPE` varchar(16) NOT NULL,
    `STATUS` ENUM('ACTIVE', 'DEACTIVATE', 'DRAFT'),
    `UPLOADED_DATE` date NOT NULL,
    `UPLOADED_BY` varchar(24) NOT NULL,
    `XK_STORAGE_ID` bigint(20) NOT NULL,
    `CREATED_AT` datetime,
    `UPDATED_AT` datetime,
    `XK_APPLICATION_ID` bigint(20),
    PRIMARY KEY (`DOCUMENT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;