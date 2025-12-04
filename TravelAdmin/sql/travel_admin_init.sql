-- ============================================
-- 智游天下后台管理系统 - MySQL 数据库初始化脚本
-- 根据原项目 PostgreSQL 表结构转换
-- ============================================

-- ----------------------------
-- 1. 用户表 (对应原项目 users)
-- ----------------------------
DROP TABLE IF EXISTS travel_user;
CREATE TABLE travel_user (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '用户ID',
  username        VARCHAR(50)     NOT NULL                   COMMENT '用户名',
  password        VARCHAR(255)    NOT NULL                   COMMENT '密码',
  nickname        VARCHAR(100)    DEFAULT ''                 COMMENT '昵称',
  age             INT(11)         DEFAULT NULL               COMMENT '年龄',
  gender          VARCHAR(20)     DEFAULT ''                 COMMENT '性别',
  avatar_url      VARCHAR(500)    DEFAULT ''                 COMMENT '头像地址',
  motto           VARCHAR(255)    DEFAULT ''                 COMMENT '座右铭',
  points          INT(11)         DEFAULT 0                  COMMENT '积分',
  level           VARCHAR(50)     DEFAULT '萌新旅者'          COMMENT '等级',
  status          CHAR(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_time     DATETIME                                   COMMENT '创建时间',
  update_time     DATETIME                                   COMMENT '更新时间',
  PRIMARY KEY (id),
  UNIQUE KEY idx_username (username)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '前台用户表';

-- ----------------------------
-- 2. 地区表 (对应原项目 regions)
-- ----------------------------
DROP TABLE IF EXISTS travel_region;
CREATE TABLE travel_region (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '地区ID',
  name            VARCHAR(100)    NOT NULL                   COMMENT '地区名称',
  description     TEXT                                       COMMENT '地区描述',
  image_url       VARCHAR(500)    DEFAULT ''                 COMMENT '地区图片',
  status          CHAR(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_time     DATETIME                                   COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '地区表';

-- ----------------------------
-- 3. 景点表 (对应原项目 spots)
-- ----------------------------
DROP TABLE IF EXISTS travel_spot;
CREATE TABLE travel_spot (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '景点ID',
  region_id       BIGINT(20)      DEFAULT NULL               COMMENT '所属地区ID',
  name            VARCHAR(200)    NOT NULL                   COMMENT '景点名称',
  description     TEXT                                       COMMENT '景点描述',
  address         VARCHAR(500)    DEFAULT ''                 COMMENT '地址',
  latitude        DECIMAL(10,7)   DEFAULT NULL               COMMENT '纬度',
  longitude       DECIMAL(10,7)   DEFAULT NULL               COMMENT '经度',
  image_url       VARCHAR(500)    DEFAULT ''                 COMMENT '图片地址',
  ticket_price    DECIMAL(10,2)   DEFAULT 0                  COMMENT '门票价格',
  open_time       VARCHAR(100)    DEFAULT ''                 COMMENT '开放时间',
  close_time      VARCHAR(100)    DEFAULT ''                 COMMENT '关闭时间',
  recommended_duration INT(11)    DEFAULT 60                 COMMENT '建议游玩时长(分钟)',
  rating          DECIMAL(3,2)    DEFAULT 0                  COMMENT '评分',
  tags            VARCHAR(500)    DEFAULT ''                 COMMENT '标签',
  status          CHAR(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_time     DATETIME                                   COMMENT '创建时间',
  PRIMARY KEY (id),
  KEY idx_region_id (region_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '景点表';

-- ----------------------------
-- 4. 酒店表 (对应原项目 hotels)
-- ----------------------------
DROP TABLE IF EXISTS travel_hotel;
CREATE TABLE travel_hotel (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '酒店ID',
  region_id       BIGINT(20)      DEFAULT NULL               COMMENT '所属地区ID',
  name            VARCHAR(200)    NOT NULL                   COMMENT '酒店名称',
  description     TEXT                                       COMMENT '酒店描述',
  address         VARCHAR(500)    DEFAULT ''                 COMMENT '地址',
  price_min       DECIMAL(10,2)   DEFAULT 0                  COMMENT '最低价格',
  price_max       DECIMAL(10,2)   DEFAULT 0                  COMMENT '最高价格',
  rating          DECIMAL(3,2)    DEFAULT 0                  COMMENT '评分',
  comment_count   INT(11)         DEFAULT 0                  COMMENT '评论数',
  stars           INT(11)         DEFAULT 3                  COMMENT '星级',
  latitude        DECIMAL(10,7)   DEFAULT NULL               COMMENT '纬度',
  longitude       DECIMAL(10,7)   DEFAULT NULL               COMMENT '经度',
  image_url       TEXT                                       COMMENT '图片地址',
  facilities      TEXT                                       COMMENT '设施(JSON)',
  phone           VARCHAR(50)     DEFAULT ''                 COMMENT '联系电话',
  check_in_time   VARCHAR(50)     DEFAULT ''                 COMMENT '入住时间',
  check_out_time  VARCHAR(50)     DEFAULT ''                 COMMENT '退房时间',
  ctrip_url       VARCHAR(500)    DEFAULT ''                 COMMENT '携程链接',
  meituan_url     VARCHAR(500)    DEFAULT ''                 COMMENT '美团链接',
  qunar_url       VARCHAR(500)    DEFAULT ''                 COMMENT '去哪儿链接',
  booking_url     VARCHAR(500)    DEFAULT ''                 COMMENT 'Booking链接',
  status          CHAR(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_time     DATETIME                                   COMMENT '创建时间',
  PRIMARY KEY (id),
  KEY idx_region_id (region_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '酒店表';

-- ----------------------------
-- 5. 美食表 (对应原项目 foods)
-- ----------------------------
DROP TABLE IF EXISTS travel_food;
CREATE TABLE travel_food (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '美食ID',
  region_id       BIGINT(20)      DEFAULT NULL               COMMENT '所属地区ID',
  name            VARCHAR(200)    NOT NULL                   COMMENT '美食名称',
  description     TEXT                                       COMMENT '美食描述',
  category        VARCHAR(100)    DEFAULT ''                 COMMENT '美食类型',
  price_min       DECIMAL(10,2)   DEFAULT 0                  COMMENT '最低价格',
  price_max       DECIMAL(10,2)   DEFAULT 0                  COMMENT '最高价格',
  address         VARCHAR(500)    DEFAULT ''                 COMMENT '地址',
  open_time       VARCHAR(100)    DEFAULT ''                 COMMENT '营业时间',
  dining_time     INT(11)         DEFAULT 60                 COMMENT '用餐时长(分钟)',
  rating          DECIMAL(3,2)    DEFAULT 0                  COMMENT '评分',
  comment_count   INT(11)         DEFAULT 0                  COMMENT '评论数',
  latitude        DECIMAL(10,7)   DEFAULT NULL               COMMENT '纬度',
  longitude       DECIMAL(10,7)   DEFAULT NULL               COMMENT '经度',
  image_url       TEXT                                       COMMENT '图片地址',
  tags            VARCHAR(500)    DEFAULT ''                 COMMENT '标签',
  status          CHAR(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_time     DATETIME                                   COMMENT '创建时间',
  PRIMARY KEY (id),
  KEY idx_region_id (region_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '美食表';

-- ----------------------------
-- 6. 订单表 (对应原项目 orders)
-- ----------------------------
DROP TABLE IF EXISTS travel_order;
CREATE TABLE travel_order (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '订单ID',
  user_id         BIGINT(20)      NOT NULL                   COMMENT '用户ID',
  spot_id         BIGINT(20)      NOT NULL                   COMMENT '景点ID',
  amount          DECIMAL(10,2)   NOT NULL                   COMMENT '订单金额',
  order_status    VARCHAR(50)     DEFAULT 'PENDING'          COMMENT '订单状态',
  visit_date      DATE            DEFAULT NULL               COMMENT '游玩日期',
  visitor_count   INT(11)         DEFAULT 1                  COMMENT '游客数量',
  contact_name    VARCHAR(100)    DEFAULT ''                 COMMENT '联系人',
  contact_phone   VARCHAR(20)     DEFAULT ''                 COMMENT '联系电话',
  created_at      DATETIME                                   COMMENT '创建时间',
  updated_at      DATETIME                                   COMMENT '更新时间',
  PRIMARY KEY (id),
  KEY idx_user_id (user_id),
  KEY idx_spot_id (spot_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '景点订单表';

-- ----------------------------
-- 7. 景点评论表 (对应原项目 comments)
-- ----------------------------
DROP TABLE IF EXISTS travel_comment;
CREATE TABLE travel_comment (
  id              BIGINT(20)      NOT NULL AUTO_INCREMENT    COMMENT '评论ID',
  user_id         BIGINT(20)      NOT NULL                   COMMENT '用户ID',
  user_name       VARCHAR(100)    DEFAULT ''                 COMMENT '用户名',
  spot_id         BIGINT(20)      DEFAULT NULL               COMMENT '景点ID',
  content         TEXT            NOT NULL                   COMMENT '评论内容',
  rating          INT(11)         DEFAULT NULL               COMMENT '评分(1-5)',
  likes           INT(11)         DEFAULT 0                  COMMENT '点赞数',
  parent_id       BIGINT(20)      DEFAULT NULL               COMMENT '父评论ID',
  reply_to_user_id BIGINT(20)     DEFAULT NULL               COMMENT '回复用户ID',
  reply_to_user_name VARCHAR(100) DEFAULT ''                 COMMENT '回复用户名',
  created_at      DATETIME                                   COMMENT '创建时间',
  PRIMARY KEY (id),
  KEY idx_spot_id (spot_id),
  KEY idx_user_id (user_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '景点评论表';

-- ----------------------------
-- 8. 菜单数据 - 智游天下管理
-- ----------------------------
-- 一级菜单
INSERT INTO sys_menu VALUES(2000, '智游天下', 0, 1, 'travel', NULL, '', 1, 0, 'M', '0', '0', '', 'international', 'admin', sysdate(), '', NULL, '智游天下管理目录');

-- 二级菜单
INSERT INTO sys_menu VALUES(2001, '用户管理', 2000, 1, 'travelUser', 'travel/user/index', '', 1, 0, 'C', '0', '0', 'travel:user:list', 'user', 'admin', sysdate(), '', NULL, '前台用户管理');
INSERT INTO sys_menu VALUES(2002, '地区管理', 2000, 2, 'region', 'travel/region/index', '', 1, 0, 'C', '0', '0', 'travel:region:list', 'tree', 'admin', sysdate(), '', NULL, '地区管理菜单');
INSERT INTO sys_menu VALUES(2003, '景点管理', 2000, 3, 'spot', 'travel/spot/index', '', 1, 0, 'C', '0', '0', 'travel:spot:list', 'guide', 'admin', sysdate(), '', NULL, '景点管理菜单');
INSERT INTO sys_menu VALUES(2004, '酒店管理', 2000, 4, 'hotel', 'travel/hotel/index', '', 1, 0, 'C', '0', '0', 'travel:hotel:list', 'dict', 'admin', sysdate(), '', NULL, '酒店管理菜单');
INSERT INTO sys_menu VALUES(2005, '美食管理', 2000, 5, 'food', 'travel/food/index', '', 1, 0, 'C', '0', '0', 'travel:food:list', 'example', 'admin', sysdate(), '', NULL, '美食管理菜单');
INSERT INTO sys_menu VALUES(2006, '订单管理', 2000, 6, 'travelOrder', 'travel/order/index', '', 1, 0, 'C', '0', '0', 'travel:order:list', 'list', 'admin', sysdate(), '', NULL, '订单管理菜单');
INSERT INTO sys_menu VALUES(2007, '评论管理', 2000, 7, 'comment', 'travel/comment/index', '', 1, 0, 'C', '0', '0', 'travel:comment:list', 'message', 'admin', sysdate(), '', NULL, '评论管理菜单');

-- 用户管理按钮
INSERT INTO sys_menu VALUES(2011, '用户查询', 2001, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:user:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2012, '用户新增', 2001, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:user:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2013, '用户修改', 2001, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:user:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2014, '用户删除', 2001, 4, '', '', '', 1, 0, 'F', '0', '0', 'travel:user:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2015, '用户导出', 2001, 5, '', '', '', 1, 0, 'F', '0', '0', 'travel:user:export', '#', 'admin', sysdate(), '', NULL, '');

-- 地区管理按钮
INSERT INTO sys_menu VALUES(2021, '地区查询', 2002, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:region:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2022, '地区新增', 2002, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:region:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2023, '地区修改', 2002, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:region:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2024, '地区删除', 2002, 4, '', '', '', 1, 0, 'F', '0', '0', 'travel:region:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2025, '地区导出', 2002, 5, '', '', '', 1, 0, 'F', '0', '0', 'travel:region:export', '#', 'admin', sysdate(), '', NULL, '');

-- 景点管理按钮
INSERT INTO sys_menu VALUES(2031, '景点查询', 2003, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:spot:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2032, '景点新增', 2003, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:spot:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2033, '景点修改', 2003, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:spot:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2034, '景点删除', 2003, 4, '', '', '', 1, 0, 'F', '0', '0', 'travel:spot:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2035, '景点导出', 2003, 5, '', '', '', 1, 0, 'F', '0', '0', 'travel:spot:export', '#', 'admin', sysdate(), '', NULL, '');

-- 酒店管理按钮
INSERT INTO sys_menu VALUES(2041, '酒店查询', 2004, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:hotel:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2042, '酒店新增', 2004, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:hotel:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2043, '酒店修改', 2004, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:hotel:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2044, '酒店删除', 2004, 4, '', '', '', 1, 0, 'F', '0', '0', 'travel:hotel:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2045, '酒店导出', 2004, 5, '', '', '', 1, 0, 'F', '0', '0', 'travel:hotel:export', '#', 'admin', sysdate(), '', NULL, '');

-- 美食管理按钮
INSERT INTO sys_menu VALUES(2051, '美食查询', 2005, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:food:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2052, '美食新增', 2005, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:food:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2053, '美食修改', 2005, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:food:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2054, '美食删除', 2005, 4, '', '', '', 1, 0, 'F', '0', '0', 'travel:food:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2055, '美食导出', 2005, 5, '', '', '', 1, 0, 'F', '0', '0', 'travel:food:export', '#', 'admin', sysdate(), '', NULL, '');

-- 订单管理按钮
INSERT INTO sys_menu VALUES(2061, '订单查询', 2006, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:order:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2062, '订单修改', 2006, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:order:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2063, '订单删除', 2006, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:order:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2064, '订单导出', 2006, 4, '', '', '', 1, 0, 'F', '0', '0', 'travel:order:export', '#', 'admin', sysdate(), '', NULL, '');

-- 评论管理按钮
INSERT INTO sys_menu VALUES(2071, '评论查询', 2007, 1, '', '', '', 1, 0, 'F', '0', '0', 'travel:comment:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2072, '评论删除', 2007, 2, '', '', '', 1, 0, 'F', '0', '0', 'travel:comment:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES(2073, '评论导出', 2007, 3, '', '', '', 1, 0, 'F', '0', '0', 'travel:comment:export', '#', 'admin', sysdate(), '', NULL, '');
