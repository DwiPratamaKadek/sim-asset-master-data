CREATE TABLE `master_activity`
( 
    `ACTIVITY_ID`               bigint(20)          NOT NULL,
    `ACTIVITY_NAME`             varchar(50)         NOT NULL,
    `ACTIVITY_DESC`             text,
    `ACTIVITY_CATEGORY_ID`      bigint(20)          NOT NULL,
    `ACTIVITY_CATEGORY_NAME`    varchar(50)         NOT NULL,
    PRIMARY KEY (`ACTIVITY_ID`),
    KEY `X_MASTER_ACTIVITY_CATEGORY` (`ACTIVITY_CATEGORY_ID`),
    CONSTRAINT `X_MASTER_ACTIVITY_CATEGORY` FOREIGN KEY (`ACTIVITY_CATEGORY_ID`) REFERENCES `master_activity_category` (`ACTIVITY_CATEGORY_ID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1
  COLLATE = latin1_swedish_ci;