CREATE DATABASE IF NOT EXISTS AccessControlApp;

CREATE TABLE AccessControlApp.access_badges (
    `access_badge_id` INT AUTO_INCREMENT,
    `badge_number` VARCHAR(255),
    `holder_name` VARCHAR(255),
    `status` VARCHAR(255),
    `expiration_date` DATETIME,
PRIMARY KEY (access_badge_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE AccessControlApp.access_zones (
    `access_zone_id` INT AUTO_INCREMENT,
    `name` VARCHAR(255),
    `location_code` VARCHAR(255),
    `security_level` VARCHAR(255),
PRIMARY KEY (access_zone_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE AccessControlApp.access_permissions (
    `access_permission_id` INT AUTO_INCREMENT,
    `access_badge_id` INT,
    `access_zone_id` INT,
    `valid_from` DATETIME,
    `valid_until` DATETIME,
PRIMARY KEY (access_permission_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE AccessControlApp.access_events (
    `access_event_id` INT AUTO_INCREMENT,
    `access_badge_id` INT,
    `access_zone_id` INT,
    `event_type` VARCHAR(255),
    `occurred_at` DATETIME,
PRIMARY KEY (access_event_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

USE drcvelocity;
