-- 医院管理菜单
-- 只维护顶级 C 菜单；医院业务接口只使用 @DataScope 数据权限，不再配置按钮权限。
-- 只修改 sys_menu 数据，不修改表结构，不自动分配角色权限。
-- 执行前请核对实际库；管理员角色靠 *:*:* 可见，其他角色需在角色管理中分配菜单。

START TRANSACTION;

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '医院管理', 0, 1, 'hospital', 'hospital/index', '', 'Hospital',
  1, 0, 'C', '0', '0', 'hospital:list', 'hospital', 'admin', sysdate(), '医院管理菜单'
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE path = 'hospital' AND menu_type = 'C');

SET @hospital_menu_id = (SELECT menu_id FROM sys_menu WHERE path = 'hospital' AND menu_type = 'C' LIMIT 1);

UPDATE sys_menu
SET parent_id = 0,
    order_num = 1,
    component = 'hospital/index',
    route_name = 'Hospital',
    perms = 'hospital:list',
    icon = 'hospital',
    visible = '0',
    status = '0'
WHERE menu_id = @hospital_menu_id;

COMMIT;
