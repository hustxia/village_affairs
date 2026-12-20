-- ============================================================
-- 代码生成器产出的菜单注册 SQL（三级结构：系统 → 业务域 → 页面）
-- 目标工程需存在 sys_menu / sys_role_menu（字段：parent_id,name,path,component,perms,type,sort,status,deleted）
-- 生成时间：2026-12-20 11:23:19
-- 父菜单 ID：0    授权角色 ID：1
-- ============================================================

START TRANSACTION;

-- 【一级】智慧村务管理系统
SET @dir_sys_village_affairs = (SELECT id FROM sys_menu WHERE parent_id = 0 AND name = '智慧村务管理系统' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT 0, '智慧村务管理系统', '/village_affairs', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_sys_village_affairs IS NULL;
SET @dir_sys_village_affairs = COALESCE(@dir_sys_village_affairs, LAST_INSERT_ID());

-- 【二级】其他
SET @dir_grp_other = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '其他' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '其他', '/village_affairs/other', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_other IS NULL;
SET @dir_grp_other = COALESCE(@dir_grp_other, LAST_INSERT_ID());

-- 【二级】户政服务
SET @dir_grp_hzfw = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '户政服务' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '户政服务', '/village_affairs/hzfw', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_hzfw IS NULL;
SET @dir_grp_hzfw = COALESCE(@dir_grp_hzfw, LAST_INSERT_ID());

-- 【二级】系统管理
SET @dir_grp_system = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '系统管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '系统管理', '/village_affairs/system', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_system IS NULL;
SET @dir_grp_system = COALESCE(@dir_grp_system, LAST_INSERT_ID());

-- 【二级】计费管理
SET @dir_grp_charge = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '计费管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '计费管理', '/village_affairs/charge', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_charge IS NULL;
SET @dir_grp_charge = COALESCE(@dir_grp_charge, LAST_INSERT_ID());

-- 【二级】案件管理
SET @dir_grp_ajgl = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '案件管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '案件管理', '/village_affairs/ajgl', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_ajgl IS NULL;
SET @dir_grp_ajgl = COALESCE(@dir_grp_ajgl, LAST_INSERT_ID());

-- 【二级】库存管理
SET @dir_grp_stock = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '库存管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '库存管理', '/village_affairs/stock', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_stock IS NULL;
SET @dir_grp_stock = COALESCE(@dir_grp_stock, LAST_INSERT_ID());

-- 【二级】流程管理
SET @dir_grp_flow = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '流程管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '流程管理', '/village_affairs/flow', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_flow IS NULL;
SET @dir_grp_flow = COALESCE(@dir_grp_flow, LAST_INSERT_ID());

-- 【二级】调度作业
SET @dir_grp_dispatch = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_village_affairs AND name = '调度作业' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_village_affairs, '调度作业', '/village_affairs/dispatch', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_dispatch IS NULL;
SET @dir_grp_dispatch = COALESCE(@dir_grp_dispatch, LAST_INSERT_ID());

-- ===== 三级：页面 =====
-- 智慧村务管理系统 / 其他 / 村组区划（village_area）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村组区划', '/village_affairs/other/village_area/list', 'village_area/index', 'village_affairs_village_area:list', 2, 1, 1, 0);
SET @menu_village_area = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_area, '新增', NULL, NULL, 'village_affairs_village_area:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_area, '修改', NULL, NULL, 'village_affairs_village_area:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_area, '删除', NULL, NULL, 'village_affairs_village_area:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_area, 0);

-- 智慧村务管理系统 / 户政服务 / 户籍户档案（village_household）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_hzfw, '户籍户档案', '/village_affairs/hzfw/village_household/list', 'village_household/index', 'village_affairs_village_household:list', 2, 1, 1, 0);
SET @menu_village_household = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_household, '新增', NULL, NULL, 'village_affairs_village_household:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_household, '修改', NULL, NULL, 'village_affairs_village_household:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_household, '删除', NULL, NULL, 'village_affairs_village_household:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_household, 0);

-- 智慧村务管理系统 / 其他 / 村民人口档案（village_resident）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村民人口档案', '/village_affairs/other/village_resident/list', 'village_resident/index', 'village_affairs_village_resident:list', 2, 1, 1, 0);
SET @menu_village_resident = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resident, '新增', NULL, NULL, 'village_affairs_village_resident:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resident, '修改', NULL, NULL, 'village_affairs_village_resident:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resident, '删除', NULL, NULL, 'village_affairs_village_resident:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_resident, 0);

-- 智慧村务管理系统 / 其他 / 家庭成员关系（village_resident_relation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '家庭成员关系', '/village_affairs/other/village_resident_relation/list', 'village_resident_relation/index', 'village_affairs_village_resident_relation:list', 2, 1, 1, 0);
SET @menu_village_resident_relation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resident_relation, '新增', NULL, NULL, 'village_affairs_village_resident_relation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resident_relation, '修改', NULL, NULL, 'village_affairs_village_resident_relation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resident_relation, '删除', NULL, NULL, 'village_affairs_village_resident_relation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_resident_relation, 0);

-- 智慧村务管理系统 / 其他 / 人口变动记录（village_population_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '人口变动记录', '/village_affairs/other/village_population_change/list', 'village_population_change/index', 'village_affairs_village_population_change:list', 2, 1, 1, 0);
SET @menu_village_population_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_population_change, '新增', NULL, NULL, 'village_affairs_village_population_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_population_change, '修改', NULL, NULL, 'village_affairs_village_population_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_population_change, '删除', NULL, NULL, 'village_affairs_village_population_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_population_change, 0);

-- 智慧村务管理系统 / 其他 / 特殊群体台账（village_special_group）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '特殊群体台账', '/village_affairs/other/village_special_group/list', 'village_special_group/index', 'village_affairs_village_special_group:list', 2, 1, 1, 0);
SET @menu_village_special_group = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_special_group, '新增', NULL, NULL, 'village_affairs_village_special_group:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_special_group, '修改', NULL, NULL, 'village_affairs_village_special_group:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_special_group, '删除', NULL, NULL, 'village_affairs_village_special_group:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_special_group, 0);

-- 智慧村务管理系统 / 其他 / 村集体经营主体（village_enterprise）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村集体经营主体', '/village_affairs/other/village_enterprise/list', 'village_enterprise/index', 'village_affairs_village_enterprise:list', 2, 1, 1, 0);
SET @menu_village_enterprise = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_enterprise, '新增', NULL, NULL, 'village_affairs_village_enterprise:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_enterprise, '修改', NULL, NULL, 'village_affairs_village_enterprise:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_enterprise, '删除', NULL, NULL, 'village_affairs_village_enterprise:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_enterprise, 0);

-- 智慧村务管理系统 / 其他 / 农村房屋台账（village_house）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '农村房屋台账', '/village_affairs/other/village_house/list', 'village_house/index', 'village_affairs_village_house:list', 2, 1, 1, 0);
SET @menu_village_house = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_house, '新增', NULL, NULL, 'village_affairs_village_house:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_house, '修改', NULL, NULL, 'village_affairs_village_house:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_house, '删除', NULL, NULL, 'village_affairs_village_house:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_house, 0);

-- 智慧村务管理系统 / 其他 / 土地确权地块（village_land_parcel）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '土地确权地块', '/village_affairs/other/village_land_parcel/list', 'village_land_parcel/index', 'village_affairs_village_land_parcel:list', 2, 1, 1, 0);
SET @menu_village_land_parcel = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_parcel, '新增', NULL, NULL, 'village_affairs_village_land_parcel:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_parcel, '修改', NULL, NULL, 'village_affairs_village_land_parcel:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_parcel, '删除', NULL, NULL, 'village_affairs_village_land_parcel:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_land_parcel, 0);

-- 智慧村务管理系统 / 其他 / 土地承包合同（village_land_contract）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '土地承包合同', '/village_affairs/other/village_land_contract/list', 'village_land_contract/index', 'village_affairs_village_land_contract:list', 2, 1, 1, 0);
SET @menu_village_land_contract = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_contract, '新增', NULL, NULL, 'village_affairs_village_land_contract:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_contract, '修改', NULL, NULL, 'village_affairs_village_land_contract:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_contract, '删除', NULL, NULL, 'village_affairs_village_land_contract:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_land_contract, 0);

-- 智慧村务管理系统 / 其他 / 土地流转备案（village_land_transfer）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '土地流转备案', '/village_affairs/other/village_land_transfer/list', 'village_land_transfer/index', 'village_affairs_village_land_transfer:list', 2, 1, 1, 0);
SET @menu_village_land_transfer = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_transfer, '新增', NULL, NULL, 'village_affairs_village_land_transfer:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_transfer, '修改', NULL, NULL, 'village_affairs_village_land_transfer:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_land_transfer, '删除', NULL, NULL, 'village_affairs_village_land_transfer:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_land_transfer, 0);

-- 智慧村务管理系统 / 其他 / 治理网格（village_grid）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '治理网格', '/village_affairs/other/village_grid/list', 'village_grid/index', 'village_affairs_village_grid:list', 2, 1, 1, 0);
SET @menu_village_grid = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid, '新增', NULL, NULL, 'village_affairs_village_grid:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid, '修改', NULL, NULL, 'village_affairs_village_grid:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid, '删除', NULL, NULL, 'village_affairs_village_grid:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_grid, 0);

-- 智慧村务管理系统 / 其他 / 网格员管理（village_grid_member）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '网格员管理', '/village_affairs/other/village_grid_member/list', 'village_grid_member/index', 'village_affairs_village_grid_member:list', 2, 1, 1, 0);
SET @menu_village_grid_member = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid_member, '新增', NULL, NULL, 'village_affairs_village_grid_member:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid_member, '修改', NULL, NULL, 'village_affairs_village_grid_member:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid_member, '删除', NULL, NULL, 'village_affairs_village_grid_member:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_grid_member, 0);

-- 智慧村务管理系统 / 其他 / 网格事件上报（village_grid_event）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '网格事件上报', '/village_affairs/other/village_grid_event/list', 'village_grid_event/index', 'village_affairs_village_grid_event:list', 2, 1, 1, 0);
SET @menu_village_grid_event = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid_event, '新增', NULL, NULL, 'village_affairs_village_grid_event:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid_event, '修改', NULL, NULL, 'village_affairs_village_grid_event:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_grid_event, '删除', NULL, NULL, 'village_affairs_village_grid_event:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_grid_event, 0);

-- 智慧村务管理系统 / 其他 / 村务档案目录（village_archive）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村务档案目录', '/village_affairs/other/village_archive/list', 'village_archive/index', 'village_affairs_village_archive:list', 2, 1, 1, 0);
SET @menu_village_archive = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive, '新增', NULL, NULL, 'village_affairs_village_archive:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive, '修改', NULL, NULL, 'village_affairs_village_archive:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive, '删除', NULL, NULL, 'village_affairs_village_archive:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_archive, 0);

-- 智慧村务管理系统 / 其他 / 档案附件清单（village_archive_file）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '档案附件清单', '/village_affairs/other/village_archive_file/list', 'village_archive_file/index', 'village_affairs_village_archive_file:list', 2, 1, 1, 0);
SET @menu_village_archive_file = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive_file, '新增', NULL, NULL, 'village_affairs_village_archive_file:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive_file, '修改', NULL, NULL, 'village_affairs_village_archive_file:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive_file, '删除', NULL, NULL, 'village_affairs_village_archive_file:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_archive_file, 0);

-- 智慧村务管理系统 / 其他 / 档案借阅登记（village_archive_borrow）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '档案借阅登记', '/village_affairs/other/village_archive_borrow/list', 'village_archive_borrow/index', 'village_affairs_village_archive_borrow:list', 2, 1, 1, 0);
SET @menu_village_archive_borrow = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive_borrow, '新增', NULL, NULL, 'village_affairs_village_archive_borrow:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive_borrow, '修改', NULL, NULL, 'village_affairs_village_archive_borrow:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_archive_borrow, '删除', NULL, NULL, 'village_affairs_village_archive_borrow:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_archive_borrow, 0);

-- 智慧村务管理系统 / 其他 / 村党组织（village_party_org）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村党组织', '/village_affairs/other/village_party_org/list', 'village_party_org/index', 'village_affairs_village_party_org:list', 2, 1, 1, 0);
SET @menu_village_party_org = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_org, '新增', NULL, NULL, 'village_affairs_village_party_org:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_org, '修改', NULL, NULL, 'village_affairs_village_party_org:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_org, '删除', NULL, NULL, 'village_affairs_village_party_org:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_org, 0);

-- 智慧村务管理系统 / 其他 / 党员档案（village_party_member）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '党员档案', '/village_affairs/other/village_party_member/list', 'village_party_member/index', 'village_affairs_village_party_member:list', 2, 1, 1, 0);
SET @menu_village_party_member = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_member, '新增', NULL, NULL, 'village_affairs_village_party_member:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_member, '修改', NULL, NULL, 'village_affairs_village_party_member:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_member, '删除', NULL, NULL, 'village_affairs_village_party_member:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_member, 0);

-- 智慧村务管理系统 / 其他 / 党员组织关系变动（village_party_member_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '党员组织关系变动', '/village_affairs/other/village_party_member_change/list', 'village_party_member_change/index', 'village_affairs_village_party_member_change:list', 2, 1, 1, 0);
SET @menu_village_party_member_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_member_change, '新增', NULL, NULL, 'village_affairs_village_party_member_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_member_change, '修改', NULL, NULL, 'village_affairs_village_party_member_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_member_change, '删除', NULL, NULL, 'village_affairs_village_party_member_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_member_change, 0);

-- 智慧村务管理系统 / 其他 / 三会一课记录（village_party_meeting）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '三会一课记录', '/village_affairs/other/village_party_meeting/list', 'village_party_meeting/index', 'village_affairs_village_party_meeting:list', 2, 1, 1, 0);
SET @menu_village_party_meeting = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_meeting, '新增', NULL, NULL, 'village_affairs_village_party_meeting:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_meeting, '修改', NULL, NULL, 'village_affairs_village_party_meeting:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_meeting, '删除', NULL, NULL, 'village_affairs_village_party_meeting:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_meeting, 0);

-- 智慧村务管理系统 / 系统管理 / 主题党日活动（village_party_activity）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '主题党日活动', '/village_affairs/system/village_party_activity/list', 'village_party_activity/index', 'village_affairs_village_party_activity:list', 2, 1, 1, 0);
SET @menu_village_party_activity = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_activity, '新增', NULL, NULL, 'village_affairs_village_party_activity:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_activity, '修改', NULL, NULL, 'village_affairs_village_party_activity:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_activity, '删除', NULL, NULL, 'village_affairs_village_party_activity:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_activity, 0);

-- 智慧村务管理系统 / 其他 / 党员学习记录（village_party_learning）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '党员学习记录', '/village_affairs/other/village_party_learning/list', 'village_party_learning/index', 'village_affairs_village_party_learning:list', 2, 1, 1, 0);
SET @menu_village_party_learning = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_learning, '新增', NULL, NULL, 'village_affairs_village_party_learning:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_learning, '修改', NULL, NULL, 'village_affairs_village_party_learning:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_learning, '删除', NULL, NULL, 'village_affairs_village_party_learning:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_learning, 0);

-- 智慧村务管理系统 / 计费管理 / 党费缴纳记录（village_party_fee）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '党费缴纳记录', '/village_affairs/charge/village_party_fee/list', 'village_party_fee/index', 'village_affairs_village_party_fee:list', 2, 1, 1, 0);
SET @menu_village_party_fee = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_fee, '新增', NULL, NULL, 'village_affairs_village_party_fee:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_fee, '修改', NULL, NULL, 'village_affairs_village_party_fee:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_fee, '删除', NULL, NULL, 'village_affairs_village_party_fee:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_fee, 0);

-- 智慧村务管理系统 / 其他 / 党员民主评议（village_party_assess）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '党员民主评议', '/village_affairs/other/village_party_assess/list', 'village_party_assess/index', 'village_affairs_village_party_assess:list', 2, 1, 1, 0);
SET @menu_village_party_assess = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_assess, '新增', NULL, NULL, 'village_affairs_village_party_assess:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_assess, '修改', NULL, NULL, 'village_affairs_village_party_assess:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_assess, '删除', NULL, NULL, 'village_affairs_village_party_assess:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_assess, 0);

-- 智慧村务管理系统 / 其他 / 党员志愿服务（village_party_volunteer）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '党员志愿服务', '/village_affairs/other/village_party_volunteer/list', 'village_party_volunteer/index', 'village_affairs_village_party_volunteer:list', 2, 1, 1, 0);
SET @menu_village_party_volunteer = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_volunteer, '新增', NULL, NULL, 'village_affairs_village_party_volunteer:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_volunteer, '修改', NULL, NULL, 'village_affairs_village_party_volunteer:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_party_volunteer, '删除', NULL, NULL, 'village_affairs_village_party_volunteer:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_party_volunteer, 0);

-- 智慧村务管理系统 / 其他 / 三务公开信息（village_disclosure）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '三务公开信息', '/village_affairs/other/village_disclosure/list', 'village_disclosure/index', 'village_affairs_village_disclosure:list', 2, 1, 1, 0);
SET @menu_village_disclosure = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure, '新增', NULL, NULL, 'village_affairs_village_disclosure:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure, '修改', NULL, NULL, 'village_affairs_village_disclosure:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure, '删除', NULL, NULL, 'village_affairs_village_disclosure:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_disclosure, 0);

-- 智慧村务管理系统 / 其他 / 公开信息附件（village_disclosure_file）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '公开信息附件', '/village_affairs/other/village_disclosure_file/list', 'village_disclosure_file/index', 'village_affairs_village_disclosure_file:list', 2, 1, 1, 0);
SET @menu_village_disclosure_file = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure_file, '新增', NULL, NULL, 'village_affairs_village_disclosure_file:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure_file, '修改', NULL, NULL, 'village_affairs_village_disclosure_file:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure_file, '删除', NULL, NULL, 'village_affairs_village_disclosure_file:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_disclosure_file, 0);

-- 智慧村务管理系统 / 计费管理 / 公开意见反馈（village_disclosure_feedback）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '公开意见反馈', '/village_affairs/charge/village_disclosure_feedback/list', 'village_disclosure_feedback/index', 'village_affairs_village_disclosure_feedback:list', 2, 1, 1, 0);
SET @menu_village_disclosure_feedback = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure_feedback, '新增', NULL, NULL, 'village_affairs_village_disclosure_feedback:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure_feedback, '修改', NULL, NULL, 'village_affairs_village_disclosure_feedback:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_disclosure_feedback, '删除', NULL, NULL, 'village_affairs_village_disclosure_feedback:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_disclosure_feedback, 0);

-- 智慧村务管理系统 / 其他 / 村民代表会议（village_meeting）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村民代表会议', '/village_affairs/other/village_meeting/list', 'village_meeting/index', 'village_affairs_village_meeting:list', 2, 1, 1, 0);
SET @menu_village_meeting = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_meeting, '新增', NULL, NULL, 'village_affairs_village_meeting:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_meeting, '修改', NULL, NULL, 'village_affairs_village_meeting:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_meeting, '删除', NULL, NULL, 'village_affairs_village_meeting:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_meeting, 0);

-- 智慧村务管理系统 / 其他 / 村民议议案（village_motion）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村民议议案', '/village_affairs/other/village_motion/list', 'village_motion/index', 'village_affairs_village_motion:list', 2, 1, 1, 0);
SET @menu_village_motion = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_motion, '新增', NULL, NULL, 'village_affairs_village_motion:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_motion, '修改', NULL, NULL, 'village_affairs_village_motion:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_motion, '删除', NULL, NULL, 'village_affairs_village_motion:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_motion, 0);

-- 智慧村务管理系统 / 其他 / 民主表决事项（village_vote）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '民主表决事项', '/village_affairs/other/village_vote/list', 'village_vote/index', 'village_affairs_village_vote:list', 2, 1, 1, 0);
SET @menu_village_vote = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_vote, '新增', NULL, NULL, 'village_affairs_village_vote:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_vote, '修改', NULL, NULL, 'village_affairs_village_vote:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_vote, '删除', NULL, NULL, 'village_affairs_village_vote:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_vote, 0);

-- 智慧村务管理系统 / 其他 / 表决明细记录（village_vote_record）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '表决明细记录', '/village_affairs/other/village_vote_record/list', 'village_vote_record/index', 'village_affairs_village_vote_record:list', 2, 1, 1, 0);
SET @menu_village_vote_record = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_vote_record, '新增', NULL, NULL, 'village_affairs_village_vote_record:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_vote_record, '修改', NULL, NULL, 'village_affairs_village_vote_record:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_vote_record, '删除', NULL, NULL, 'village_affairs_village_vote_record:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_vote_record, 0);

-- 智慧村务管理系统 / 案件管理 / 矛盾纠纷案件（village_dispute）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_ajgl, '矛盾纠纷案件', '/village_affairs/ajgl/village_dispute/list', 'village_dispute/index', 'village_affairs_village_dispute:list', 2, 1, 1, 0);
SET @menu_village_dispute = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute, '新增', NULL, NULL, 'village_affairs_village_dispute:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute, '修改', NULL, NULL, 'village_affairs_village_dispute:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute, '删除', NULL, NULL, 'village_affairs_village_dispute:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_dispute, 0);

-- 智慧村务管理系统 / 其他 / 人民调解员档案（village_dispute_mediator）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '人民调解员档案', '/village_affairs/other/village_dispute_mediator/list', 'village_dispute_mediator/index', 'village_affairs_village_dispute_mediator:list', 2, 1, 1, 0);
SET @menu_village_dispute_mediator = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_mediator, '新增', NULL, NULL, 'village_affairs_village_dispute_mediator:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_mediator, '修改', NULL, NULL, 'village_affairs_village_dispute_mediator:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_mediator, '删除', NULL, NULL, 'village_affairs_village_dispute_mediator:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_dispute_mediator, 0);

-- 智慧村务管理系统 / 其他 / 纠纷调解记录（village_dispute_record）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '纠纷调解记录', '/village_affairs/other/village_dispute_record/list', 'village_dispute_record/index', 'village_affairs_village_dispute_record:list', 2, 1, 1, 0);
SET @menu_village_dispute_record = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_record, '新增', NULL, NULL, 'village_affairs_village_dispute_record:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_record, '修改', NULL, NULL, 'village_affairs_village_dispute_record:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_record, '删除', NULL, NULL, 'village_affairs_village_dispute_record:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_dispute_record, 0);

-- 智慧村务管理系统 / 其他 / 调解结案回访（village_dispute_visit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '调解结案回访', '/village_affairs/other/village_dispute_visit/list', 'village_dispute_visit/index', 'village_affairs_village_dispute_visit:list', 2, 1, 1, 0);
SET @menu_village_dispute_visit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_visit, '新增', NULL, NULL, 'village_affairs_village_dispute_visit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_visit, '修改', NULL, NULL, 'village_affairs_village_dispute_visit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dispute_visit, '删除', NULL, NULL, 'village_affairs_village_dispute_visit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_dispute_visit, 0);

-- 智慧村务管理系统 / 其他 / 村集体固定资产（village_asset）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村集体固定资产', '/village_affairs/other/village_asset/list', 'village_asset/index', 'village_affairs_village_asset:list', 2, 1, 1, 0);
SET @menu_village_asset = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset, '新增', NULL, NULL, 'village_affairs_village_asset:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset, '修改', NULL, NULL, 'village_affairs_village_asset:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset, '删除', NULL, NULL, 'village_affairs_village_asset:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_asset, 0);

-- 智慧村务管理系统 / 其他 / 资产变动登记（village_asset_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '资产变动登记', '/village_affairs/other/village_asset_change/list', 'village_asset_change/index', 'village_affairs_village_asset_change:list', 2, 1, 1, 0);
SET @menu_village_asset_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset_change, '新增', NULL, NULL, 'village_affairs_village_asset_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset_change, '修改', NULL, NULL, 'village_affairs_village_asset_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset_change, '删除', NULL, NULL, 'village_affairs_village_asset_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_asset_change, 0);

-- 智慧村务管理系统 / 库存管理 / 资产盘点记录（village_asset_inventory）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_stock, '资产盘点记录', '/village_affairs/stock/village_asset_inventory/list', 'village_asset_inventory/index', 'village_affairs_village_asset_inventory:list', 2, 1, 1, 0);
SET @menu_village_asset_inventory = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset_inventory, '新增', NULL, NULL, 'village_affairs_village_asset_inventory:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset_inventory, '修改', NULL, NULL, 'village_affairs_village_asset_inventory:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_asset_inventory, '删除', NULL, NULL, 'village_affairs_village_asset_inventory:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_asset_inventory, 0);

-- 智慧村务管理系统 / 其他 / 村集体资源性资产（village_resource）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村集体资源性资产', '/village_affairs/other/village_resource/list', 'village_resource/index', 'village_affairs_village_resource:list', 2, 1, 1, 0);
SET @menu_village_resource = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resource, '新增', NULL, NULL, 'village_affairs_village_resource:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resource, '修改', NULL, NULL, 'village_affairs_village_resource:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_resource, '删除', NULL, NULL, 'village_affairs_village_resource:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_resource, 0);

-- 智慧村务管理系统 / 其他 / 集体经济合同（village_contract）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '集体经济合同', '/village_affairs/other/village_contract/list', 'village_contract/index', 'village_affairs_village_contract:list', 2, 1, 1, 0);
SET @menu_village_contract = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_contract, '新增', NULL, NULL, 'village_affairs_village_contract:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_contract, '修改', NULL, NULL, 'village_affairs_village_contract:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_contract, '删除', NULL, NULL, 'village_affairs_village_contract:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_contract, 0);

-- 智慧村务管理系统 / 计费管理 / 合同款项收付（village_contract_payment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '合同款项收付', '/village_affairs/charge/village_contract_payment/list', 'village_contract_payment/index', 'village_affairs_village_contract_payment:list', 2, 1, 1, 0);
SET @menu_village_contract_payment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_contract_payment, '新增', NULL, NULL, 'village_affairs_village_contract_payment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_contract_payment, '修改', NULL, NULL, 'village_affairs_village_contract_payment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_contract_payment, '删除', NULL, NULL, 'village_affairs_village_contract_payment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_contract_payment, 0);

-- 智慧村务管理系统 / 其他 / 村集体资金账户（village_fund_account）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村集体资金账户', '/village_affairs/other/village_fund_account/list', 'village_fund_account/index', 'village_affairs_village_fund_account:list', 2, 1, 1, 0);
SET @menu_village_fund_account = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_account, '新增', NULL, NULL, 'village_affairs_village_fund_account:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_account, '修改', NULL, NULL, 'village_affairs_village_fund_account:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_account, '删除', NULL, NULL, 'village_affairs_village_fund_account:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_fund_account, 0);

-- 智慧村务管理系统 / 其他 / 资金收支流水（village_fund_transaction）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '资金收支流水', '/village_affairs/other/village_fund_transaction/list', 'village_fund_transaction/index', 'village_affairs_village_fund_transaction:list', 2, 1, 1, 0);
SET @menu_village_fund_transaction = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_transaction, '新增', NULL, NULL, 'village_affairs_village_fund_transaction:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_transaction, '修改', NULL, NULL, 'village_affairs_village_fund_transaction:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_transaction, '删除', NULL, NULL, 'village_affairs_village_fund_transaction:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_fund_transaction, 0);

-- 智慧村务管理系统 / 其他 / 村级年度财务预算（village_fund_budget）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村级年度财务预算', '/village_affairs/other/village_fund_budget/list', 'village_fund_budget/index', 'village_affairs_village_fund_budget:list', 2, 1, 1, 0);
SET @menu_village_fund_budget = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_budget, '新增', NULL, NULL, 'village_affairs_village_fund_budget:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_budget, '修改', NULL, NULL, 'village_affairs_village_fund_budget:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_fund_budget, '删除', NULL, NULL, 'village_affairs_village_fund_budget:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_fund_budget, 0);

-- 智慧村务管理系统 / 其他 / 便民服务事项（village_service_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '便民服务事项', '/village_affairs/other/village_service_item/list', 'village_service_item/index', 'village_affairs_village_service_item:list', 2, 1, 1, 0);
SET @menu_village_service_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_item, '新增', NULL, NULL, 'village_affairs_village_service_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_item, '修改', NULL, NULL, 'village_affairs_village_service_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_item, '删除', NULL, NULL, 'village_affairs_village_service_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_service_item, 0);

-- 智慧村务管理系统 / 其他 / 便民办事申请（village_service_apply）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '便民办事申请', '/village_affairs/other/village_service_apply/list', 'village_service_apply/index', 'village_affairs_village_service_apply:list', 2, 1, 1, 0);
SET @menu_village_service_apply = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_apply, '新增', NULL, NULL, 'village_affairs_village_service_apply:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_apply, '修改', NULL, NULL, 'village_affairs_village_service_apply:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_apply, '删除', NULL, NULL, 'village_affairs_village_service_apply:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_service_apply, 0);

-- 智慧村务管理系统 / 其他 / 办事申报材料（village_service_material）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '办事申报材料', '/village_affairs/other/village_service_material/list', 'village_service_material/index', 'village_affairs_village_service_material:list', 2, 1, 1, 0);
SET @menu_village_service_material = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_material, '新增', NULL, NULL, 'village_affairs_village_service_material:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_material, '修改', NULL, NULL, 'village_affairs_village_service_material:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_material, '删除', NULL, NULL, 'village_affairs_village_service_material:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_service_material, 0);

-- 智慧村务管理系统 / 流程管理 / 办事办理环节（village_service_flow）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '办事办理环节', '/village_affairs/flow/village_service_flow/list', 'village_service_flow/index', 'village_affairs_village_service_flow:list', 2, 1, 1, 0);
SET @menu_village_service_flow = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_flow, '新增', NULL, NULL, 'village_affairs_village_service_flow:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_flow, '修改', NULL, NULL, 'village_affairs_village_service_flow:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_flow, '删除', NULL, NULL, 'village_affairs_village_service_flow:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_service_flow, 0);

-- 智慧村务管理系统 / 其他 / 办件评价反馈（village_service_evaluate）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '办件评价反馈', '/village_affairs/other/village_service_evaluate/list', 'village_service_evaluate/index', 'village_affairs_village_service_evaluate:list', 2, 1, 1, 0);
SET @menu_village_service_evaluate = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_evaluate, '新增', NULL, NULL, 'village_affairs_village_service_evaluate:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_evaluate, '修改', NULL, NULL, 'village_affairs_village_service_evaluate:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_evaluate, '删除', NULL, NULL, 'village_affairs_village_service_evaluate:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_service_evaluate, 0);

-- 智慧村务管理系统 / 其他 / 帮办代办员管理（village_service_agent）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '帮办代办员管理', '/village_affairs/other/village_service_agent/list', 'village_service_agent/index', 'village_affairs_village_service_agent:list', 2, 1, 1, 0);
SET @menu_village_service_agent = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_agent, '新增', NULL, NULL, 'village_affairs_village_service_agent:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_agent, '修改', NULL, NULL, 'village_affairs_village_service_agent:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_service_agent, '删除', NULL, NULL, 'village_affairs_village_service_agent:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_service_agent, 0);

-- 智慧村务管理系统 / 其他 / 人居环境检查（village_env_inspect）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '人居环境检查', '/village_affairs/other/village_env_inspect/list', 'village_env_inspect/index', 'village_affairs_village_env_inspect:list', 2, 1, 1, 0);
SET @menu_village_env_inspect = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_inspect, '新增', NULL, NULL, 'village_affairs_village_env_inspect:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_inspect, '修改', NULL, NULL, 'village_affairs_village_env_inspect:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_inspect, '删除', NULL, NULL, 'village_affairs_village_env_inspect:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_env_inspect, 0);

-- 智慧村务管理系统 / 其他 / 环境问题工单（village_env_issue）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '环境问题工单', '/village_affairs/other/village_env_issue/list', 'village_env_issue/index', 'village_affairs_village_env_issue:list', 2, 1, 1, 0);
SET @menu_village_env_issue = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_issue, '新增', NULL, NULL, 'village_affairs_village_env_issue:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_issue, '修改', NULL, NULL, 'village_affairs_village_env_issue:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_issue, '删除', NULL, NULL, 'village_affairs_village_env_issue:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_env_issue, 0);

-- 智慧村务管理系统 / 调度作业 / 保洁清运任务（village_env_clean_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '保洁清运任务', '/village_affairs/dispatch/village_env_clean_task/list', 'village_env_clean_task/index', 'village_affairs_village_env_clean_task:list', 2, 1, 1, 0);
SET @menu_village_env_clean_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_clean_task, '新增', NULL, NULL, 'village_affairs_village_env_clean_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_clean_task, '修改', NULL, NULL, 'village_affairs_village_env_clean_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_clean_task, '删除', NULL, NULL, 'village_affairs_village_env_clean_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_env_clean_task, 0);

-- 智慧村务管理系统 / 其他 / 环卫设施台账（village_env_facility）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '环卫设施台账', '/village_affairs/other/village_env_facility/list', 'village_env_facility/index', 'village_affairs_village_env_facility:list', 2, 1, 1, 0);
SET @menu_village_env_facility = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_facility, '新增', NULL, NULL, 'village_affairs_village_env_facility:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_facility, '修改', NULL, NULL, 'village_affairs_village_env_facility:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_env_facility, '删除', NULL, NULL, 'village_affairs_village_env_facility:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_env_facility, 0);

-- 智慧村务管理系统 / 调度作业 / 重点工作督办（village_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '重点工作督办', '/village_affairs/dispatch/village_task/list', 'village_task/index', 'village_affairs_village_task:list', 2, 1, 1, 0);
SET @menu_village_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task, '新增', NULL, NULL, 'village_affairs_village_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task, '修改', NULL, NULL, 'village_affairs_village_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task, '删除', NULL, NULL, 'village_affairs_village_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_task, 0);

-- 智慧村务管理系统 / 调度作业 / 督办任务分派（village_task_assign）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '督办任务分派', '/village_affairs/dispatch/village_task_assign/list', 'village_task_assign/index', 'village_affairs_village_task_assign:list', 2, 1, 1, 0);
SET @menu_village_task_assign = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_assign, '新增', NULL, NULL, 'village_affairs_village_task_assign:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_assign, '修改', NULL, NULL, 'village_affairs_village_task_assign:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_assign, '删除', NULL, NULL, 'village_affairs_village_task_assign:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_task_assign, 0);

-- 智慧村务管理系统 / 计费管理 / 督办办理反馈（village_task_feedback）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '督办办理反馈', '/village_affairs/charge/village_task_feedback/list', 'village_task_feedback/index', 'village_affairs_village_task_feedback:list', 2, 1, 1, 0);
SET @menu_village_task_feedback = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_feedback, '新增', NULL, NULL, 'village_affairs_village_task_feedback:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_feedback, '修改', NULL, NULL, 'village_affairs_village_task_feedback:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_feedback, '删除', NULL, NULL, 'village_affairs_village_task_feedback:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_task_feedback, 0);

-- 智慧村务管理系统 / 调度作业 / 督办考核评分（village_task_score）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '督办考核评分', '/village_affairs/dispatch/village_task_score/list', 'village_task_score/index', 'village_affairs_village_task_score:list', 2, 1, 1, 0);
SET @menu_village_task_score = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_score, '新增', NULL, NULL, 'village_affairs_village_task_score:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_score, '修改', NULL, NULL, 'village_affairs_village_task_score:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_task_score, '删除', NULL, NULL, 'village_affairs_village_task_score:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_task_score, 0);

-- 智慧村务管理系统 / 其他 / 村情大屏指标（village_dashboard_metric）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村情大屏指标', '/village_affairs/other/village_dashboard_metric/list', 'village_dashboard_metric/index', 'village_affairs_village_dashboard_metric:list', 2, 1, 1, 0);
SET @menu_village_dashboard_metric = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dashboard_metric, '新增', NULL, NULL, 'village_affairs_village_dashboard_metric:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dashboard_metric, '修改', NULL, NULL, 'village_affairs_village_dashboard_metric:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dashboard_metric, '删除', NULL, NULL, 'village_affairs_village_dashboard_metric:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_dashboard_metric, 0);

-- 智慧村务管理系统 / 其他 / 大屏数据快照（village_dashboard_snapshot）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '大屏数据快照', '/village_affairs/other/village_dashboard_snapshot/list', 'village_dashboard_snapshot/index', 'village_affairs_village_dashboard_snapshot:list', 2, 1, 1, 0);
SET @menu_village_dashboard_snapshot = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dashboard_snapshot, '新增', NULL, NULL, 'village_affairs_village_dashboard_snapshot:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dashboard_snapshot, '修改', NULL, NULL, 'village_affairs_village_dashboard_snapshot:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_dashboard_snapshot, '删除', NULL, NULL, 'village_affairs_village_dashboard_snapshot:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_dashboard_snapshot, 0);

-- 智慧村务管理系统 / 系统管理 / 民情日志记录（village_mood_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '民情日志记录', '/village_affairs/system/village_mood_log/list', 'village_mood_log/index', 'village_affairs_village_mood_log:list', 2, 1, 1, 0);
SET @menu_village_mood_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_log, '新增', NULL, NULL, 'village_affairs_village_mood_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_log, '修改', NULL, NULL, 'village_affairs_village_mood_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_log, '删除', NULL, NULL, 'village_affairs_village_mood_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_mood_log, 0);

-- 智慧村务管理系统 / 其他 / 民情走访记录（village_mood_visit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '民情走访记录', '/village_affairs/other/village_mood_visit/list', 'village_mood_visit/index', 'village_affairs_village_mood_visit:list', 2, 1, 1, 0);
SET @menu_village_mood_visit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_visit, '新增', NULL, NULL, 'village_affairs_village_mood_visit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_visit, '修改', NULL, NULL, 'village_affairs_village_mood_visit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_visit, '删除', NULL, NULL, 'village_affairs_village_mood_visit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_mood_visit, 0);

-- 智慧村务管理系统 / 其他 / 民情标签管理（village_mood_tag）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '民情标签管理', '/village_affairs/other/village_mood_tag/list', 'village_mood_tag/index', 'village_affairs_village_mood_tag:list', 2, 1, 1, 0);
SET @menu_village_mood_tag = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_tag, '新增', NULL, NULL, 'village_affairs_village_mood_tag:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_tag, '修改', NULL, NULL, 'village_affairs_village_mood_tag:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_mood_tag, '删除', NULL, NULL, 'village_affairs_village_mood_tag:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_mood_tag, 0);

-- 智慧村务管理系统 / 其他 / 村干考核方案（village_assess_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村干考核方案', '/village_affairs/other/village_assess_plan/list', 'village_assess_plan/index', 'village_affairs_village_assess_plan:list', 2, 1, 1, 0);
SET @menu_village_assess_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_plan, '新增', NULL, NULL, 'village_affairs_village_assess_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_plan, '修改', NULL, NULL, 'village_affairs_village_assess_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_plan, '删除', NULL, NULL, 'village_affairs_village_assess_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_assess_plan, 0);

-- 智慧村务管理系统 / 其他 / 考核打分明细（village_assess_score）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '考核打分明细', '/village_affairs/other/village_assess_score/list', 'village_assess_score/index', 'village_affairs_village_assess_score:list', 2, 1, 1, 0);
SET @menu_village_assess_score = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_score, '新增', NULL, NULL, 'village_affairs_village_assess_score:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_score, '修改', NULL, NULL, 'village_affairs_village_assess_score:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_score, '删除', NULL, NULL, 'village_affairs_village_assess_score:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_assess_score, 0);

-- 智慧村务管理系统 / 其他 / 考核结果汇总（village_assess_result）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '考核结果汇总', '/village_affairs/other/village_assess_result/list', 'village_assess_result/index', 'village_affairs_village_assess_result:list', 2, 1, 1, 0);
SET @menu_village_assess_result = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_result, '新增', NULL, NULL, 'village_affairs_village_assess_result:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_result, '修改', NULL, NULL, 'village_affairs_village_assess_result:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_assess_result, '删除', NULL, NULL, 'village_affairs_village_assess_result:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_assess_result, 0);

-- 智慧村务管理系统 / 其他 / 村务通知公告（village_notice）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村务通知公告', '/village_affairs/other/village_notice/list', 'village_notice/index', 'village_affairs_village_notice:list', 2, 1, 1, 0);
SET @menu_village_notice = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_notice, '新增', NULL, NULL, 'village_affairs_village_notice:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_notice, '修改', NULL, NULL, 'village_affairs_village_notice:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_notice, '删除', NULL, NULL, 'village_affairs_village_notice:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_notice, 0);

-- 智慧村务管理系统 / 其他 / 村务统计报表（village_stat_report）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '村务统计报表', '/village_affairs/other/village_stat_report/list', 'village_stat_report/index', 'village_affairs_village_stat_report:list', 2, 1, 1, 0);
SET @menu_village_stat_report = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_stat_report, '新增', NULL, NULL, 'village_affairs_village_stat_report:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_stat_report, '修改', NULL, NULL, 'village_affairs_village_stat_report:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_village_stat_report, '删除', NULL, NULL, 'village_affairs_village_stat_report:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_village_stat_report, 0);

-- 智慧村务管理系统 / 流程管理 / 审批单（approval）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '审批单', '/village_affairs/flow/approval/list', 'approval/index', 'village_affairs_approval:list', 2, 1, 1, 0);
SET @menu_approval = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval, '新增', NULL, NULL, 'village_affairs_approval:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval, '修改', NULL, NULL, 'village_affairs_approval:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval, '删除', NULL, NULL, 'village_affairs_approval:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_approval, 0);

-- 智慧村务管理系统 / 流程管理 / 审批节点（approval_node）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '审批节点', '/village_affairs/flow/approval_node/list', 'approval_node/index', 'village_affairs_approval_node:list', 2, 1, 1, 0);
SET @menu_approval_node = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_node, '新增', NULL, NULL, 'village_affairs_approval_node:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_node, '修改', NULL, NULL, 'village_affairs_approval_node:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_approval_node, '删除', NULL, NULL, 'village_affairs_approval_node:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_approval_node, 0);

-- 智慧村务管理系统 / 其他 / 附件管理（attachment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '附件管理', '/village_affairs/other/attachment/list', 'attachment/index', 'village_affairs_attachment:list', 2, 1, 1, 0);
SET @menu_attachment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_attachment, '新增', NULL, NULL, 'village_affairs_attachment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_attachment, '修改', NULL, NULL, 'village_affairs_attachment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_attachment, '删除', NULL, NULL, 'village_affairs_attachment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_attachment, 0);

-- 智慧村务管理系统 / 系统管理 / 操作日志（operation_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '操作日志', '/village_affairs/system/operation_log/list', 'operation_log/index', 'village_affairs_operation_log:list', 2, 1, 1, 0);
SET @menu_operation_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_operation_log, '新增', NULL, NULL, 'village_affairs_operation_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_operation_log, '修改', NULL, NULL, 'village_affairs_operation_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_operation_log, '删除', NULL, NULL, 'village_affairs_operation_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_operation_log, 0);

-- 智慧村务管理系统 / 其他 / 通知公告（notice）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '通知公告', '/village_affairs/other/notice/list', 'notice/index', 'village_affairs_notice:list', 2, 1, 1, 0);
SET @menu_notice = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_notice, '新增', NULL, NULL, 'village_affairs_notice:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_notice, '修改', NULL, NULL, 'village_affairs_notice:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_notice, '删除', NULL, NULL, 'village_affairs_notice:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_notice, 0);

-- 智慧村务管理系统 / 其他 / 文档管理（document）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '文档管理', '/village_affairs/other/document/list', 'document/index', 'village_affairs_document:list', 2, 1, 1, 0);
SET @menu_document = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_document, '新增', NULL, NULL, 'village_affairs_document:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_document, '修改', NULL, NULL, 'village_affairs_document:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_document, '删除', NULL, NULL, 'village_affairs_document:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_document, 0);

-- 智慧村务管理系统 / 调度作业 / 任务管理（task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务管理', '/village_affairs/dispatch/task/list', 'task/index', 'village_affairs_task:list', 2, 1, 1, 0);
SET @menu_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task, '新增', NULL, NULL, 'village_affairs_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task, '修改', NULL, NULL, 'village_affairs_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task, '删除', NULL, NULL, 'village_affairs_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_task, 0);

-- 智慧村务管理系统 / 调度作业 / 任务明细（task_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '任务明细', '/village_affairs/dispatch/task_item/list', 'task_item/index', 'village_affairs_task_item:list', 2, 1, 1, 0);
SET @menu_task_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_item, '新增', NULL, NULL, 'village_affairs_task_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_item, '修改', NULL, NULL, 'village_affairs_task_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_task_item, '删除', NULL, NULL, 'village_affairs_task_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_task_item, 0);

-- 智慧村务管理系统 / 计费管理 / 意见反馈（feedback）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '意见反馈', '/village_affairs/charge/feedback/list', 'feedback/index', 'village_affairs_feedback:list', 2, 1, 1, 0);
SET @menu_feedback = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_feedback, '新增', NULL, NULL, 'village_affairs_feedback:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_feedback, '修改', NULL, NULL, 'village_affairs_feedback:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_feedback, '删除', NULL, NULL, 'village_affairs_feedback:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_feedback, 0);

-- 智慧村务管理系统 / 其他 / 标签管理（tag）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '标签管理', '/village_affairs/other/tag/list', 'tag/index', 'village_affairs_tag:list', 2, 1, 1, 0);
SET @menu_tag = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tag, '新增', NULL, NULL, 'village_affairs_tag:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tag, '修改', NULL, NULL, 'village_affairs_tag:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tag, '删除', NULL, NULL, 'village_affairs_tag:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_tag, 0);

-- 智慧村务管理系统 / 其他 / 标签关联（tag_ref）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '标签关联', '/village_affairs/other/tag_ref/list', 'tag_ref/index', 'village_affairs_tag_ref:list', 2, 1, 1, 0);
SET @menu_tag_ref = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tag_ref, '新增', NULL, NULL, 'village_affairs_tag_ref:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tag_ref, '修改', NULL, NULL, 'village_affairs_tag_ref:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_tag_ref, '删除', NULL, NULL, 'village_affairs_tag_ref:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_tag_ref, 0);

-- 智慧村务管理系统 / 系统管理 / 数据字典（dict）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '数据字典', '/village_affairs/system/dict/list', 'dict/index', 'village_affairs_dict:list', 2, 1, 1, 0);
SET @menu_dict = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_dict, '新增', NULL, NULL, 'village_affairs_dict:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_dict, '修改', NULL, NULL, 'village_affairs_dict:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_dict, '删除', NULL, NULL, 'village_affairs_dict:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_dict, 0);

-- 智慧村务管理系统 / 其他 / 系统配置（config）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '系统配置', '/village_affairs/other/config/list', 'config/index', 'village_affairs_config:list', 2, 1, 1, 0);
SET @menu_config = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_config, '新增', NULL, NULL, 'village_affairs_config:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_config, '修改', NULL, NULL, 'village_affairs_config:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_config, '删除', NULL, NULL, 'village_affairs_config:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_config, 0);

-- 智慧村务管理系统 / 其他 / 审计追踪（audit_trail）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '审计追踪', '/village_affairs/other/audit_trail/list', 'audit_trail/index', 'village_affairs_audit_trail:list', 2, 1, 1, 0);
SET @menu_audit_trail = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_audit_trail, '新增', NULL, NULL, 'village_affairs_audit_trail:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_audit_trail, '修改', NULL, NULL, 'village_affairs_audit_trail:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_audit_trail, '删除', NULL, NULL, 'village_affairs_audit_trail:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_audit_trail, 0);

-- 智慧村务管理系统 / 其他 / 站内消息（message）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '站内消息', '/village_affairs/other/message/list', 'message/index', 'village_affairs_message:list', 2, 1, 1, 0);
SET @menu_message = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_message, '新增', NULL, NULL, 'village_affairs_message:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_message, '修改', NULL, NULL, 'village_affairs_message:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_message, '删除', NULL, NULL, 'village_affairs_message:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_message, 0);

COMMIT;
