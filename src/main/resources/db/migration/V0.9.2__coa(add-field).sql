ALTER TABLE `master_chart_of_account`
MODIFY `XK_DEPARTMENT_ID` bigint(20),
ADD `XK_DIVISION_ID` bigint(20),
ADD `DIVISION_NAME` varchar(100),
ADD `XK_LOCATION_ID` bigint(20),
ADD `LOCATION_NAME` varchar(100);