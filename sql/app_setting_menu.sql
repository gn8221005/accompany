-- 轮播图管理、隐私政策管理、建议反馈管理菜单与角色授权
-- 可重复执行；只维护 sys_menu / sys_role_menu 数据，不修改表结构。
-- 平台运营（role_id=2）拥有三个菜单；城市运营（role_id=119）只拥有建议反馈管理。

START TRANSACTION;

-- 1. 应用设置目录
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT 2021, '应用设置管理', 0, 4, 'appSetting', NULL, '', '',
  1, 0, 'M', '0', '0', '', 'app-setting', 'admin', sysdate(), '应用设置目录'
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE menu_id = 2021);

UPDATE sys_menu
SET menu_name = '应用设置管理',
    parent_id = 0,
    order_num = 4,
    path = 'appSetting',
    component = NULL,
    menu_type = 'M',
    visible = '0',
    status = '0',
    perms = '',
    icon = 'app-setting'
WHERE menu_id = 2021;

-- 2. 轮播图管理
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT 2009, '轮播图管理', 2021, 1, 'banner', 'appSetting/banner/index', '', '',
  1, 0, 'C', '0', '0', 'appSetting:banner:list', 'banner', 'admin', sysdate(), '轮播图管理菜单'
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE menu_id = 2009);

UPDATE sys_menu
SET menu_name = '轮播图管理',
    parent_id = 2021,
    order_num = 1,
    path = 'banner',
    component = 'appSetting/banner/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'appSetting:banner:list',
    icon = 'banner'
WHERE menu_id = 2009;

-- 3. 隐私政策管理
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT 2022, '隐私政策管理', 2021, 2, 'privacyPolicy', 'appSetting/privacyPolicy/index', '', '',
  1, 0, 'C', '0', '0', 'appSetting:privacyPolicy:list', 'privacy_policy', 'admin', sysdate(), '隐私政策管理菜单'
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE menu_id = 2022);

UPDATE sys_menu
SET menu_name = '隐私政策管理',
    parent_id = 2021,
    order_num = 2,
    path = 'privacyPolicy',
    component = 'appSetting/privacyPolicy/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'appSetting:privacyPolicy:list',
    icon = 'privacy_policy'
WHERE menu_id = 2022;

-- 4. 建议反馈管理
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT 2024, '建议反馈管理', 0, 4, 'feedback', 'feedback/index', '', '',
  1, 0, 'C', '0', '0', 'feedback:list', 'feedback', 'admin', sysdate(), '建议反馈管理菜单'
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE menu_id = 2024);

UPDATE sys_menu
SET menu_name = '建议反馈管理',
    parent_id = 0,
    order_num = 4,
    path = 'feedback',
    component = 'feedback/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'feedback:list',
    icon = 'feedback'
WHERE menu_id = 2024;

-- 5. 平台运营：三个菜单
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 2, m.menu_id
FROM sys_menu m
WHERE m.menu_id IN (2021, 2009, 2022, 2024)
  AND EXISTS (SELECT 1 FROM sys_role r WHERE r.role_id = 2)
  AND NOT EXISTS (SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 2 AND rm.menu_id = m.menu_id);

-- 6. 城市运营：建议反馈管理
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 119, 2024
WHERE EXISTS (SELECT 1 FROM sys_role r WHERE r.role_id = 119)
  AND NOT EXISTS (SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 119 AND rm.menu_id = 2024);

COMMIT;
