ALTER TABLE sim_master_data.master_category DROP FOREIGN KEY FKppk81ij6wthyv9no4iidnx104;
ALTER TABLE sim_master_data.master_category ADD CONSTRAINT FKppk81ij6wthyv9no4iidnx104 FOREIGN KEY (CATEGORY_PARENT) REFERENCES sim_master_data.master_category(CATEGORY_ID) ON DELETE CASCADE ON UPDATE CASCADE;
