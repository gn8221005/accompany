-- 预订须知逻辑删除
-- service_reservation_notice 增加 deleted，删除改为逻辑删除。
-- 脚本可重复执行：列已存在时跳过 ALTER。

SET @column_exists = (
  SELECT COUNT(*)
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'service_reservation_notice'
    AND COLUMN_NAME = 'deleted'
);

SET @ddl = IF(
  @column_exists = 0,
  'ALTER TABLE `service_reservation_notice` ADD COLUMN `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT ''逻辑删除：0否 1是'' AFTER `update_time`',
  'SELECT 1'
);

PREPARE stmt FROM @ddl;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
