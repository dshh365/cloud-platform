-- =======================================
-- 初始化数据库: cloud_platform
-- =======================================
CREATE DATABASE IF NOT EXISTS `cloud_platform` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `cloud_platform`;

-- =======================================
-- 系统用户表
-- =======================================
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `user_id`       BIGINT(20)   NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `tenant_id`     BIGINT(20)   DEFAULT 0 COMMENT '租户ID',
  `username`      VARCHAR(50)  NOT NULL COMMENT '用户名',
  `nickname`      VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
  `email`         VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `phone`         VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
  `sex`           CHAR(1)      DEFAULT '0' COMMENT '性别 0-未知 1-男 2-女',
  `avatar`        VARCHAR(500) DEFAULT NULL COMMENT '头像地址',
  `password`      VARCHAR(200) NOT NULL COMMENT '密码',
  `status`        TINYINT(1)   DEFAULT 0 COMMENT '状态 0-正常 1-停用',
  `del_flag`      CHAR(1)      DEFAULT '0' COMMENT '删除标志 0-正常 1-删除',
  `create_by`     BIGINT(20)   DEFAULT NULL COMMENT '创建者',
  `create_time`   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by`     BIGINT(20)   DEFAULT NULL COMMENT '更新者',
  `update_time`   DATETIME     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remark`        VARCHAR(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_tenant` (`tenant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- =======================================
-- 角色表
-- =======================================
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `role_id`     BIGINT(20)   NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name`   VARCHAR(50)  NOT NULL COMMENT '角色名称',
  `role_key`    VARCHAR(100) NOT NULL COMMENT '角色权限字符串',
  `role_sort`   INT(4)       DEFAULT 0 COMMENT '排序',
  `status`      TINYINT(1)   DEFAULT 0 COMMENT '状态 0-正常 1-停用',
  `del_flag`    CHAR(1)      DEFAULT '0' COMMENT '删除标志',
  `create_by`   BIGINT(20)   DEFAULT NULL,
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_by`   BIGINT(20)   DEFAULT NULL,
  `update_time` DATETIME     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  `remark`      VARCHAR(500) DEFAULT NULL,
  PRIMARY KEY (`role_id`),
  UNIQUE KEY `uk_role_key` (`role_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- =======================================
-- 菜单权限表
-- =======================================
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu` (
  `menu_id`     BIGINT(20)   NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name`   VARCHAR(50)  NOT NULL COMMENT '菜单名称',
  `parent_id`   BIGINT(20)   DEFAULT 0 COMMENT '父菜单ID',
  `order_num`   INT(4)       DEFAULT 0 COMMENT '排序',
  `path`        VARCHAR(200) DEFAULT NULL COMMENT '路由地址',
  `component`   VARCHAR(255) DEFAULT NULL COMMENT '组件路径',
  `query`       VARCHAR(255) DEFAULT NULL COMMENT '路由参数',
  `is_frame`    TINYINT(1)   DEFAULT 1 COMMENT '是否外链 1-是 0-否',
  `is_cache`    TINYINT(1)   DEFAULT 0 COMMENT '是否缓存 1-是 0-否',
  `menu_type`   CHAR(1)      DEFAULT '' COMMENT '菜单类型 M-目录 C-菜单 F-按钮',
  `visible`     TINYINT(1)   DEFAULT 0 COMMENT '显示状态 0-显示 1-隐藏',
  `status`      TINYINT(1)   DEFAULT 0 COMMENT '状态 0-正常 1-停用',
  `perms`       VARCHAR(100) DEFAULT NULL COMMENT '权限标识',
  `icon`        VARCHAR(100) DEFAULT '#' COMMENT '图标',
  `create_by`   BIGINT(20)   DEFAULT NULL,
  `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP,
  `update_by`   BIGINT(20)   DEFAULT NULL,
  `update_time` DATETIME     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  `remark`      VARCHAR(500) DEFAULT NULL,
  PRIMARY KEY (`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单权限表';

-- =======================================
-- 用户角色关联表
-- =======================================
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
  `user_id` BIGINT(20) NOT NULL,
  `role_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- =======================================
-- 角色菜单关联表
-- =======================================
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu` (
  `role_id` BIGINT(20) NOT NULL,
  `menu_id` BIGINT(20) NOT NULL,
  PRIMARY KEY (`role_id`, `menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

-- =======================================
-- 操作日志表
-- =======================================
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log` (
  `oper_id`     BIGINT(20)    NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title`       VARCHAR(50)   DEFAULT '' COMMENT '模块标题',
  `business_type` TINYINT(2)  DEFAULT 0 COMMENT '业务类型 0-其它 1-新增 2-修改 3-删除 4-授权 5-导出 6-导入',
  `method`      VARCHAR(200)  DEFAULT '' COMMENT '方法名称',
  `request_method` VARCHAR(10) DEFAULT '' COMMENT '请求方式',
  `operator_type` TINYINT(1)  DEFAULT 0 COMMENT '操作类别 0-后台 1-手机端',
  `oper_name`   VARCHAR(50)   DEFAULT '' COMMENT '操作人员',
  `dept_name`   VARCHAR(50)   DEFAULT '' COMMENT '部门名称',
  `oper_url`    VARCHAR(255)  DEFAULT '' COMMENT '请求URL',
  `oper_ip`     VARCHAR(128)  DEFAULT '' COMMENT '主机地址',
  `oper_location` VARCHAR(255) DEFAULT '' COMMENT '操作地点',
  `oper_param`  VARCHAR(2000) DEFAULT '' COMMENT '请求参数',
  `json_result` VARCHAR(2000) DEFAULT '' COMMENT '返回参数',
  `status`      TINYINT(1)    DEFAULT 0 COMMENT '操作状态 0-正常 1-异常',
  `error_msg`   VARCHAR(2000) DEFAULT '' COMMENT '错误消息',
  `oper_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `cost_time`   BIGINT(20)    DEFAULT 0 COMMENT '消耗时间(ms)',
  PRIMARY KEY (`oper_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- =======================================
-- 初始化数据
-- =======================================
INSERT INTO `sys_user` VALUES (1, 0, 'admin', '管理员', 'admin@cloud.com', '13800000000', '1', NULL, '21232f297a57a5a743894a0e4a801fc3', 0, '0', 1, NOW(), NULL, NULL, NULL, '超级管理员');
INSERT INTO `sys_user` VALUES (2, 0, 'test', '测试用户', 'test@cloud.com', '13800000001', '0', NULL, '21232f297a57a5a743894a0e4a801fc3', 0, '0', 1, NOW(), NULL, NULL, NULL, '测试用户');

INSERT INTO `sys_role` VALUES (1, '超级管理员', 'super_admin', 1, 0, '0', 1, NOW(), NULL, NULL, '系统超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通用户', 'user', 2, 0, '0', 1, NOW(), NULL, NULL, '普通用户');

INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
