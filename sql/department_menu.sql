-- 医院管理目录升级 + 医院列表 / 科室管理子菜单 + 科室按钮权限与角色授权
-- 脚本可重复执行：将原 2010“医院管理”C 菜单升级为 M 目录，下挂“医院列表”与“科室管理”。
-- 权限说明：
--   医院列表：业务接口走 @DataScope，不做按钮权限。
--   科室管理：平台级基础目录，使用若依按钮级权限 department:list/query/add/edit/remove。
--   角色授权：平台运营（role_id=2）拥有全部权限；城市运营（role_id=119）拥有医院列表、科室管理与查询权限；
--             超级管理员 *:*:* 自动拥有全部权限。

START TRANSACTION;

-- 1. 原“医院管理”C 菜单（2010）升级为 M 目录
UPDATE sys_menu
SET menu_name = '医院管理',
    parent_id = 0,
    order_num = 1,
    path = 'hospital',
    component = NULL,
    query = '',
    route_name = '',
    is_frame = 1,
    is_cache = 0,
    menu_type = 'M',
    visible = '0',
    status = '0',
    perms = '',
    icon = 'hospital',
    remark = '医院管理目录'
WHERE menu_id = 2010;

-- 2. 医院列表子菜单
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '医院列表', 2010, 1, 'list', 'hospital/index', '', '',
  1, 0, 'C', '0', '0', 'hospital:list', 'hospital', 'admin', sysdate(), '医院列表菜单'
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE parent_id = 2010 AND path = 'list' AND menu_type = 'C'
);

SET @hospital_list_menu_id = (
  SELECT menu_id FROM sys_menu WHERE parent_id = 2010 AND path = 'list' AND menu_type = 'C' LIMIT 1
);

UPDATE sys_menu
SET menu_name = '医院列表',
    parent_id = 2010,
    order_num = 1,
    path = 'list',
    component = 'hospital/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'hospital:list',
    icon = 'hospital'
WHERE menu_id = @hospital_list_menu_id;

-- 3. 科室管理子菜单
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '科室管理', 2010, 2, 'department', 'department/index', '', '',
  1, 0, 'C', '0', '0', 'department:list', 'tree-table', 'admin', sysdate(), '科室管理菜单'
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE parent_id = 2010 AND path = 'department' AND menu_type = 'C'
);

SET @department_menu_id = (
  SELECT menu_id FROM sys_menu WHERE parent_id = 2010 AND path = 'department' AND menu_type = 'C' LIMIT 1
);

UPDATE sys_menu
SET menu_name = '科室管理',
    parent_id = 2010,
    order_num = 2,
    path = 'department',
    component = 'department/index',
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'department:list',
    icon = 'tree-table'
WHERE menu_id = @department_menu_id;

-- 4. 科室管理按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '科室查询', @department_menu_id, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'department:query', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'department:query' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '科室新增', @department_menu_id, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'department:add', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'department:add' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '科室修改', @department_menu_id, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'department:edit', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'department:edit' AND menu_type = 'F');

INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, route_name,
  is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
SELECT '科室删除', @department_menu_id, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'department:remove', '#', 'admin', sysdate(), ''
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'department:remove' AND menu_type = 'F');

-- 5. 角色授权：平台运营（role_id=2）全部权限
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 2, m.menu_id
FROM sys_menu m
WHERE (
    m.menu_id = 2010
    OR m.parent_id = 2010
    OR m.parent_id = @department_menu_id
  )
  AND NOT EXISTS (
    SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 2 AND rm.menu_id = m.menu_id
  );

-- 6. 角色授权：城市运营（role_id=119）目录 + 医院列表 + 科室管理 + 科室查询
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 119, m.menu_id
FROM sys_menu m
WHERE (
    m.menu_id = 2010
    OR m.parent_id = 2010
    OR (m.menu_type = 'F' AND m.perms = 'department:query')
  )
  AND NOT EXISTS (
    SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 119 AND rm.menu_id = m.menu_id
  );

COMMIT;
