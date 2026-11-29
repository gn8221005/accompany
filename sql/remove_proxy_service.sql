-- 只保留陪诊服务：删除代办数据、补充 1 小时服务、移除服务类型字段
-- 按需求不备份，直接执行；执行前请停止旧后端（旧代码仍查询 service_type）。
-- 脚本可重复执行：列存在性、名称存在性均先判断。

SET @has_service_type := (
  SELECT COUNT(*)
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'item'
    AND COLUMN_NAME = 'service_type'
);

-- 1. 删除代办服务（当前为 5 条）
SET @sql := IF(
  @has_service_type > 0,
  'DELETE FROM item WHERE service_type = 1',
  'SELECT 1'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 2. 删除代办服务须知（仍有服务信息引用时保留，避免误删）
DELETE FROM service_reservation_notice
WHERE name = '代办服务须知'
  AND NOT EXISTS (
    SELECT 1 FROM item WHERE item.notice_id = service_reservation_notice.id
  );

-- 3. 文案统一为“协助”，不再出现代办/代取
UPDATE item
SET description = REPLACE(REPLACE(description, '手续代办', '手续协助'), '代办', '协助');

UPDATE item
SET description = REPLACE(REPLACE(description, '报告与药品代取', '报告与药品领取'), '报告代取', '报告领取');

UPDATE service_reservation_notice
SET service_desc = REPLACE(REPLACE(service_desc, '手续代办', '手续协助'), '代办', '协助'),
    service_content = REPLACE(
      REPLACE(
        REPLACE(service_content, '代取、复印病历及诊断证明', '协助复印病历及诊断证明'),
        '代取',
        '领取'
      ),
      '代办',
      '协助'
    );

-- 4. 新增 1 小时陪诊服务
SET @n_standard := (
  SELECT id FROM service_reservation_notice
  WHERE name = '标准陪诊须知' AND deleted = 0
  ORDER BY id LIMIT 1
);

INSERT INTO item (avatar, name, description, notice_id, create_time, update_time, deleted)
SELECT
  'https://amc.ycjdkf.com/2026/11/29/amc20261129_73it2esw.png',
  '1小时陪诊',
  '1小时院内陪同，适合取号、取药、单项检查等短时就医需求。含院内手续协助。',
  @n_standard,
  NOW(),
  NOW(),
  0
WHERE NOT EXISTS (
  SELECT 1 FROM item WHERE name = '1小时陪诊' AND deleted = 0
);

-- 5. 删除服务类型字段
SET @sql := IF(
  @has_service_type > 0,
  'ALTER TABLE `item` DROP COLUMN `service_type`',
  'SELECT 1'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
