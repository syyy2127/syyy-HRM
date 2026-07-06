/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3307
 Source Server Type    : MySQL
 Source Server Version : 80042
 Source Host           : localhost:3307
 Source Schema         : personnel

 Target Server Type    : MySQL
 Target Server Version : 80042
 File Encoding         : 65001

 Date: 06/07/2026 12:13:32
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_employee
-- ----------------------------
DROP TABLE IF EXISTS `sys_employee`;
CREATE TABLE `sys_employee`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `employee_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '员工名称',
  `sex` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '性别',
  `birth` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '出生日期',
  `id_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '身份证号',
  `marital_status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '婚姻状态 (0未婚，1已婚)',
  `nation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '民族',
  `politic_counterance` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '政治面貌',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '电话',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '地址',
  `dept_id` int(0) DEFAULT NULL COMMENT '部门Id',
  `position_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '职位',
  `academic_title` int(0) DEFAULT NULL COMMENT '职称',
  `educational_background` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '教育背景',
  `school` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '毕业学校',
  `entry_time` datetime(0) DEFAULT NULL COMMENT '入职时间',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Employee information table' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_employee
-- ----------------------------
INSERT INTO `sys_employee` VALUES (1, '张三', '男', '1985-05-15', '110105198505150012', '已婚', '汉族', '中共党员', 'zhangsan@company.com', '13800138001', '北京市朝阳区建国路88号', 1, '人力资源经理', 1, '硕士', '北京大学', '2010-08-15 09:00:00', '在职');
INSERT INTO `sys_employee` VALUES (2, '李四', '女', '1990-11-22', '110105199011220023', '未婚', '汉族', '群众', 'lisi@company.com', '13800138002', '北京市海淀区中关村大街1号', 3, '高级软件工程师', 2, '本科', '清华大学', '2015-07-01 09:00:00', '在职');
INSERT INTO `sys_employee` VALUES (3, '王五', '男', '1988-03-10', '110105198803100034', '已婚', '回族', '中共党员', 'wangwu@company.com', '13800138003', '上海市浦东新区张江高科技园区', 3, '技术总监', 3, '博士', '复旦大学', '2012-05-20 09:00:00', '在职');
INSERT INTO `sys_employee` VALUES (4, '赵六', '女', '1992-07-18', '110105199207180045', '未婚', '汉族', '共青团员', 'zhaoliu@company.com', '13800138004', '广州市天河区珠江新城', 4, '市场专员', 0, '本科', '中山大学', '2018-09-10 09:00:00', '在职');
INSERT INTO `sys_employee` VALUES (5, '钱七', '男', '1983-09-25', '110105198309250056', '已婚', '满族', '中共党员', 'qianqi@company.com', '13800138005', '深圳市南山区科技园', 2, '财务主管', 2, '硕士', '中国人民大学', '2009-03-15 09:00:00', '在职');

-- ----------------------------
-- Table structure for sys_permission
-- ----------------------------
DROP TABLE IF EXISTS `sys_permission`;
CREATE TABLE `sys_permission`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `permission_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '名称',
  `perms` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '权限标识',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'url',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '状态（0、目录，1、菜单、2按钮）',
  `pid` int(0) DEFAULT NULL COMMENT '父级id',
  `deleted` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '删除标识',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) DEFAULT NULL COMMENT '更新时间',
  `create_by` int(0) DEFAULT NULL COMMENT '创建者',
  `update_by` int(0) DEFAULT NULL COMMENT '更新者',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Permission table' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_permission
-- ----------------------------
INSERT INTO `sys_permission` VALUES (1, '系统管理', 'system', '/system', '1', 1, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (2, '用户管理', 'system:user', '/system/user', '1', 1, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (3, '角色管理', 'system:role', '/system/role', '1', 1, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (4, '权限管理', 'system:permission', '/system/permission', '1', 1, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (5, '员工管理', 'personnel:employee', '/personnel/employee', '1', 1, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (6, '部门管理', 'personnel:dept', '/personnel/dept', '1', 0, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (7, '查看员工', 'employee:view', '/employee/view', '1', 5, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (8, '编辑员工', 'employee:edit', '/employee/edit', '1', 5, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (9, '查看部门', 'dept:view', '/dept/view', '1', 6, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (10, '编辑部门', 'dept:edit', '/dept/edit', '1', 6, '0', '2025-06-29 09:02:14', '2025-06-29 09:02:14', 1, 1);
INSERT INTO `sys_permission` VALUES (11, '查看个人信息', 'info:view', '/info/view', '1', 1, '0', '2025-07-01 15:51:19', '2025-07-01 15:51:22', 1, 1);
INSERT INTO `sys_permission` VALUES (12, '编辑个人信息', 'info:edit', '/info/edit', '1', 1, '0', '2025-07-01 15:52:22', '2025-07-01 15:52:24', 1, 1);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `role_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '角色状态',
  `deleted` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '删除状态',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) DEFAULT NULL COMMENT '更新时间',
  `create_by` int(0) DEFAULT NULL COMMENT '创建者',
  `update_by` int(0) DEFAULT NULL COMMENT '更新者',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Role table' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '系统管理员', '1', '0', '2025-06-29 09:02:00', '2025-06-29 09:02:00', 1, 1);
INSERT INTO `sys_role` VALUES (2, '部门经理', '1', '0', '2025-06-29 09:02:00', '2025-06-29 09:02:00', 1, 1);
INSERT INTO `sys_role` VALUES (3, '普通员工', '1', '0', '2025-06-29 09:02:00', '2025-06-29 09:02:00', 1, 1);

-- ----------------------------
-- Table structure for sys_role_permission
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_permission`;
CREATE TABLE `sys_role_permission`  (
  `id` int(0) NOT NULL AUTO_INCREMENT,
  `role_id` int(0) NOT NULL COMMENT '角色ID',
  `permission_id` int(0) NOT NULL COMMENT '权限ID',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `create_by` int(0) DEFAULT NULL COMMENT '创建人',
  `update_by` int(0) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_role_permission`(`role_id`, `permission_id`) USING BTREE,
  INDEX `fk_role_permission_permission`(`permission_id`) USING BTREE,
  CONSTRAINT `fk_role_permission_permission` FOREIGN KEY (`permission_id`) REFERENCES `sys_permission` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_role_permission_role` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色权限关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_permission
-- ----------------------------
INSERT INTO `sys_role_permission` VALUES (1, 1, 2, '2025-07-01 15:59:40', '2025-07-02 16:34:13', 1, 2);
INSERT INTO `sys_role_permission` VALUES (2, 1, 3, '2025-07-01 16:00:02', '2025-07-01 16:00:02', 1, 1);
INSERT INTO `sys_role_permission` VALUES (3, 1, 4, '2025-07-01 16:00:16', '2025-07-01 16:00:16', 1, 1);
INSERT INTO `sys_role_permission` VALUES (4, 1, 5, '2025-07-01 16:00:27', '2025-07-01 16:00:27', 1, 1);
INSERT INTO `sys_role_permission` VALUES (5, 1, 6, '2025-07-01 16:00:39', '2025-07-01 16:00:39', 1, 1);
INSERT INTO `sys_role_permission` VALUES (6, 2, 5, '2025-07-01 16:01:26', '2025-07-01 16:01:26', 1, 1);
INSERT INTO `sys_role_permission` VALUES (7, 2, 9, '2025-07-01 16:01:36', '2025-07-01 16:01:36', 1, 1);
INSERT INTO `sys_role_permission` VALUES (8, 3, 7, '2025-07-01 16:02:01', '2025-07-01 16:02:01', 1, 1);
INSERT INTO `sys_role_permission` VALUES (9, 3, 9, '2025-07-01 16:02:13', '2025-07-01 16:02:13', 1, 1);
INSERT INTO `sys_role_permission` VALUES (10, 3, 11, '2025-07-01 16:02:26', '2025-07-01 16:02:26', 1, 1);
INSERT INTO `sys_role_permission` VALUES (11, 3, 12, '2025-07-01 16:02:39', '2025-07-01 16:02:39', 1, 1);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `role_id` int(0) DEFAULT NULL COMMENT '用户id',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '角色名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '密码',
  `salet` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '加密',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) DEFAULT NULL COMMENT '更新时间',
  `create_by` int(0) DEFAULT NULL COMMENT '创建者',
  `update_by` int(0) DEFAULT NULL COMMENT '更新者',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '用户状态',
  `deleted` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '删除标识',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'User table' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '123456', '2025-06-29 09:02:05', '2025-06-29 09:02:05', 1, 1, '1', '0', '系统管理员账号');
INSERT INTO `sys_user` VALUES (2, 2, 'zhangsan', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '123456', '2025-06-29 09:02:05', '2025-06-29 09:02:05', 1, 1, '1', '0', '人力资源经理');
INSERT INTO `sys_user` VALUES (3, 3, '李四', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '123456', '2025-06-29 09:02:05', '2025-06-29 09:02:05', 1, 1, '1', '0', '高级软件工程师');
INSERT INTO `sys_user` VALUES (4, 1, 'admin2', '$2a$10$I5lw4F4HPmZDZV.A86mhmetZUr6SBhz6RYq6rHkTAd2llfuTfkzFy', '123456', '2025-06-30 21:36:20', '2025-06-30 21:36:26', 1, 1, '1', '0', '系统管理员账号');
INSERT INTO `sys_user` VALUES (8, 2, 'syyy', '$2a$10$CNqB9SAlWbZFDBtGZ8ozsuKKTVXAkvpojVA8RPKnRHOtsy22W0DF6', '123456', '2025-07-01 19:36:09', '2025-07-01 19:36:12', 1, 1, '1', '0', '');
INSERT INTO `sys_user` VALUES (11, 3, '王五', '$2a$10$fbBw.e4XbCfmZRLwLrTa6O6BwZmGKkzZpjeziHUQwCb1D0vR8xLdi', NULL, NULL, NULL, NULL, NULL, '1', NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` int(0) DEFAULT NULL,
  `role_id` int(0) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'User-role relationship table' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2, 2);
INSERT INTO `sys_user_role` VALUES (3, 3, 3);
INSERT INTO `sys_user_role` VALUES (4, 4, 4);
INSERT INTO `sys_user_role` VALUES (5, 5, 5);

-- ----------------------------
-- Table structure for t_dept
-- ----------------------------
DROP TABLE IF EXISTS `t_dept`;
CREATE TABLE `t_dept`  (
  `id` int(0) NOT NULL AUTO_INCREMENT,
  `dept_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '部门名称',
  `dept_loc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '部门位置',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_dept
-- ----------------------------
INSERT INTO `t_dept` VALUES (1, '人力资源部', '北京总部5楼');
INSERT INTO `t_dept` VALUES (2, '财务部', '北京总部2楼');
INSERT INTO `t_dept` VALUES (3, '技术研发部', '上海分公司5楼');
INSERT INTO `t_dept` VALUES (4, '市场营销部', '广州分公司1楼');
INSERT INTO `t_dept` VALUES (5, '客户服务部', '深圳分公司3楼');
INSERT INTO `t_dept` VALUES (13, '后勤部', '深圳分公司2楼');

SET FOREIGN_KEY_CHECKS = 1;
