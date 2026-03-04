-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例信息', '3', '1', 'instance', 'system/instance/index', 1, 0, 'C', '0', '0', 'system:instance:list', '#', 'admin', sysdate(), '', null, '实例信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:instance:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:instance:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:instance:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:instance:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:instance:export',       '#', 'admin', sysdate(), '', null, '');