-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例评价', '3', '1', 'review', 'system/review/index', 1, 0, 'C', '0', '0', 'system:review:list', '#', 'admin', sysdate(), '', null, '实例评价菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例评价查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:review:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例评价新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:review:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例评价修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:review:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例评价删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:review:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('实例评价导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:review:export',       '#', 'admin', sysdate(), '', null, '');