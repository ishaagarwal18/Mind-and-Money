-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Aug 23, 2025 at 09:24 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `mindandmoney`
--

DELIMITER $$
--
-- Procedures
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `AddTagToJournal` (IN `p_journal_id` VARCHAR(255), IN `p_tag_id` VARCHAR(255))   BEGIN
    INSERT IGNORE INTO `journal_tags` (`journal_id`, `tag_id`) VALUES (p_journal_id, p_tag_id);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `AddTagToPage` (IN `p_page_id` VARCHAR(255), IN `p_tag_id` VARCHAR(255))   BEGIN
    INSERT IGNORE INTO `page_tags` (`page_id`, `tag_id`) VALUES (p_page_id, p_tag_id);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `CalculateTotalSavings` (IN `p_user_id` VARCHAR(255))   BEGIN
    DECLARE total_budgets DECIMAL(10,2);
    DECLARE total_transactions DECIMAL(10,2);
    
    SELECT IFNULL(SUM(amount), 0) INTO total_budgets FROM `budgets` WHERE `user_id` = p_user_id;
    SELECT IFNULL(SUM(amount), 0) INTO total_transactions FROM `transactions` WHERE `user_id` = p_user_id;
    
    SELECT (total_budgets - total_transactions) AS total_savings;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteCategory` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255))   BEGIN
    DELETE FROM `categories` WHERE `id` = p_id AND `user_id` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteHabit` (IN `p_habit_id` VARCHAR(255), IN `p_user_id` VARCHAR(255))   BEGIN
    DELETE FROM `habits` WHERE `id` = p_habit_id AND `user_id` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteJournal` (IN `p_journal_id` VARCHAR(255))   BEGIN
    DELETE FROM `journals` WHERE `id` = p_journal_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeletePage` (IN `p_page_id` VARCHAR(255))   BEGIN
    DELETE FROM `pages` WHERE `id` = p_page_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteScheduleCategory` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255))   BEGIN
    DELETE FROM `schedule_categories` WHERE `id` = p_id AND `user_id` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteScheduleTask` (IN `p_item_id` VARCHAR(255))   BEGIN
    DELETE FROM `schedule_tasks`
    WHERE `id` = p_item_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteTag` (IN `p_tag_id` VARCHAR(255))   BEGIN
    DELETE FROM `tags` WHERE `id` = p_tag_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteTransaction` (IN `p_id` VARCHAR(255))   BEGIN
    DELETE FROM `transactions` WHERE `id` = p_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteUserAccount` (IN `p_user_id` VARCHAR(255))   BEGIN
    DELETE FROM `user` WHERE `userID` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `DeleteUserDefinedMood` (IN `p_mood_id` VARCHAR(255))   BEGIN
    DELETE FROM `user_defined_moods` WHERE `id` = p_mood_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetBudgetForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_period_type` VARCHAR(10), IN `p_start_date` DATE)   BEGIN
    SELECT `id`, `amount` FROM `budgets` 
    WHERE `user_id` = p_user_id AND `period_type` = p_period_type AND `start_date` = p_start_date;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitBreakdown` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN

    SELECT
        h.name AS habit_name,
        COUNT(hl.habit_id) AS completion_count
    FROM 
        `habits` h
    LEFT JOIN 
        `habit_logs` hl ON h.id = hl.habit_id 
        AND hl.status = 'COMPLETED' 
        AND hl.for_date BETWEEN p_start_date AND p_end_date
    WHERE 
        h.user_id = p_user_id
    GROUP BY 
        h.id, h.name
    ORDER BY 
        h.name;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitCompletionStats` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT 
        `status`,
        COUNT(*) AS status_count
    FROM `habit_logs` hl
    JOIN `habits` h ON hl.habit_id = h.id
    WHERE h.user_id = p_user_id AND hl.for_date BETWEEN p_start_date AND p_end_date
    GROUP BY `status`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitHistory` (IN `p_habit_id` VARCHAR(255))   BEGIN
    SELECT `for_date`, `status` FROM `habit_logs`
    WHERE `habit_id` = p_habit_id
    ORDER BY `for_date` DESC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitLogsForDate` (IN `p_user_id` VARCHAR(255), IN `p_for_date` DATE)   BEGIN
    SELECT 
        hl.habit_id, 
        hl.status 
    FROM `habit_logs` hl 
    JOIN `habits` h ON hl.habit_id = h.id 
    WHERE h.user_id = p_user_id AND hl.for_date = p_for_date;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitLogsForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT 
        h.name AS habit_name,
        hl.for_date,
        hl.status
    FROM `habit_logs` hl
    JOIN `habits` h ON hl.habit_id = h.id
    WHERE h.user_id = p_user_id 
    AND hl.for_date BETWEEN p_start_date AND p_end_date
    ORDER BY hl.for_date DESC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitPerformance` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT 
        h.name,
        SUM(CASE WHEN hl.status = 'COMPLETED' THEN 1 ELSE 0 END) AS completed_days,
        DATEDIFF(p_end_date, p_start_date) + 1 AS total_days
    FROM habits h
    LEFT JOIN habit_logs hl ON h.id = hl.habit_id AND hl.for_date BETWEEN p_start_date AND p_end_date
    WHERE h.user_id = p_user_id
    GROUP BY h.name;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetHabitsForUser` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT `id`, `name` FROM `habits` WHERE `user_id` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetJournalsForUser` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT * FROM `journals` WHERE `user_id` = p_user_id ORDER BY `display_order`, `created_at`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetLastUpdatedJournal` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT * FROM `journals` 
    WHERE `user_id` = p_user_id 
    ORDER BY `last_modified` DESC 
    LIMIT 1;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMissedHabitDays` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    DROP TEMPORARY TABLE IF EXISTS date_range;
    CREATE TEMPORARY TABLE date_range (cal_date DATE);

    
    SET @current_date = p_start_date;
    WHILE @current_date <= p_end_date DO
        INSERT INTO date_range (cal_date) VALUES (@current_date);
        SET @current_date = DATE_ADD(@current_date, INTERVAL 1 DAY);
    END WHILE;


    SELECT 
        h.name AS habit_name,
        COUNT(dr.cal_date) AS missed_days
    FROM 
        `habits` h
    CROSS JOIN 
        date_range dr
    LEFT JOIN 
        `habit_logs` hl ON h.id = hl.habit_id 
        AND hl.status = 'COMPLETED' 
        AND hl.for_date = dr.cal_date
    WHERE 
        h.user_id = p_user_id
        AND hl.habit_id IS NULL -- This is the key: it finds dates where there was no matching completed log
    GROUP BY 
        h.id, h.name
    ORDER BY 
        h.name;

    DROP TEMPORARY TABLE IF EXISTS date_range;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMoodAnalytics` (IN `p_user_id` VARCHAR(255), IN `p_range` VARCHAR(10))   BEGIN
    IF p_range = 'DAILY' THEN
        SELECT `mood_text` AS category, COUNT(*) AS cnt FROM `moods` WHERE `user_id` = p_user_id AND DATE(`mood_time`) = CURDATE() GROUP BY `mood_text`;
    ELSEIF p_range = 'WEEKLY' THEN
        SELECT `mood_text` AS category, COUNT(*) AS cnt FROM `moods` WHERE `user_id` = p_user_id AND `mood_time` >= CURDATE() - INTERVAL 6 DAY GROUP BY `mood_text`;
    ELSEIF p_range = 'MONTHLY' THEN
        SELECT `mood_text` AS category, COUNT(*) AS cnt FROM `moods` WHERE `user_id` = p_user_id AND `mood_time` >= CURDATE() - INTERVAL 1 MONTH GROUP BY `mood_text`;
    END IF;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMoodLogsForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT 
        `mood_text`,
        `mood_time`
    FROM `moods` 
    WHERE `user_id` = p_user_id 
    AND DATE(`mood_time`) BETWEEN p_start_date AND p_end_date
    ORDER BY `mood_time` DESC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMoodOverviewForDate` (IN `p_user_id` VARCHAR(255), IN `p_date` DATE)   BEGIN
    SELECT `category`, COUNT(*) as count 
    FROM `moods` 
    WHERE `user_id` = p_user_id AND DATE(`mood_time`) = p_date 
    GROUP BY `category`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMoodOverviewForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT `category`, COUNT(*) as count 
    FROM `moods` 
    WHERE `user_id` = p_user_id AND DATE(`mood_time`) BETWEEN p_start_date AND p_end_date
    GROUP BY `category`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMoodsForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT `mood_text`, `mood_time` FROM `moods`
    WHERE `user_id` = p_user_id AND DATE(`mood_time`) BETWEEN p_start_date AND p_end_date
    ORDER BY `mood_time` ASC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetMoodTrend` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT
        DATE(mood_time) AS mood_date,
        AVG(
            CASE
                WHEN `category` = 'GOOD' THEN 1.0
                WHEN `category` = 'BAD' THEN -1.0
                ELSE 0.0
            END
        ) AS avg_mood_score
    FROM moods
    WHERE user_id = p_user_id AND DATE(mood_time) BETWEEN p_start_date AND p_end_date
    GROUP BY DATE(mood_time)
    ORDER BY mood_date ASC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetPagesForUser` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT p.id, p.title, p.file_content, p.journal_id, p.created_at, p.last_modified, p.display_order 
    FROM `pages` p
    JOIN `journals` j ON p.journal_id = j.id
    WHERE j.user_id = p_user_id
    ORDER BY p.journal_id, p.display_order, p.created_at;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetScheduleTasksForDate` (IN `p_user_id` VARCHAR(255), IN `p_date` DATE)   BEGIN
    -- This logic finds items where the given date falls between the item's start and end date.
    -- For tasks, end_date is often NULL, so we check for that or if it's the same as the start_date.
    SELECT * FROM `schedule_tasks` 
    WHERE `user_id` = p_user_id 
    AND p_date >= `start_date` AND (p_date <= `end_date` OR `end_date` IS NULL)
    ORDER BY `start_time` ASC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetSpendingByCategoryForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT `category`, SUM(`amount`) as total_spending
    FROM `transactions`
    WHERE `user_id` = p_user_id AND `transaction_date` BETWEEN p_start_date AND p_end_date
    GROUP BY `category`
    ORDER BY total_spending DESC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetTagsForJournal` (IN `p_journal_id` VARCHAR(255))   BEGIN
    SELECT t.id, t.name FROM `tags` t
    JOIN `journal_tags` jt ON t.id = jt.tag_id
    WHERE jt.journal_id = p_journal_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetTagsForPage` (IN `p_page_id` VARCHAR(255))   BEGIN
    SELECT t.id, t.name FROM `tags` t
    JOIN `page_tags` pt ON t.id = pt.tag_id
    WHERE pt.page_id = p_page_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetTransactionsForPeriod` (IN `p_user_id` VARCHAR(255), IN `p_start_date` DATE, IN `p_end_date` DATE)   BEGIN
    SELECT * FROM `transactions`
    WHERE `user_id` = p_user_id AND `transaction_date` BETWEEN p_start_date AND p_end_date
    ORDER BY `transaction_date` DESC, `id` DESC;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetUserCategories` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT `id`, `name` FROM `categories` WHERE `user_id` = p_user_id ORDER BY `name`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetUserDefinedMoods` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT `id`, `mood_text`, `category` FROM `user_defined_moods` WHERE `user_id` = p_user_id ORDER BY `mood_text`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetUserScheduleCategories` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT `id`, `name` FROM `schedule_categories` WHERE `user_id` = p_user_id ORDER BY `name`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetUserTags` (IN `p_user_id` VARCHAR(255))   BEGIN
    SELECT `id`, `name` FROM `tags` WHERE `user_id` = p_user_id ORDER BY `name`;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertCategory` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_name` VARCHAR(255))   BEGIN
    INSERT INTO `categories` (id, user_id, name) VALUES (p_id, p_user_id, p_name);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertHabit` (IN `p_habit_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_name` VARCHAR(255), IN `p_category` VARCHAR(255))   BEGIN
    INSERT INTO `habits` (`id`, `user_id`, `name`, `category`)
    VALUES (p_habit_id, p_user_id, p_name, p_category);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertJournal` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_title` TEXT, IN `p_description` TEXT, IN `p_created_at` VARCHAR(255), IN `p_last_modified` VARCHAR(255), IN `p_order` INT)   BEGIN
    INSERT INTO `journals` (`id`, `user_id`, `title`, `description`, `created_at`, `last_modified`, `display_order`)
    VALUES (p_id, p_user_id, p_title, p_description, p_created_at, p_last_modified, p_order);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertMood` (IN `p_mood_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_mood_text` VARCHAR(255), IN `p_category` ENUM('GOOD','NEUTRAL','BAD'), IN `p_mood_time` DATETIME)   BEGIN
    INSERT INTO `moods` (`id`, `user_id`, `mood_text`, `category`, `mood_time`)
    VALUES (p_mood_id, p_user_id, p_mood_text, p_category, p_mood_time);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertPage` (IN `p_id` VARCHAR(255), IN `p_title` TEXT, IN `p_file_content` BLOB, IN `p_journal_id` VARCHAR(255), IN `p_created_at` VARCHAR(255), IN `p_last_modified` VARCHAR(255), IN `p_order` INT)   BEGIN
    INSERT INTO `pages` (`id`, `title`, `file_content`, `journal_id`, `created_at`, `last_modified`, `display_order`)
    VALUES (p_id, p_title, p_file_content, p_journal_id, p_created_at, p_last_modified, p_order);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertScheduleCategory` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_name` VARCHAR(255))   BEGIN
    INSERT INTO `schedule_categories` (id, user_id, name) VALUES (p_id, p_user_id, p_name);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertScheduleTask` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_type` ENUM('TASK','EVENT'), IN `p_title` VARCHAR(255), IN `p_description` TEXT, IN `p_start_date` DATE, IN `p_end_date` DATE, IN `p_start_time` TIME, IN `p_end_time` TIME, IN `p_priority` ENUM('LOW','MEDIUM','HIGH'), IN `p_category` VARCHAR(255))   BEGIN
    INSERT INTO `schedule_tasks` (
        `id`, `user_id`, `type`, `title`, `description`, 
        `start_date`, `end_date`, `start_time`, `end_time`, 
        `priority`, `category`, `status`
    )
    VALUES (
        p_id, p_user_id, p_type, p_title, p_description, 
        p_start_date, p_end_date, p_start_time, p_end_time, 
        p_priority, p_category, 'PENDING'
    );
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertTag` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_name` VARCHAR(100))   BEGIN
    INSERT INTO `tags` (`id`, `user_id`, `name`) VALUES (p_id, p_user_id, p_name);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertTransaction` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_description` TEXT, IN `p_amount` DECIMAL(10,2), IN `p_category` VARCHAR(255), IN `p_transaction_date` DATE)   BEGIN
    INSERT INTO `transactions` (id, user_id, description, amount, category, transaction_date)
    VALUES (p_id, p_user_id, p_description, p_amount, p_category, p_transaction_date);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertUser` (IN `p_user_id` VARCHAR(255), IN `p_username` VARCHAR(50), IN `p_first_name` VARCHAR(50), IN `p_last_name` VARCHAR(50), IN `p_email` VARCHAR(100), IN `p_password` VARCHAR(100))   BEGIN
    INSERT INTO `user` (`userID`, `username`, `firstName`, `lastName`, `email`, `password`)
    VALUES (p_user_id, p_username, p_first_name, p_last_name, p_email, p_password);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `InsertUserDefinedMood` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_mood_text` VARCHAR(255), IN `p_category` ENUM('GOOD','NEUTRAL','BAD'))   BEGIN
    INSERT INTO `user_defined_moods` (`id`, `user_id`, `mood_text`, `category`) VALUES (p_id, p_user_id, p_mood_text, p_category);
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `LoginAndGetUserDetails` (IN `p_username` VARCHAR(255), IN `p_password` VARCHAR(255))   BEGIN
    -- First, verify that the user exists with the correct password
    DECLARE user_id_val VARCHAR(255);
    SELECT `userID` INTO user_id_val 
    FROM `user` 
    WHERE `username` = p_username AND `password` = p_password;

    -- If a user was found (user_id_val is not null), update their last login time
    IF user_id_val IS NOT NULL THEN
        UPDATE `user`
        SET `last_login` = NOW()
        WHERE `userID` = user_id_val;
    END IF;

    -- Finally, return the user's details (this will return nothing if the login failed)
    SELECT `userID`, `firstName`, `lastName`, `email`, `last_login`
    FROM `user` 
    WHERE `userID` = user_id_val;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `RemoveTagFromJournal` (IN `p_journal_id` VARCHAR(255), IN `p_tag_id` VARCHAR(255))   BEGIN
    DELETE FROM `journal_tags` WHERE `journal_id` = p_journal_id AND `tag_id` = p_tag_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `RemoveTagFromPage` (IN `p_page_id` VARCHAR(255), IN `p_tag_id` VARCHAR(255))   BEGIN
    DELETE FROM `page_tags` WHERE `page_id` = p_page_id AND `tag_id` = p_tag_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `SearchByTag` (IN `p_user_id` VARCHAR(255), IN `p_tag_name` VARCHAR(100))   BEGIN
    -- This search returns pages that have the specified tag.
    SELECT p.* FROM `pages` p
    JOIN `page_tags` pt ON p.id = pt.page_id
    JOIN `tags` t ON pt.tag_id = t.id
    JOIN `journals` j ON p.journal_id = j.id
    WHERE j.user_id = p_user_id AND t.name LIKE CONCAT('%', p_tag_name, '%');
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `SearchPagesByTitle` (IN `p_user_id` VARCHAR(255), IN `p_search_term` VARCHAR(255))   BEGIN
    SELECT p.*
    FROM `pages` p
    JOIN `journals` j ON p.journal_id = j.id
    WHERE j.user_id = p_user_id AND p.title LIKE CONCAT('%', p_search_term, '%');
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `SetBudgetForPeriod` (IN `p_id` VARCHAR(255), IN `p_user_id` VARCHAR(255), IN `p_period_type` VARCHAR(10), IN `p_start_date` DATE, IN `p_amount` DECIMAL(10,2))   BEGIN
    INSERT INTO `budgets` (id, user_id, period_type, start_date, amount)
    VALUES (p_id, p_user_id, p_period_type, p_start_date, p_amount)
    ON DUPLICATE KEY UPDATE amount = p_amount;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateJournal` (IN `p_id` VARCHAR(255), IN `p_title` TEXT, IN `p_description` TEXT, IN `p_last_modified` VARCHAR(255))   BEGIN
    UPDATE `journals`
    SET
        `title` = p_title,
        `description` = p_description,
        `last_modified` = p_last_modified
    WHERE `id` = p_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateLastLogin` (IN `p_user_id` VARCHAR(255))   BEGIN
    UPDATE `user` SET `last_login` = NOW() WHERE `userID` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdatePage` (IN `p_id` VARCHAR(255), IN `p_title` TEXT, IN `p_file_content` BLOB, IN `p_last_modified` VARCHAR(255))   BEGIN
    UPDATE `pages`
    SET
        `title` = p_title,
        `file_content` = p_file_content,
        `last_modified` = p_last_modified
    WHERE `id` = p_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateScheduleItem` (IN `p_item_id` VARCHAR(255), IN `p_title` VARCHAR(255), IN `p_description` TEXT, IN `p_start_date` DATE, IN `p_end_date` DATE, IN `p_start_time` TIME, IN `p_end_time` TIME, IN `p_priority` ENUM('LOW','MEDIUM','HIGH'), IN `p_category` VARCHAR(255))   BEGIN
    UPDATE `schedule_tasks`
    SET
        `title` = p_title,
        `description` = p_description,
        `start_date` = p_start_date,
        `end_date` = p_end_date,
        `start_time` = p_start_time,
        `end_time` = p_end_time,
        `priority` = p_priority,
        `category` = p_category
    WHERE `id` = p_item_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateScheduleTaskStatus` (IN `p_item_id` VARCHAR(255), IN `p_status` ENUM('PENDING','COMPLETED'))   BEGIN
    UPDATE `schedule_tasks`
    SET `status` = p_status
    WHERE `id` = p_item_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateTransaction` (IN `p_id` VARCHAR(255), IN `p_description` TEXT, IN `p_amount` DECIMAL(10,2), IN `p_category` VARCHAR(255), IN `p_transaction_date` DATE)   BEGIN
    UPDATE `transactions`
    SET 
        `description` = p_description,
        `amount` = p_amount,
        `category` = p_category,
        `transaction_date` = p_transaction_date
    WHERE `id` = p_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateUser` (IN `p_user_id` VARCHAR(255), IN `p_first_name` VARCHAR(50), IN `p_last_name` VARCHAR(50), IN `p_email` VARCHAR(100), IN `p_password` VARCHAR(100))   BEGIN
    UPDATE `user`
    SET
        `firstName` = p_first_name,
        `lastName` = p_last_name,
        `email` = p_email,
        `password` = p_password
    WHERE `userID` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpdateUserProfile` (IN `p_user_id` VARCHAR(255), IN `p_first_name` VARCHAR(50), IN `p_last_name` VARCHAR(50), IN `p_username` VARCHAR(50), IN `p_email` VARCHAR(100), IN `p_password` VARCHAR(100))   BEGIN
    UPDATE `user`
    SET `firstName` = p_first_name, `lastName` = p_last_name, `username` = p_username, `email` = p_email, `password` = p_password
    WHERE `userID` = p_user_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `UpsertHabitLog` (IN `p_habit_id` VARCHAR(255), IN `p_for_date` DATE, IN `p_status` VARCHAR(20))   BEGIN
    INSERT INTO `habit_logs` (`habit_id`, `for_date`, `status`)
    VALUES (p_habit_id, p_for_date, p_status)
    ON DUPLICATE KEY UPDATE `status` = p_status;
END$$

--
-- Functions
--
CREATE DEFINER=`root`@`localhost` FUNCTION `CheckUsernameExists` (`UName` VARCHAR(50)) RETURNS TINYINT(1) DETERMINISTIC READS SQL DATA BEGIN
    DECLARE userCount INT DEFAULT 0;
    SELECT COUNT(*) INTO userCount FROM `user` WHERE `username` = UName;
    IF userCount > 0 THEN
        RETURN 1; 
    ELSE
        RETURN 0;
    END IF;
END$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `budgets`
--

CREATE TABLE `budgets` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `period_type` enum('WEEKLY','MONTHLY','YEARLY') NOT NULL,
  `start_date` date NOT NULL,
  `amount` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `budgets`
--

INSERT INTO `budgets` (`id`, `user_id`, `period_type`, `start_date`, `amount`) VALUES
('BUD_0d6841de', '24002171310075', 'MONTHLY', '2025-08-23', 50000.00),
('BUD_281d0cbd', '24002171310075', 'WEEKLY', '2025-08-23', 5000.00);

-- --------------------------------------------------------

--
-- Table structure for table `categories`
--

CREATE TABLE `categories` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `categories`
--

INSERT INTO `categories` (`id`, `user_id`, `name`) VALUES
('CAT_2285cad2', '24002171310075', 'TEST'),
('CAT_372b0dae', '24002171310075', 'TEST1');

-- --------------------------------------------------------

--
-- Table structure for table `habits`
--

CREATE TABLE `habits` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `category` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `habits`
--

INSERT INTO `habits` (`id`, `user_id`, `name`, `category`) VALUES
('HABIT_5d67d9ca', '24002171310075', 'Exercise', 'General'),
('HABIT_84f665df', '61554213823305', 'study', 'General');

-- --------------------------------------------------------

--
-- Table structure for table `habit_logs`
--

CREATE TABLE `habit_logs` (
  `habit_id` varchar(255) NOT NULL,
  `for_date` date NOT NULL,
  `status` enum('COMPLETED','MISSED','SKIPPED') NOT NULL DEFAULT 'MISSED'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `journals`
--

CREATE TABLE `journals` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `title` text NOT NULL,
  `description` text DEFAULT NULL,
  `created_at` varchar(255) NOT NULL,
  `last_modified` varchar(255) NOT NULL,
  `display_order` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `journals`
--

INSERT INTO `journals` (`id`, `user_id`, `title`, `description`, `created_at`, `last_modified`, `display_order`) VALUES
('JNL_1755893182411_949c72d7', '24002171310075', 'My Journal 1', '', '2025-08-23T01:36:22.5369961', '2025-08-23T03:42:33.5135048', 0);

-- --------------------------------------------------------

--
-- Table structure for table `journal_tags`
--

CREATE TABLE `journal_tags` (
  `journal_id` varchar(255) NOT NULL,
  `tag_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `moods`
--

CREATE TABLE `moods` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `mood_text` varchar(255) NOT NULL,
  `category` enum('GOOD','NEUTRAL','BAD') NOT NULL,
  `mood_time` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `moods`
--

INSERT INTO `moods` (`id`, `user_id`, `mood_text`, `category`, `mood_time`) VALUES
('MOOD_2666ce26', '61554213823305', 'Okay', 'NEUTRAL', '2025-08-23 12:46:53'),
('MOOD_431f4c0f', '61554213823305', 'Okay', 'NEUTRAL', '2025-08-23 12:46:46'),
('MOOD_47b4d479', '24002171310075', 'Ill', 'BAD', '2025-08-23 10:35:22'),
('MOOD_4a7ff18e', '61554213823305', 'Happy', 'GOOD', '2025-08-23 12:46:57'),
('MOOD_61e15225', '24002171310075', 'Happy', 'GOOD', '2025-08-23 01:37:27'),
('MOOD_6e3f2cc1', '24002171310075', 'Tired', 'BAD', '2025-08-23 10:35:16'),
('MOOD_871aec32', '24002171310075', 'Tired', 'BAD', '2025-08-23 09:51:38'),
('MOOD_a545a3d8', '24002171310075', 'Calm', 'GOOD', '2025-08-23 10:35:11'),
('MOOD_a7b414c1', '24002171310075', 'Very very sad', 'GOOD', '2025-08-23 01:37:42'),
('MOOD_ce554b29', '24002171310075', 'Calm', 'GOOD', '2025-08-23 09:51:33'),
('MOOD_ff318eb0', '24002171310075', 'Sad', 'GOOD', '2025-08-23 01:37:32');

-- --------------------------------------------------------

--
-- Table structure for table `pages`
--

CREATE TABLE `pages` (
  `id` varchar(255) NOT NULL,
  `title` text NOT NULL,
  `file_content` blob DEFAULT NULL,
  `journal_id` varchar(255) NOT NULL,
  `created_at` varchar(255) NOT NULL,
  `last_modified` varchar(255) NOT NULL,
  `display_order` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pages`
--

INSERT INTO `pages` (`id`, `title`, `file_content`, `journal_id`, `created_at`, `last_modified`, `display_order`) VALUES
('PG_1755893193912_9340a2d9', '1st Page', 0x3173742050616765207769746820736f6d6520656e74726965732e2e2e0a557064617472696e67206174203420696e206d6f72696e696e67, 'JNL_1755893182411_949c72d7', '2025-08-23T01:36:33.9125209', '2025-08-23T03:42:33.5135048', 0);

-- --------------------------------------------------------

--
-- Table structure for table `page_tags`
--

CREATE TABLE `page_tags` (
  `page_id` varchar(255) NOT NULL,
  `tag_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `schedule_categories`
--

CREATE TABLE `schedule_categories` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `schedule_categories`
--

INSERT INTO `schedule_categories` (`id`, `user_id`, `name`) VALUES
('SCAT_fff47cf5', '24002171310075', 'C1'),
('SCAT_a9d16e97', '24002171310075', 'C2');

-- --------------------------------------------------------

--
-- Table structure for table `schedule_tasks`
--

CREATE TABLE `schedule_tasks` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `type` enum('TASK','EVENT') NOT NULL DEFAULT 'TASK',
  `title` varchar(255) NOT NULL,
  `description` text DEFAULT NULL,
  `start_date` date NOT NULL,
  `end_date` date DEFAULT NULL,
  `start_time` time DEFAULT NULL,
  `end_time` time DEFAULT NULL,
  `priority` enum('LOW','MEDIUM','HIGH') DEFAULT 'MEDIUM',
  `category` varchar(255) DEFAULT NULL,
  `status` enum('PENDING','COMPLETED') NOT NULL DEFAULT 'PENDING'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `schedule_tasks`
--

INSERT INTO `schedule_tasks` (`id`, `user_id`, `type`, `title`, `description`, `start_date`, `end_date`, `start_time`, `end_time`, `priority`, `category`, `status`) VALUES
('SCH_00738ed7', '24002171310075', 'TASK', 'TASK test', '', '2025-08-23', '2025-08-23', '12:00:00', '12:00:00', 'HIGH', 'C1', 'COMPLETED'),
('SCH_201193aa', '24002171310075', 'EVENT', 'Event test', '', '2025-08-23', '2025-08-24', '12:00:00', '13:00:00', 'LOW', 'C2', 'PENDING'),
('SCH_c2abf69c', '24002171310075', 'TASK', 'New Test task', 'this is first task	', '2025-08-26', '2025-08-26', '12:00:00', '12:00:00', 'MEDIUM', 'C1', 'PENDING');

-- --------------------------------------------------------

--
-- Table structure for table `tags`
--

CREATE TABLE `tags` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tags`
--

INSERT INTO `tags` (`id`, `user_id`, `name`) VALUES
('TAG_7f96c250', '24002171310075', 'Test');

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `description` text NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `category` varchar(255) DEFAULT NULL,
  `transaction_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `transactions`
--

INSERT INTO `transactions` (`id`, `user_id`, `description`, `amount`, `category`, `transaction_date`) VALUES
('TXN_64cdc25c', '24002171310075', 'hdf', 665.00, 'TEST1', '2025-08-23'),
('TXN_d6ff1c55', '24002171310075', 'yt', 6456.00, 'TEST', '2025-08-23'),
('TXN_dadbe35f', '24002171310075', '654', 345.00, 'TEST', '2025-08-23');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `userID` varchar(255) NOT NULL,
  `username` varchar(50) NOT NULL,
  `firstName` varchar(50) NOT NULL,
  `lastName` varchar(50) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(100) NOT NULL,
  `last_login` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`userID`, `username`, `firstName`, `lastName`, `email`, `password`, `last_login`) VALUES
('24002171310045', 'Isha_9904', 'Isha', 'Agarwal', 'agarwalisha9904@gmail.com', 'ishh_9904', '2025-08-23 03:38:45'),
('24002171310075', 'Rude_9936', 'Rude', 'Mangukiya', 'rudramangukiya1402@gmail.com', 'rudra_9936', '2025-08-23 12:51:30'),
('61554213823305', 'mehrin1515', 'mehrin', 'shaikh', 'mehrin1515@gmail.com', 'Mehrin@123', '2025-08-23 12:45:27');

-- --------------------------------------------------------

--
-- Table structure for table `user_defined_moods`
--

CREATE TABLE `user_defined_moods` (
  `id` varchar(255) NOT NULL,
  `user_id` varchar(255) NOT NULL,
  `mood_text` varchar(255) NOT NULL,
  `category` enum('GOOD','NEUTRAL','BAD') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_defined_moods`
--

INSERT INTO `user_defined_moods` (`id`, `user_id`, `mood_text`, `category`) VALUES
('UDM_02ed9359', '24002171310045', 'Hangry', 'GOOD'),
('UDM_43d4d61c', '61554213823305', 'Very good', 'GOOD'),
('UDM_6ea124ad', '61554213823305', 'Angry', 'BAD'),
('UDM_88b41012', '24002171310075', 'Excited', 'GOOD'),
('UDM_9a77b85b', '24002171310075', 'Ill', 'BAD');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `budgets`
--
ALTER TABLE `budgets`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_period_budget` (`user_id`,`period_type`,`start_date`);

--
-- Indexes for table `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_category_name` (`user_id`,`name`);

--
-- Indexes for table `habits`
--
ALTER TABLE `habits`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_habit_name` (`user_id`,`name`);

--
-- Indexes for table `habit_logs`
--
ALTER TABLE `habit_logs`
  ADD PRIMARY KEY (`habit_id`,`for_date`);

--
-- Indexes for table `journals`
--
ALTER TABLE `journals`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id_fk` (`user_id`);

--
-- Indexes for table `journal_tags`
--
ALTER TABLE `journal_tags`
  ADD PRIMARY KEY (`journal_id`,`tag_id`),
  ADD KEY `fk_jt_tag` (`tag_id`);

--
-- Indexes for table `moods`
--
ALTER TABLE `moods`
  ADD PRIMARY KEY (`id`),
  ADD KEY `moods_user_idx` (`user_id`);

--
-- Indexes for table `pages`
--
ALTER TABLE `pages`
  ADD PRIMARY KEY (`id`),
  ADD KEY `journal_id_fk` (`journal_id`);

--
-- Indexes for table `page_tags`
--
ALTER TABLE `page_tags`
  ADD PRIMARY KEY (`page_id`,`tag_id`),
  ADD KEY `fk_pt_tag` (`tag_id`);

--
-- Indexes for table `schedule_categories`
--
ALTER TABLE `schedule_categories`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_category_name` (`user_id`,`name`);

--
-- Indexes for table `schedule_tasks`
--
ALTER TABLE `schedule_tasks`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `tags`
--
ALTER TABLE `tags`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_tag_name` (`user_id`,`name`);

--
-- Indexes for table `transactions`
--
ALTER TABLE `transactions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `transactions_user_fk` (`user_id`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`userID`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `user_defined_moods`
--
ALTER TABLE `user_defined_moods`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_udm_user` (`user_id`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `budgets`
--
ALTER TABLE `budgets`
  ADD CONSTRAINT `budgets_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `categories`
--
ALTER TABLE `categories`
  ADD CONSTRAINT `categories_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `habits`
--
ALTER TABLE `habits`
  ADD CONSTRAINT `habits_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `habit_logs`
--
ALTER TABLE `habit_logs`
  ADD CONSTRAINT `habit_logs_habit_fk` FOREIGN KEY (`habit_id`) REFERENCES `habits` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `journals`
--
ALTER TABLE `journals`
  ADD CONSTRAINT `journals_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `journal_tags`
--
ALTER TABLE `journal_tags`
  ADD CONSTRAINT `fk_jt_journal` FOREIGN KEY (`journal_id`) REFERENCES `journals` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_jt_tag` FOREIGN KEY (`tag_id`) REFERENCES `tags` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `moods`
--
ALTER TABLE `moods`
  ADD CONSTRAINT `moods_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `pages`
--
ALTER TABLE `pages`
  ADD CONSTRAINT `pages_journal_fk` FOREIGN KEY (`journal_id`) REFERENCES `journals` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `page_tags`
--
ALTER TABLE `page_tags`
  ADD CONSTRAINT `fk_pt_page` FOREIGN KEY (`page_id`) REFERENCES `pages` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_pt_tag` FOREIGN KEY (`tag_id`) REFERENCES `tags` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `schedule_categories`
--
ALTER TABLE `schedule_categories`
  ADD CONSTRAINT `schedule_categories_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `schedule_tasks`
--
ALTER TABLE `schedule_tasks`
  ADD CONSTRAINT `schedule_tasks_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `tags`
--
ALTER TABLE `tags`
  ADD CONSTRAINT `fk_tags_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE;

--
-- Constraints for table `transactions`
--
ALTER TABLE `transactions`
  ADD CONSTRAINT `transactions_user_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user_defined_moods`
--
ALTER TABLE `user_defined_moods`
  ADD CONSTRAINT `fk_udm_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`userID`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
