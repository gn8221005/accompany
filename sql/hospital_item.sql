-- 医院服务项目关联表：每个医院支持的服务项目及价格
-- 价格单位：分；有效行存在表示医院支持该服务。
-- 在目标库执行；脚本可重复执行，不包含任何数据清理语句。

CREATE TABLE IF NOT EXISTS `hospital_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `hospital_id` bigint DEFAULT NULL COMMENT '医院ID',
  `item_id` bigint DEFAULT NULL COMMENT '服务项目ID',
  `price` int DEFAULT NULL COMMENT '价格，单位：分',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT '0' COMMENT '逻辑删除：0：否，1：是',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hospital_item_hospital_deleted` (`hospital_id`, `deleted`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='医院-项目';

-- 已存在的表补索引；索引已存在则跳过。
SET @idx_exists := (
  SELECT COUNT(*)
  FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'hospital_item'
    AND index_name = 'idx_hospital_item_hospital_deleted'
);
SET @idx_sql := IF(@idx_exists = 0,
  'ALTER TABLE `hospital_item` ADD INDEX `idx_hospital_item_hospital_deleted` (`hospital_id`, `deleted`)',
  'SELECT 1');
PREPARE idx_stmt FROM @idx_sql;
EXECUTE idx_stmt;
DEALLOCATE PREPARE idx_stmt;
