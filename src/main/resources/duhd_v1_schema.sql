
SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema duhd
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema duhd
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `duhd` DEFAULT CHARACTER SET utf8mb4 ;
USE `duhd` ;

-- -----------------------------------------------------
-- Table `building_type`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `building_type` ;

CREATE TABLE IF NOT EXISTS `building_type` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL,
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `name` VARCHAR(255) NOT NULL,
  `other_option` VARCHAR(255) NULL,
  `figure_for` INT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `building_type_id` USING BTREE (`id`) VISIBLE);


-- -----------------------------------------------------
-- Table `building_category`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `building_category` ;

CREATE TABLE IF NOT EXISTS `building_category` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `name` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `building_category_id` USING BTREE (`id`) VISIBLE);


-- -----------------------------------------------------
-- Table `building_fact`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `building_fact` ;

CREATE TABLE IF NOT EXISTS `building_fact` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `name` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `building_fact_id` USING BTREE (`id`) VISIBLE);


-- -----------------------------------------------------
-- Table `building_status`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `building_status` ;

CREATE TABLE IF NOT EXISTS `building_status` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `name` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `building_status_id` USING BTREE (`id`) VISIBLE);


-- -----------------------------------------------------
-- Table `possession_category`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `possession_category` ;

CREATE TABLE IF NOT EXISTS `possession_category` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `name` VARCHAR(255) NOT NULL,
  `other_option` TINYTEXT NULL,
  PRIMARY KEY (`id`),
  INDEX `possession_category_id` USING BTREE (`id`) VISIBLE);


-- -----------------------------------------------------
-- Table `budget_used`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `budget_used` ;

CREATE TABLE IF NOT EXISTS `budget_used` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `name` VARCHAR(255) NOT NULL,
  `other_option` VARCHAR(255) NULL,
  PRIMARY KEY (`id`),
  INDEX `budget_used_id` USING BTREE (`id`) VISIBLE);


-- -----------------------------------------------------
-- Table `address`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `address` ;

CREATE TABLE IF NOT EXISTS `address` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `plot_no` VARCHAR(255) NULL,
  `quarter` VARCHAR(255) NULL,
  `building_no` VARCHAR(50) NULL,
  `office_block` VARCHAR(255) NULL,
  `ward_no` VARCHAR(255) NULL,
  `street` VARCHAR(255) NULL,
  `street_2` VARCHAR(255) NULL,
  `township` VARCHAR(255) NULL,
  `region` VARCHAR(255) NULL,
  `district` VARCHAR(255) NULL,
  `department` VARCHAR(255) NULL,
  `country` VARCHAR(255) NULL DEFAULT 'Myanmar',
  PRIMARY KEY (`id`),
  INDEX `address_id` (`id` ASC) VISIBLE);


-- -----------------------------------------------------
-- Table `buildings_3`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `buildings_3` ;

CREATE TABLE IF NOT EXISTS `buildings_3` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `address` MEDIUMTEXT NULL,
  `building_type_id` INT NULL,
  `building_type_other_option` TINYTEXT NULL,
  `building_category_id` INT NULL,
  `current_usage` VARCHAR(255) NULL,
  `estimated_build_year` VARCHAR(45) NULL,
  `estimated_available_year` VARCHAR(45) NULL,
  `estimated_building_value` DECIMAL NULL,
  `building_age` VARCHAR(45) NULL,
  `building_status_id` INT NULL,
  `is_fixed_asset` TINYINT NULL,
  `possession_category_id` INT NULL,
  `Possession_category_other_option` TINYTEXT NULL,
  `budget_used_id` INT NULL,
  `is_historical_building` TINYINT NULL,
  `remark` LONGTEXT NULL,
  `org_name` TINYTEXT NULL,
  `org_id` INT NULL,
  `excel_sheet_no` VARCHAR(50) NULL,
  `excel_line_no` TINYINT NULL,
  `excel_file_name` VARCHAR(100) NULL,
  PRIMARY KEY (`id`),
  INDEX `FK_building_type_id_idx` (`building_type_id` ASC) VISIBLE,
  INDEX `FK_building_category_id_idx` (`building_category_id` ASC) VISIBLE,
  INDEX `FK_building_status_id_idx` (`building_status_id` ASC) VISIBLE,
  INDEX `FK_possession_category_id_idx` (`possession_category_id` ASC) VISIBLE,
  INDEX `FK_budget_used_id_idx` (`budget_used_id` ASC) VISIBLE,
  CONSTRAINT `FK_building_type_id`
    FOREIGN KEY (`building_type_id`)
    REFERENCES `building_type` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_building_category_id`
    FOREIGN KEY (`building_category_id`)
    REFERENCES `building_category` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_building_status_id`
    FOREIGN KEY (`building_status_id`)
    REFERENCES `building_status` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_possession_category_id`
    FOREIGN KEY (`possession_category_id`)
    REFERENCES `possession_category` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_budget_used_id`
    FOREIGN KEY (`budget_used_id`)
    REFERENCES `budget_used` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE);


-- -----------------------------------------------------
-- Table `building_3_building_status`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `building_3_building_status` ;

CREATE TABLE IF NOT EXISTS `building_3_building_status` (
  `id` INT NOT NULL,
  `buildings_3_id` INT NOT NULL,
  `building_fact_id` INT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `building_3_building_status_id` USING BTREE (`id`) VISIBLE,
  INDEX `FK_buildings_3_id_idx` (`buildings_3_id` ASC) VISIBLE,
  INDEX `FK_building_face_id_idx` (`building_fact_id` ASC) VISIBLE,
  CONSTRAINT `FK_buildings_3_id`
    FOREIGN KEY (`buildings_3_id`)
    REFERENCES `buildings_3` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `FK_building_face_id`
    FOREIGN KEY (`building_fact_id`)
    REFERENCES `building_fact` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE);


-- -----------------------------------------------------
-- Table `buildings_4`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `buildings_4` ;

CREATE TABLE IF NOT EXISTS `buildings_4` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` VARCHAR(255) NULL DEFAULT "system",
  `updated_at` TIMESTAMP NULL,
  `updated_by` VARCHAR(255) NULL,
  `status` VARCHAR(10) NOT NULL DEFAULT "ACTIVE",
  `version` VARCHAR(5) NOT NULL DEFAULT "1",
  `guid` VARCHAR(100) NULL,
  `address` MEDIUMTEXT NULL,
  `building_type_id` INT NULL,
  `building_type_other_option` TINYTEXT NULL,
  `building_category_id` INT NULL,
  `current_usage` VARCHAR(255) NULL,
  `estimated_build_year` VARCHAR(45) NULL,
  `estimated_available_year` VARCHAR(45) NULL,
  `estimated_building_value` DECIMAL NULL,
  `building_age` VARCHAR(45) NULL,
  `building_status_id` INT NULL,
  `is_fixed_asset` TINYINT NULL,
  `possession_category_id` INT NULL,
  `Possession_category_other_option` TINYTEXT NULL,
  `budget_used_id` INT NULL,
  `is_historical_building` TINYINT NULL,
  `remark` LONGTEXT NULL,
  `org_name` TINYTEXT NULL,
  `org_id` INT NULL,
  `excel_sheet_no` VARCHAR(50) NULL,
  `excel_line_no` TINYINT NULL,
  `excel_file_name` VARCHAR(100) NULL,
  PRIMARY KEY (`id`),
  INDEX `FK_4_building_category_id_idx` (`building_category_id` ASC) VISIBLE,
  INDEX `FK_4_building_type_id_idx` (`building_type_id` ASC) VISIBLE,
  INDEX `FK_4_budget_used_id_idx` (`budget_used_id` ASC) VISIBLE,
  INDEX `FK_4_possession_category_id_idx` (`possession_category_id` ASC) VISIBLE,
  INDEX `FK_4_building_status_id_idx` (`building_status_id` ASC) VISIBLE,
  CONSTRAINT `FK_4_building_type_id`
    FOREIGN KEY (`building_type_id`)
    REFERENCES `building_type` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_4_building_category_id`
    FOREIGN KEY (`building_category_id`)
    REFERENCES `building_category` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_4_budget_used_id`
    FOREIGN KEY (`budget_used_id`)
    REFERENCES `budget_used` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_4_possession_category_id`
    FOREIGN KEY (`possession_category_id`)
    REFERENCES `possession_category` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT,
  CONSTRAINT `FK_4_building_status_id`
    FOREIGN KEY (`building_status_id`)
    REFERENCES `building_status` (`id`)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT);


-- -----------------------------------------------------
-- Table `building_4_building_status`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `building_4_building_status` ;

CREATE TABLE IF NOT EXISTS `building_4_building_status` (
  `id` INT NOT NULL,
  `buildings_4_id` INT NOT NULL,
  `building_fact_id` INT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `building_3_building_status_id` USING BTREE (`id`) VISIBLE,
  INDEX `FK_building_face_id_idx` (`building_fact_id` ASC) VISIBLE,
  INDEX `FK_buildings_3_id0_idx` (`buildings_4_id` ASC) VISIBLE,
  CONSTRAINT `FK_buildings_4_id`
    FOREIGN KEY (`buildings_4_id`)
    REFERENCES `buildings_4` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `FK_building_fact_id`
    FOREIGN KEY (`building_fact_id`)
    REFERENCES `building_fact` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE);


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
