-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('用户收藏记录', '3', '1', 'favorite', 'system/favorite/index', 1, 0, 'C', '0', '0', 'system:favorite:list', '#', 'admin', sysdate(), '', null, '用户收藏记录菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('用户收藏记录查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:favorite:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('用户收藏记录新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:favorite:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('用户收藏记录修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:favorite:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('用户收藏记录删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:favorite:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('用户收藏记录导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:favorite:export',       '#', 'admin', sysdate(), '', null, '');