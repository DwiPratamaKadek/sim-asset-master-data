CREATE TABLE `master_activity_category`
(
    `ACTIVITY_CATEGORY_ID`      bigint(20)      NOT NULL,
    `ACTIVITY_CATEGORY_NAME`    varchar(50)     NOT NULL,
    PRIMARY KEY (`ACTIVITY_CATEGORY_ID`)
) ENGINE = InnoDB
  DEFAULT CHARSET = latin1
  COLLATE = latin1_swedish_ci;