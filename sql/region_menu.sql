-- 地区管理菜单（顶级，与医院管理/项目管理同级）
-- 只修改 sys_menu 数据，不修改表结构，不自动分配角色权限。
-- 执行前请核对实际库；管理员角色靠 *:*:* 可见，其他角色需在角色管理中勾选。

START TRANSACTION;

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '地区管理', 0, 7, 'region', 'region/index', '', 'Region',
  1, 0, 'C', '0', '0', 'region:list', 'tree', 'admin', sysdate(), '地区管理菜单'
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE path = 'region' AND menu_type = 'C');

SET @region_menu_id = (SELECT menu_id FROM sys_menu WHERE path = 'region' AND menu_type = 'C' LIMIT 1);

UPDATE sys_menu
SET parent_id = 0,
    order_num = 7,
    component = 'region/index',
    route_name = 'Region',
    perms = 'region:list',
    icon = 'tree',
    visible = '0',
    status = '0'
WHERE menu_id = @region_menu_id;

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '地区查询', @region_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'region:query', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'region:query' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '地区新增', @region_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'region:add', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'region:add' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '地区修改', @region_menu_id, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'region:edit', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'region:edit' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '地区删除', @region_menu_id, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'region:remove', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'region:remove' AND menu_type = 'F');

COMMIT;
