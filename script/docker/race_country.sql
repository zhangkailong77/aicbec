/*
 Navicat Premium Data Transfer

 Source Server         : local-mysql
 Source Server Type    : MySQL
 Source Server Version : 80042
 Source Host           : localhost:3306
 Source Schema         : cbec_data

 Target Server Type    : MySQL
 Target Server Version : 80042
 File Encoding         : 65001

 Date: 07/07/2025 14:20:45
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for race_country
-- ----------------------------
DROP TABLE IF EXISTS `race_country`;
CREATE TABLE `race_country`  (
  `id` int(0) NOT NULL COMMENT 'id',
  `country_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '国家代码',
  `country_name_zh` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '国家中文名称',
  `country_name_en` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '国家英文名称',
  `dial_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话区号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of race_country
-- ----------------------------
INSERT INTO `race_country` VALUES (1, 'CN', '中国', 'China', '+86');
INSERT INTO `race_country` VALUES (2, 'TH', '泰国', 'Thailand', '+66');
INSERT INTO `race_country` VALUES (3, 'VN', '越南', 'Vietnam', '+84');
INSERT INTO `race_country` VALUES (4, 'MY', '马来西亚', 'Malaysia', '+60');

SET FOREIGN_KEY_CHECKS = 1;
