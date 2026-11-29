-- 项目管理菜单：目录 + 服务信息/预订须知两个子菜单 + 按钮权限
-- 管理端这两块是平台级配置，使用若依按钮级权限（item:* / bookingNotice:*）。
-- 脚本可重复执行：只更新/补齐 sys_menu 与 sys_role_menu，不修改表结构。
-- 授权：平台运营（role_id=2）全部权限；城市运营（role_id=119）子菜单 + 查询；
--       超级管理员 *:*:* 自动拥有全部权限；其他角色在角色管理中手动分配。

START TRANSACTION;

-- 1. 原“项目管理”C 菜单改为 M 目录
UPDATE sys_menu
SET menu_name = '项目管理',
    parent_id = 0,
    order_num = 2,
    path = 'project',
    component = NULL,
    query = '',
    route_name = '',
    is_frame = 1,
    is_cache = 0,
    menu_type = 'M',
    visible = '0',
    status = '0',
    perms = '',
    icon = 'list',
    remark = '项目管理目录'
WHERE menu_id = 2011;

-- 2. 服务信息子菜单
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '服务信息', 2011, 1, 'item', 'item/index', '', '',
  1, 0, 'C', '0', '0', 'item:list', 'item', 'admin', sysdate(), '服务信息菜单'
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE parent_id = 2011 AND path = 'item' AND menu_type = 'C'
);

SET @item_menu_id = (
  SELECT menu_id FROM sys_menu WHERE parent_id = 2011 AND path = 'item' AND menu_type = 'C' LIMIT 1
);

UPDATE sys_menu
SET menu_name = '服务信息',
    parent_id = 2011,
    order_num = 1,
    path = 'item',
    component = 'item/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'item:list',
    icon = 'item'
WHERE menu_id = @item_menu_id;

-- 3. 预订须知子菜单
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '预订须知', 2011, 2, 'booking-notice', 'booking-notice/index', '', '',
  1, 0, 'C', '0', '0', 'bookingNotice:list', 'documentation', 'admin', sysdate(), '预订须知菜单'
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE parent_id = 2011 AND path = 'booking-notice' AND menu_type = 'C'
);

SET @booking_notice_menu_id = (
  SELECT menu_id FROM sys_menu WHERE parent_id = 2011 AND path = 'booking-notice' AND menu_type = 'C' LIMIT 1
);

UPDATE sys_menu
SET menu_name = '预订须知',
    parent_id = 2011,
    order_num = 2,
    path = 'booking-notice',
    component = 'booking-notice/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'bookingNotice:list',
    icon = 'documentation'
WHERE menu_id = @booking_notice_menu_id;

-- 4. 服务信息按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '服务信息查询', @item_menu_id, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'item:query', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'item:query' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '服务信息新增', @item_menu_id, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'item:add', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'item:add' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '服务信息修改', @item_menu_id, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'item:edit', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'item:edit' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '服务信息删除', @item_menu_id, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'item:remove', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'item:remove' AND menu_type = 'F');

-- 5. 预订须知按钮
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '预订须知查询', @booking_notice_menu_id, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'bookingNotice:query', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'bookingNotice:query' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '预订须知新增', @booking_notice_menu_id, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'bookingNotice:add', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'bookingNotice:add' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '预订须知修改', @booking_notice_menu_id, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'bookingNotice:edit', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'bookingNotice:edit' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '预订须知删除', @booking_notice_menu_id, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'bookingNotice:remove', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'bookingNotice:remove' AND menu_type = 'F');

-- 6. 角色授权：平台运营（role_id=2）全部权限
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 2, m.menu_id
FROM sys_menu m
WHERE (
    m.menu_id = 2011
    OR m.parent_id = 2011
    OR m.parent_id IN (SELECT menu_id FROM sys_menu WHERE parent_id = 2011)
  )
  AND NOT EXISTS (
    SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 2 AND rm.menu_id = m.menu_id
  );

-- 7. 角色授权：城市运营（role_id=119）子菜单 + 查询
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 119, m.menu_id
FROM sys_menu m
WHERE (
    m.menu_id = 2011
    OR m.parent_id = 2011
    OR (m.menu_type = 'F' AND m.perms IN ('item:query', 'bookingNotice:query'))
  )
  AND NOT EXISTS (
    SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 119 AND rm.menu_id = m.menu_id
  );

COMMIT;
