-- 区域管理、反馈建议管理移动到应用设置管理下
-- 可重复执行

UPDATE sys_menu
SET parent_id = 2021,
    order_num = 2
WHERE menu_id = 2035;

UPDATE sys_menu
SET parent_id = 2021,
    order_num = 3
WHERE menu_id = 2024;

-- 区域管理原来未授权给平台运营，移动到应用设置后补授权
INSERT IGNORE INTO sys_role_menu (role_id, menu_id) VALUES (2, 2035);
