-- 服务信息/预订须知：精简描述并用创建时间控制展示顺序
-- 顺序：1小时、2小时、半天、全天，按 create_time 倒序实现
-- 不保留 sort_num 字段；可重复执行。

SET @has_item_sort := (
  SELECT COUNT(*) FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'item' AND COLUMN_NAME = 'sort_num'
);
SET @sql := IF(
  @has_item_sort > 0,
  'ALTER TABLE `item` DROP COLUMN `sort_num`',
  'SELECT 1'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @has_notice_sort := (
  SELECT COUNT(*) FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'service_reservation_notice' AND COLUMN_NAME = 'sort_num'
);
SET @sql := IF(
  @has_notice_sort > 0,
  'ALTER TABLE `service_reservation_notice` DROP COLUMN `sort_num`',
  'SELECT 1'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

UPDATE item SET description = '1小时院内陪同，适合取号、取药等短时就医。',
                create_time = '2026-11-29 11:10:00'
WHERE name = '1小时陪诊' AND deleted = 0;

UPDATE item SET description = '2小时院内陪同，适合复诊、单项检查等短时就医。',
                create_time = '2026-11-29 11:00:00'
WHERE name = '2小时陪诊' AND deleted = 0;

UPDATE item SET description = '4小时院内陪同，适合初诊、多项检查等半天就医。',
                create_time = '2026-11-29 10:50:00'
WHERE name = '半天陪诊' AND deleted = 0;

UPDATE item SET description = '8小时院内陪同，适合手术日、多科室等全天就医。',
                create_time = '2026-11-29 10:40:00'
WHERE name = '全天陪诊' AND deleted = 0;

UPDATE service_reservation_notice SET create_time = '2026-11-29 11:10:00'
WHERE name = '1小时陪诊须知' AND deleted = 0;

UPDATE service_reservation_notice SET create_time = '2026-11-29 11:00:00'
WHERE name = '2小时陪诊须知' AND deleted = 0;

UPDATE service_reservation_notice SET create_time = '2026-11-29 10:50:00'
WHERE name = '半天陪诊须知' AND deleted = 0;

UPDATE service_reservation_notice SET create_time = '2026-11-29 10:40:00'
WHERE name = '全天陪诊须知' AND deleted = 0;
