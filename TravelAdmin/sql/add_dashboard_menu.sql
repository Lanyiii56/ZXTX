-- ----------------------------
-- 添加数据统计仪表盘菜单
-- 在智游天下管理目录下添加，排序为0（放在最前面）
-- ----------------------------

-- 添加数据统计仪表盘菜单（菜单ID使用2008，避免与现有菜单冲突）
INSERT INTO sys_menu VALUES(2008, '数据统计', 2000, 0, 'dashboard', 'travel/dashboard/index', '', 1, 0, 'C', '0', '0', 'travel:statistics:list', 'chart', 'admin', sysdate(), '', NULL, '旅游数据统计仪表盘');

-- 如果需要添加查询权限按钮
INSERT INTO sys_menu VALUES(2081, '统计查询', 2008, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:statistics:query', '#', 'admin', sysdate(), '', NULL, '');
