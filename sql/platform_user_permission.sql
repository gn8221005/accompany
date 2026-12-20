-- 平台用户管理按钮权限：仅平台运营可写，其他角色只读
-- 可重复执行

INSERT IGNORE INTO sys_menu
(menu_id, menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type,
 visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES
(2046, '平台用户修改', 2014, 1, '', '', '', 1, 0, 'F', 0, 0, 'platformUser:edit', '#', 'admin', NOW(), '', NULL, ''),
(2047, '平台用户删除', 2014, 2, '', '', '', 1, 0, 'F', 0, 0, 'platformUser:remove', '#', 'admin', NOW(), '', NULL, '');

-- 平台运营人员拥有平台用户写权限
INSERT IGNORE INTO sys_role_menu (role_id, menu_id) VALUES (2, 2046), (2, 2047);

-- 城市运营人员增加提现管理菜单，保证陪诊师管理分组完整可见
INSERT IGNORE INTO sys_role_menu (role_id, menu_id) VALUES (119, 2017);
