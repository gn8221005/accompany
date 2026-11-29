-- 预订须知：名称、Markdown 列、服务信息关联列
-- 执行前请核对目标库；本脚本为一次性表结构变更。
-- 预订须知独立维护，服务信息通过 item.notice_id 选择一条须知。

START TRANSACTION;

ALTER TABLE `service_reservation_notice`
  ADD COLUMN `name` VARCHAR(100) NOT NULL COMMENT '预订须知名称' AFTER `id`,
  MODIFY COLUMN `service_desc` TEXT NULL COMMENT '服务说明（Markdown）',
  MODIFY COLUMN `service_content` TEXT NULL COMMENT '服务内容（Markdown）',
  MODIFY COLUMN `accept_order_time` VARCHAR(255) NULL COMMENT '接单时间说明',
  MODIFY COLUMN `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  DROP COLUMN `item_id`;

ALTER TABLE `item`
  ADD COLUMN `notice_id` BIGINT NULL COMMENT '预订须知ID' AFTER `description`,
  ADD KEY `idx_item_notice_id` (`notice_id`);

COMMIT;
