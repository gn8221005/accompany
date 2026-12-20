-- 科室模块及陪诊师位置/科室字段变更脚本
-- 说明：仅保留主键，暂不额外添加普通索引。执行前请核对目标库。

-- 1. 平台标准科室表（平台级基础数据，不做部门隔离）
CREATE TABLE IF NOT EXISTS `department` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '科室名称',
  `category` tinyint NOT NULL DEFAULT '1' COMMENT '科室大类：1内科，2外科，3妇产科，4儿科，5五官科，6皮肤与医美，7肿瘤科，8精神心理科，9中医与康复，10其他临床与检查',
  `sort_num` int NOT NULL DEFAULT '0' COMMENT '排序号（升序）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除：0否，1是',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='标准科室表';

-- 2. 医院-科室关联表
CREATE TABLE IF NOT EXISTS `hospital_department` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `hospital_id` bigint NOT NULL COMMENT '医院ID',
  `department_id` bigint NOT NULL COMMENT '科室ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除：0否，1是',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='医院-科室关联表';

-- 3. 陪诊师熟悉科室关联表（按医院+科室三元关联）
CREATE TABLE IF NOT EXISTS `accompany_familiar_department` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `accompanying_medical_attendant_id` bigint NOT NULL COMMENT '陪诊师ID',
  `hospital_id` bigint NOT NULL COMMENT '医院ID',
  `department_id` bigint NOT NULL COMMENT '科室ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除：0否，1是',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='陪诊师熟悉科室关联表';

-- 4. 修复既有两张关联表（补充主键自增与逻辑删除列，兼容全局逻辑删除配置）
ALTER TABLE `accompany_familiar_hospital`
  MODIFY COLUMN `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  MODIFY COLUMN `accompanying_medical_attendant_id` bigint NOT NULL COMMENT '陪诊师id',
  MODIFY COLUMN `hospital_id` bigint NOT NULL COMMENT '医院id',
  ADD COLUMN `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除：0否，1是' AFTER `update_time`;

ALTER TABLE `accompany_service_city`
  MODIFY COLUMN `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  MODIFY COLUMN `accompanying_medical_attendant_id` bigint NOT NULL COMMENT '陪诊师id',
  MODIFY COLUMN `service_city_id` bigint NOT NULL COMMENT '服务城市id',
  ADD COLUMN `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除：0否，1是' AFTER `update_time`;

-- 5. 陪诊师申请表补充常驻位置（区县/详细地址/经纬度）及熟悉科室JSON
ALTER TABLE `apply_accompanying_medical_attendant`
  ADD COLUMN `home_district_id` bigint DEFAULT NULL COMMENT '常驻所在区域(区/县)ID' AFTER `home_city_id`,
  ADD COLUMN `home_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '所在具体位置详细地址' AFTER `home_district_id`,
  ADD COLUMN `home_longitude` decimal(10,6) DEFAULT NULL COMMENT '常驻位置经度' AFTER `home_address`,
  ADD COLUMN `home_latitude` decimal(10,6) DEFAULT NULL COMMENT '常驻位置纬度' AFTER `home_longitude`,
  ADD COLUMN `familiar_department_id` json DEFAULT NULL COMMENT '熟悉的科室列表（按医院分组JSON）' AFTER `familiar_hospital_id`;

-- 6. 陪诊师主表补充常驻位置（区县/详细地址/经纬度）
ALTER TABLE `accompanying_medical_attendant`
  ADD COLUMN `home_district_id` bigint DEFAULT NULL COMMENT '常驻所在区域(区/县)ID' AFTER `home_city_id`,
  ADD COLUMN `home_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '所在具体位置详细地址' AFTER `home_district_id`,
  ADD COLUMN `home_longitude` decimal(10,6) DEFAULT NULL COMMENT '常驻位置经度' AFTER `home_address`,
  ADD COLUMN `home_latitude` decimal(10,6) DEFAULT NULL COMMENT '常驻位置纬度' AFTER `home_longitude`;

-- 7. 预约表补充就诊科室ID与名称快照
ALTER TABLE `appointment`
  ADD COLUMN `department_id` bigint DEFAULT NULL COMMENT '就诊科室ID' AFTER `hospital_item_id`,
  ADD COLUMN `department_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '就诊科室名称快照' AFTER `department_id`;
