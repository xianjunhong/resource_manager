/*
 Navicat Premium Data Transfer

 Source Server         : loacalhost
 Source Server Type    : MySQL
 Source Server Version : 80012
 Source Host           : localhost:3306
 Source Schema         : xm_resource_manager

 Target Server Type    : MySQL
 Target Server Version : 80012
 File Encoding         : 65001

 Date: 01/08/2025 09:32:00
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码 (建议加密存储)',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色标识',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', 'admin', 'admin', NULL, 'ADMIN', NULL, NULL, '2025-07-30 19:35:12', '2025-07-30 21:38:23');

-- ----------------------------
-- Table structure for asset_allocation
-- ----------------------------
DROP TABLE IF EXISTS `asset_allocation`;
CREATE TABLE `asset_allocation`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `employee_id` int(10) NULL DEFAULT NULL COMMENT '员工ID',
  `asset_id` int(10) NULL DEFAULT NULL COMMENT '资产ID',
  `time` datetime NULL DEFAULT NULL COMMENT '申请时间 (改DATETIME)',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批状态',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批备注',
  `num` int(11) NULL DEFAULT 0 COMMENT '申请数量',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_employee_id`(`employee_id` ASC) USING BTREE,
  INDEX `idx_asset_id`(`asset_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '资产分配表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of asset_allocation
-- ----------------------------
INSERT INTO `asset_allocation` VALUES (1, 1, 3, '2025-07-31 20:43:15', '管理员审核拒绝', NULL, 1, '2025-07-31 20:43:16', '2025-08-01 08:21:50');
INSERT INTO `asset_allocation` VALUES (2, 1, 4, '2025-07-31 20:43:49', '主管审核通过，待管理员审核', NULL, 1, '2025-07-31 20:43:49', '2025-08-01 08:24:29');
INSERT INTO `asset_allocation` VALUES (3, 4, 3, '2025-08-01 08:46:37', '待主管审核', NULL, 1, '2025-08-01 08:46:38', '2025-08-01 08:46:38');

-- ----------------------------
-- Table structure for asset_catalog
-- ----------------------------
DROP TABLE IF EXISTS `asset_catalog`;
CREATE TABLE `asset_catalog`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `image` varchar(2550) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资产图片',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资产名称',
  `num` int(11) NULL DEFAULT 0 COMMENT '资产数量 (库存)',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '资产价格 (用DECIMAL精确)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '资产目录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of asset_catalog
-- ----------------------------
INSERT INTO `asset_catalog` VALUES (3, 'http://localhost:9090/files/1753959740506-DuolaA.jpg', '213', 20, 333.00, '2025-07-31 19:02:22', '2025-08-01 08:46:37');
INSERT INTO `asset_catalog` VALUES (4, 'http://localhost:9090/files/1753959821246-Snipaste_2025-07-27_11-46-50.png', '联想电脑', 31, 123.00, '2025-07-31 19:03:42', '2025-07-31 20:43:49');
INSERT INTO `asset_catalog` VALUES (5, 'http://localhost:9090/files/1753959830881-微信截图_20250727115153.png', '键盘', 21, 321.00, '2025-07-31 19:03:51', '2025-07-31 19:03:51');

-- ----------------------------
-- Table structure for department
-- ----------------------------
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '部门名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '部门描述',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of department
-- ----------------------------
INSERT INTO `department` VALUES (1, '技术部', '技术部', '2025-07-31 14:41:28', '2025-07-31 14:41:28');
INSERT INTO `department` VALUES (2, '财务部', '这是财务部', '2025-07-31 16:21:21', '2025-07-31 16:21:21');

-- ----------------------------
-- Table structure for employee
-- ----------------------------
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码 (建议加密)',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '身份/职位',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `department_id` int(11) NULL DEFAULT NULL COMMENT '部门ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '员工信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employee
-- ----------------------------
INSERT INTO `employee` VALUES (1, 'mt', '123', '1', NULL, 'USER', NULL, NULL, '员工', '2025-07-31 13:31:54', '2025-07-31 18:05:13', 1);
INSERT INTO `employee` VALUES (2, '1234', '123', '123', NULL, 'USER', NULL, NULL, '员工', '2025-07-31 13:38:02', '2025-07-31 21:57:42', 1);
INSERT INTO `employee` VALUES (3, '1222', '123', '1222', NULL, 'USER', NULL, NULL, '员工', '2025-07-31 13:48:42', '2025-07-31 21:57:43', 1);
INSERT INTO `employee` VALUES (4, 'xjh', '123', '12', NULL, 'USER', '17772168433', '1648323901@qq.com', '主管', '2025-07-31 13:58:55', '2025-07-31 21:57:39', 1);

-- ----------------------------
-- Table structure for financial
-- ----------------------------
DROP TABLE IF EXISTS `financial`;
CREATE TABLE `financial`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支出说明',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '支出金额 (DECIMAL)',
  `time` datetime NULL DEFAULT NULL COMMENT '支出时间',
  `department_id` int(11) NULL DEFAULT NULL COMMENT '支出部门ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_department_id`(`department_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '财务支出表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of financial
-- ----------------------------
INSERT INTO `financial` VALUES (1, '买电脑', 200.00, '2025-07-25 00:00:00', 1, '2025-07-31 17:16:03', '2025-07-31 17:16:03');
INSERT INTO `financial` VALUES (3, '洗脚', 2321.00, '2025-07-23 00:00:00', 2, '2025-07-31 17:30:41', '2025-07-31 17:30:41');

-- ----------------------------
-- Table structure for holiday
-- ----------------------------
DROP TABLE IF EXISTS `holiday`;
CREATE TABLE `holiday`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请假理由 (改名避免歧义)',
  `employee_id` int(11) NULL DEFAULT NULL COMMENT '员工ID',
  `start_date` datetime NULL DEFAULT NULL COMMENT '开始日期',
  `end_date` datetime NULL DEFAULT NULL COMMENT '结束日期',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批状态',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批说明',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_employee_id`(`employee_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '请假审批表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of holiday
-- ----------------------------
INSERT INTO `holiday` VALUES (1, NULL, 4, '2025-08-06 00:00:00', '2025-08-09 00:00:00', '待主管审核', NULL, '2025-08-01 09:19:46', '2025-08-01 09:19:46');
INSERT INTO `holiday` VALUES (2, '玩', 4, '2025-08-04 00:00:00', '2025-08-08 00:00:00', '管理员审核拒绝', '滚', '2025-08-01 09:21:24', '2025-08-01 09:23:05');

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '内容 (用TEXT支持长文本)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '公告信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (1, '123', '再次更新123', '2025-07-30 21:38:32', '2025-07-31 09:20:00');
INSERT INTO `notice` VALUES (2, '这是掉厕所', '这是厕所', '2025-07-31 08:34:14', '2025-07-31 08:34:14');
INSERT INTO `notice` VALUES (11, '新的一天开始了', '开始了', '2025-07-31 10:26:25', '2025-07-31 17:31:43');
INSERT INTO `notice` VALUES (12, '赶紧学吧', '为了挣钱啊', '2025-07-31 10:26:26', '2025-07-31 17:31:57');

-- ----------------------------
-- Table structure for salary
-- ----------------------------
DROP TABLE IF EXISTS `salary`;
CREATE TABLE `salary`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `employee_id` int(11) NULL DEFAULT NULL COMMENT '员工ID',
  `base_salary` decimal(10, 2) NULL DEFAULT NULL COMMENT '基础薪资',
  `bonus` decimal(10, 2) NULL DEFAULT NULL COMMENT '奖金',
  `deduction` decimal(10, 2) NULL DEFAULT NULL COMMENT '扣除金额',
  `net_salary` decimal(10, 2) NULL DEFAULT NULL COMMENT '净工资',
  `pay_date` datetime NULL DEFAULT NULL COMMENT '支付时间',
  `start_date` datetime NULL DEFAULT NULL COMMENT '开始时间',
  `end_date` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_employee_id`(`employee_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '薪资信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of salary
-- ----------------------------
INSERT INTO `salary` VALUES (1, 1, 123.00, 21.00, 3.00, 141.00, '2025-07-03 00:00:00', '2025-07-11 00:00:00', '2025-07-25 00:00:00', '121', '2025-07-31 17:51:11', '2025-07-31 17:51:11');

SET FOREIGN_KEY_CHECKS = 1;
