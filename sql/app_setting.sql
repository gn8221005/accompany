-- 轮播图、建议反馈、隐私政策表结构
-- 在目标库执行；脚本可重复执行，不包含数据清理语句。

CREATE TABLE IF NOT EXISTS `banner` (
  `title` varchar(255) DEFAULT NULL COMMENT '标题',
  `image_url` varchar(512) DEFAULT NULL COMMENT '图片地址',
  `link_url` varchar(512) DEFAULT NULL COMMENT '链接地址',
  `belong_to` tinyint DEFAULT NULL COMMENT '1:用户端，2:陪诊端',
  `sort_order` int DEFAULT '0' COMMENT '排序，默认0',
  `status` tinyint DEFAULT '1' COMMENT '状态：0：禁用，1：启用',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `deleted` tinyint DEFAULT '0' COMMENT '逻辑删除：0：否，1：是',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_auto_enable` tinyint DEFAULT '0' COMMENT '是否希望自启用（0：是 1：否）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC COMMENT='banner';

CREATE TABLE IF NOT EXISTS `feedback` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `type` tinyint DEFAULT NULL COMMENT '建议类型：1. 功能建议 2.问题反馈 3.服务投诉 4.其它',
  `contact_number` varchar(255) DEFAULT NULL COMMENT '联系号码（手机号或者微信号）',
  `content` text COMMENT '建议内容',
  `feedback_images` json DEFAULT NULL COMMENT '反馈图片',
  `deleted` tinyint DEFAULT '0' COMMENT '逻辑删除：0：否，1：是',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;

CREATE TABLE IF NOT EXISTS `privacy_policy` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `title` varchar(255) DEFAULT NULL COMMENT '标题',
  `content` longtext COMMENT '内容',
  `belong_to` tinyint DEFAULT NULL COMMENT '所属端（1:用户端，2:陪诊端)',
  `protocol_type` tinyint DEFAULT NULL COMMENT '所属协议（1:用户协议 2:隐私协议）',
  `deleted` tinyint DEFAULT '0' COMMENT '逻辑删除：0：否，1：是',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 ROW_FORMAT=DYNAMIC;
