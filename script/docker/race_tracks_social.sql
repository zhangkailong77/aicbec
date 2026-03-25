/*
 Navicat Premium Data Transfer

 Source Server         : aliyun-mysql
 Source Server Type    : MySQL
 Source Server Version : 80405
 Source Host           : 47.108.203.195:13306
 Source Schema         : cbec_data

 Target Server Type    : MySQL
 Target Server Version : 80405
 File Encoding         : 65001

 Date: 07/07/2025 18:44:40
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for race_tracks_social
-- ----------------------------
DROP TABLE IF EXISTS `race_tracks_social`;
CREATE TABLE `race_tracks_social`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '队伍id',
  `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业名称',
  `project_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公司名称',
  `project_leader` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '项目负责人',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '联系电话',
  `registration_form_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '报名表链接',
  `certificate_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业授权证明书',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `status` int(0) NOT NULL COMMENT '审核状态：0待审核，1审核通过，2不通过',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `country` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '国家',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of race_tracks_social
-- ----------------------------
INSERT INTO `race_tracks_social` VALUES (25, '2', '2', '2', '15808414608', '2', '2', '2025-07-07 17:06:02', 2, '2025-07-04 21:57:01', 'CN');
INSERT INTO `race_tracks_social` VALUES (27, '1', '1', '1', '15808414607', '1', '1', '2025-07-07 17:06:07', 0, '2025-07-04 21:50:49', 'CN');
INSERT INTO `race_tracks_social` VALUES (28, '132123', '12312', '1231231', '15808414605', '', '', '2025-07-07 17:06:13', 0, '2025-07-05 11:53:59', 'CN');
INSERT INTO `race_tracks_social` VALUES (29, '测试1', '156165', '大大', '18384059348', 'https://www.baidu.com', 'https://www.baidu.com', '2025-07-07 18:38:26', 0, '2025-07-07 18:38:26', 'CN');

SET FOREIGN_KEY_CHECKS = 1;
