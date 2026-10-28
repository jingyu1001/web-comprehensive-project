/*
MySQL Data Transfer
Source Host: localhost
Source Database: neuicharge
Target Host: localhost
Target Database: neuicharge
Date: 2024/1/17 10:04:46
*/

SET FOREIGN_KEY_CHECKS=0;
-- ----------------------------
-- Table structure for charge_order
-- ----------------------------
DROP TABLE IF EXISTS `charge_order`;
CREATE TABLE `charge_order` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_code` varchar(45) NOT NULL,
  `user_id` bigint NOT NULL,
  `station_id` bigint NOT NULL,
  `pile_id` bigint NOT NULL,
  `start_at` datetime DEFAULT NULL,
  `stop_at` datetime DEFAULT NULL,
  `state` int NOT NULL,
  `price` decimal(10,2) DEFAULT '0.00',
  `create_at` datetime DEFAULT NULL,
  `update_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `order_code` (`order_code`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Table structure for manager
-- ----------------------------
DROP TABLE IF EXISTS `manager`;
CREATE TABLE `manager` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Table structure for pile
-- ----------------------------
DROP TABLE IF EXISTS `pile`;
CREATE TABLE `pile` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `station_id` bigint NOT NULL,
  `state` int NOT NULL,
  `create_at` datetime DEFAULT NULL,
  `update_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `code` (`code`,`station_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Table structure for station
-- ----------------------------
DROP TABLE IF EXISTS `station`;
CREATE TABLE `station` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `address` varchar(255) NOT NULL,
  `coordinate` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '位置坐标',
  `create_at` datetime DEFAULT NULL,
  `update_at` datetime DEFAULT NULL,
  `price_rer_hour` decimal(10,2) NOT NULL COMMENT '充电价格',
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `mobile_phone` varchar(45) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `avatar_img` varchar(45) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `nickname` varchar(45) NOT NULL,
  `create_at` datetime DEFAULT NULL,
  `update_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `passport` (`mobile_phone`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Table structure for user_wallet
-- ----------------------------
DROP TABLE IF EXISTS `user_wallet`;
CREATE TABLE `user_wallet` (
  `user_id` bigint NOT NULL,
  `balance` decimal(10,2) NOT NULL,
  `create_at` datetime DEFAULT NULL,
  `update_at` datetime DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records 
-- ----------------------------
INSERT INTO `charge_order` VALUES ('1', '202305111249-8745', '1', '1', '1', '2023-11-27 15:04:37', '2023-11-27 15:49:33', '1', '1.00', '2023-11-27 15:04:37', '2023-11-27 15:04:37');
INSERT INTO `charge_order` VALUES ('2', '202305150133-6666', '1', '1', '1', '2023-11-27 15:04:37', '2023-11-27 15:04:37', '1', '1.00', '2023-11-27 15:04:37', '2023-11-27 15:04:37');
INSERT INTO `charge_order` VALUES ('3', '202305161253-6666', '2', '2', '1', '2023-11-27 15:04:37', '2023-11-27 15:04:37', '1', '1.00', '2023-11-27 15:04:37', '2023-11-27 15:04:37');
INSERT INTO `charge_order` VALUES ('4', '202305150133-6677', '1', '1', '1', '2023-11-27 15:00:12', '2023-11-27 15:30:12', '1', '12.00', '2023-12-16 16:58:58', '2023-12-16 16:59:00');
INSERT INTO `charge_order` VALUES ('5', '202305150133-6281', '2', '1', '1', '2023-12-26 16:09:40', '2023-12-26 17:25:00', '1', '135.83', '2023-12-26 10:23:40', '2023-12-26 10:23:40');
INSERT INTO `charge_order` VALUES ('6', '202305150133-8374', '1', '1', '1', '2023-12-26 16:49:14', '2023-12-26 17:25:35', '1', '56.28', '2023-12-26 16:49:14', '2023-12-26 16:49:14');
INSERT INTO `charge_order` VALUES ('7', '202305150133-8138', '1', '1', '1', '2023-12-27 09:42:22', '2023-12-27 09:42:00', '1', '0.30', '2023-12-27 09:42:22', '2023-12-27 09:42:22');
INSERT INTO `charge_order` VALUES ('8', '202305150133-8646', '1', '1', '1', '2023-12-27 10:16:00', '2023-12-27 10:16:00', '1', '0.89', '2023-12-27 10:16:00', '2023-12-27 10:16:00');
INSERT INTO `charge_order` VALUES ('9', '202305150133-2737', '1', '2', '4', '2023-12-27 10:34:20', '2023-12-27 10:34:00', '1', '0.60', '2023-12-27 10:34:20', '2023-12-27 10:34:20');
INSERT INTO `charge_order` VALUES ('10', '202305150133-1194', '1', '1', '1', '2023-12-27 10:39:10', '2023-12-27 10:39:00', '1', '0.61', '2023-12-27 10:39:10', '2023-12-27 10:39:10');
INSERT INTO `charge_order` VALUES ('11', '202305150133-1095', '1', '1', '2', '2023-12-27 10:44:29', '2023-12-27 10:44:00', '1', '0.61', '2023-12-27 10:44:29', '2023-12-27 10:44:29');
INSERT INTO `charge_order` VALUES ('12', '202305150133-7817', '1', '2', '4', '2023-12-27 10:59:52', '2023-12-27 11:00:00', '1', '1.49', '2023-12-27 10:59:52', '2023-12-27 10:59:52');
INSERT INTO `charge_order` VALUES ('13', '202305150133-9371', '1', '2', '4', '2023-12-27 11:06:17', '2023-12-27 11:07:00', '1', '2.92', '2023-12-27 11:06:17', '2023-12-27 11:06:17');
INSERT INTO `charge_order` VALUES ('14', '202305150133-4584', '1', '2', '4', '2023-12-27 11:08:13', '2023-12-27 11:12:00', '1', '7.79', '2023-12-27 11:08:13', '2023-12-27 11:08:13');
INSERT INTO `charge_order` VALUES ('15', '202305150133-1122', '1', '1', '2', '2023-12-27 13:52:54', '2023-12-27 13:53:00', '1', '0.54', '2023-12-27 13:52:54', '2023-12-27 13:52:54');
INSERT INTO `charge_order` VALUES ('16', '202305150133-2697', '1', '1', '2', '2023-12-27 13:53:32', '2023-12-27 13:53:00', '1', '0.31', '2023-12-27 13:53:32', '2023-12-27 13:53:32');
INSERT INTO `charge_order` VALUES ('17', '202305150133-7441', '1', '1', '2', '2023-12-27 14:27:27', '2023-12-27 14:34:00', '1', '11.63', '2023-12-27 14:27:27', '2023-12-27 14:27:27');
INSERT INTO `manager` VALUES ('1', '张三', '123');
INSERT INTO `manager` VALUES ('2', '刘月鸣', '135');
INSERT INTO `pile` VALUES ('1', '01', '1', '1', '2023-11-27 00:00:00', '2023-11-27 00:00:00');
INSERT INTO `pile` VALUES ('2', '02', '1', '0', '2023-11-27 00:00:00', '2023-11-27 00:00:00');
INSERT INTO `pile` VALUES ('3', '03', '1', '2', '2023-11-27 15:04:54', '2024-01-16 00:00:00');
INSERT INTO `pile` VALUES ('4', '001', '2', '0', '2023-12-07 00:00:00', '2023-12-07 00:00:00');
INSERT INTO `pile` VALUES ('5', '002', '2', '0', '2023-12-12 17:01:21', '2023-12-12 17:01:24');
INSERT INTO `pile` VALUES ('6', '01', '3', '0', '2023-12-12 17:01:42', '2023-12-12 17:01:44');
INSERT INTO `pile` VALUES ('7', '001', '5', '0', '2024-01-16 00:00:00', '2024-01-16 00:00:00');
INSERT INTO `pile` VALUES ('8', '0001', '6', '0', '2024-01-16 00:00:00', '2024-01-16 00:00:00');
INSERT INTO `station` VALUES ('1', '云快充充电站(福安顺站)', '白各庄新村大酒店南100米', '116.363527,40.11513', '2023-11-27 15:04:54', '2023-11-27 15:04:54', '1.60');
INSERT INTO `station` VALUES ('2', '特来电充电站(通州服务站)', '北京市通州区宋庄镇邢各庄村南高菜路 ', '116.744848,39.93829', '2023-11-27 15:04:54', '2023-11-27 15:04:54', '1.40');
INSERT INTO `station` VALUES ('3', '特来电充电站(北京通州区胡各庄新村)', '北京市通州区胡各庄南街118号', '116.740164,39.915675', '2023-11-27 15:04:54', '2023-11-27 15:04:54', '1.50');
INSERT INTO `station` VALUES ('4', '华商三优充电站(西集镇优易充)', '北京市通州区西集镇创益东路9号', '116.885187,39.815952', '2023-11-27 15:41:26', '2023-11-27 15:41:37', '1.60');
INSERT INTO `station` VALUES ('5', '云快充充电站（福安站)', '北京市朝阳区', '116.70778,39.94014', '2024-01-03 00:00:00', '2024-01-03 00:00:00', '1.40');
INSERT INTO `station` VALUES ('6', '云快充充电站（平安站)', '北京市海淀区', '116.70778,39.94014', '2024-01-03 00:00:00', '2024-01-03 00:00:00', '1.50');
INSERT INTO `user` VALUES ('1', '13312345123', 'touxiang02.jpg', '东小萌', '2023-11-27 15:04:54', '2023-11-27 15:04:54');
INSERT INTO `user` VALUES ('2', '13866678901', 'touxiang01.jpg', '东软萌', '2023-11-27 15:04:54', '2023-11-27 15:04:54');
INSERT INTO `user` VALUES ('4', '13877889900', 'touxiang01.jpg', '东软教育', '2023-12-20 08:45:22', '2023-12-22 14:17:03');
INSERT INTO `user` VALUES ('5', '13877889901', 'touxiang02.jpg', '未设置昵称', '2023-12-20 09:43:05', null);
INSERT INTO `user` VALUES ('6', '13877889902', 'touxiang02.jpg', '未设置昵称', '2023-12-20 09:45:03', null);
INSERT INTO `user` VALUES ('7', '13877889903', 'touxiang02.jpg', '未设置昵称', '2023-12-20 14:04:42', null);
INSERT INTO `user` VALUES ('8', '13877889904', 'touxiang02.jpg', '未设置昵称', '2023-12-21 15:11:58', null);
INSERT INTO `user` VALUES ('9', '13877889905', 'touxiang02.jpg', '未设置昵称', '2023-12-21 15:42:47', null);
INSERT INTO `user_wallet` VALUES ('1', '82.71', '2023-11-27 15:04:37', '2023-12-27 14:34:51');
INSERT INTO `user_wallet` VALUES ('2', '100.00', '2023-11-27 15:04:37', '2023-12-26 11:07:20');
INSERT INTO `user_wallet` VALUES ('4', '120.65', '2023-12-22 10:15:37', '2023-12-22 15:46:08');
INSERT INTO `user_wallet` VALUES ('5', '0.00', '2023-12-21 15:10:42', '2023-12-21 15:10:42');
INSERT INTO `user_wallet` VALUES ('6', '0.00', '2023-12-21 15:32:15', '2023-12-21 15:32:15');
INSERT INTO `user_wallet` VALUES ('7', '0.00', '2023-12-21 15:41:30', '2023-12-21 15:41:30');
INSERT INTO `user_wallet` VALUES ('8', '0.00', '2023-12-21 15:11:58', '2023-12-21 15:11:58');
INSERT INTO `user_wallet` VALUES ('9', '0.00', '2023-12-21 15:42:47', '2023-12-21 15:42:47');
INSERT INTO `user_wallet` VALUES ('10', '0.00', '2023-12-27 10:23:12', '2023-12-27 10:23:12');
