/*
 Navicat Premium Dump SQL

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80200 (8.2.0)
 Source Host           : localhost:3306
 Source Schema         : aging_community_service

 Target Server Type    : MySQL
 Target Server Version : 80200 (8.2.0)
 File Encoding         : 65001

 Date: 08/04/2026 20:16:37
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for activity
-- ----------------------------
DROP TABLE IF EXISTS `activity`;
CREATE TABLE `activity`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `create_time` datetime(6) NULL DEFAULT NULL,
  `current_participants` int NULL DEFAULT NULL COMMENT '当前报名人数',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '活动描述',
  `end_time` datetime(6) NOT NULL COMMENT '结束时间',
  `location` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动地点',
  `max_participants` int NULL DEFAULT NULL COMMENT '最大参与人数',
  `organizer` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组织者',
  `start_time` datetime(6) NOT NULL COMMENT '开始时间',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态（报名中/已满/进行中/已结束/已取消）',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动名称',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动类型',
  `update_time` datetime(6) NULL DEFAULT NULL,
  `view_count` int NULL DEFAULT NULL COMMENT '浏览次数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 32 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '社区活动表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of activity
-- ----------------------------
INSERT INTO `activity` VALUES (1, '13800000010', '2026-04-01 09:00:00.000000', 24, '特邀陈氏太极拳第十二代传人王师傅来社区授课，面向社区中老年居民开展为期一个月的太极拳教学。课程从基础站桩和呼吸吐纳开始，逐步教授二十四式简化太极拳。适合零基础学员参加，帮助大家强身健体，改善平衡能力。', '2026-04-15 08:30:00.000000', '社区文化活动中心一楼广场', 30, '阳光社区服务中心', '2026-04-15 07:00:00.000000', '报名中', '春季社区太极拳教学班', '文体活动', '2026-04-06 21:19:56.482883', 156);
INSERT INTO `activity` VALUES (2, '13800000011', '2026-04-05 10:00:00.000000', 40, '邀请市中心医院心内科李主任和内分泌科张医生，为社区老年居民讲解高血压和糖尿病的日常防控知识，包括合理用药、饮食调节、运动方式选择等。讲座后设有现场义诊环节，居民可免费测量血压和血糖。', '2026-04-20 16:30:00.000000', '社区卫生服务站二楼报告厅', 50, '社区卫生服务站', '2026-04-20 14:00:00.000000', '报名中', '高血压与糖尿病防控知识讲座', '健康讲座', '2026-04-08 18:45:00.669213', 89);
INSERT INTO `activity` VALUES (3, '13800000012', '2026-04-03 14:00:00.000000', 17, '为弘扬中华民族敬老爱老传统美德，社区现面向全体居民招募邻里互助志愿者。志愿者将定期探访社区独居老人和高龄老人，提供陪伴聊天、协助购物、代缴水电费等帮助。社区将为志愿者颁发服务证书，并定期组织培训活动。', '2026-04-25 11:00:00.000000', '社区党群服务中心', 20, '社区居委会', '2026-04-25 09:00:00.000000', '报名中', '社区邻里互助志愿队招募', '志愿公益', '2026-04-06 21:20:39.673555', 67);
INSERT INTO `activity` VALUES (4, '13800000013', '2026-03-28 09:00:00.000000', 15, '社区老年大学新学期书法兴趣班正式开班，由退休书法教师孙老师执教。课程教授楷书和行书基础，每周四下午上课。学员需自备毛笔和墨汁，宣纸由社区提供。欢迎对书法感兴趣的老友报名参加。', '2026-04-10 16:00:00.000000', '社区文化活动中心三楼书法室', 15, '社区老年大学', '2026-04-10 14:00:00.000000', '进行中', '老年书法兴趣班开班', '兴趣学习', '2026-04-10 13:50:00.000000', 42);
INSERT INTO `activity` VALUES (5, '13800000014', '2026-03-15 10:00:00.000000', 40, '组织社区中老年居民前往市郊樱花公园进行春游踏青活动。活动内容包括赏花拍照、户外趣味游戏、野餐交流等。社区统一安排大巴车接送，午餐自理。请穿着舒适的运动鞋和衣物。', '2026-03-28 17:00:00.000000', '市郊樱花公园（统一乘车出发）', 40, '阳光社区居委会', '2026-03-28 08:30:00.000000', '报名中', '社区春季踏青赏花活动', '社交联谊', '2026-04-07 15:06:25.510396', 234);
INSERT INTO `activity` VALUES (6, '13800000015', '2026-04-06 09:30:00.000000', 1, '为丰富社区老年居民的业余文化生活，增进邻里感情，社区将举办棋牌友谊赛。比赛项目包括象棋、围棋和扑克牌。设有优胜奖和参与奖，欢迎社区棋牌爱好者踊跃报名。', '2026-05-01 17:00:00.000000', '社区老年活动中心棋牌室', 32, '社区文体部', '2026-05-01 09:00:00.000000', '报名中', '社区棋牌友谊赛', '文体活动', '2026-04-07 15:05:25.636424', 0);

-- ----------------------------
-- Table structure for activity_registration
-- ----------------------------
DROP TABLE IF EXISTS `activity_registration`;
CREATE TABLE `activity_registration`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `activity_id` bigint NOT NULL COMMENT '活动ID',
  `create_time` datetime(6) NULL DEFAULT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态（已报名/已取消/已签到）',
  `update_time` datetime(6) NULL DEFAULT NULL,
  `user_id` bigint NOT NULL COMMENT '报名用户ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '活动报名记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of activity_registration
-- ----------------------------
INSERT INTO `activity_registration` VALUES (1, 1, '2026-04-06 11:21:52.961221', '已报名', '2026-04-06 11:21:52.961221', 4);
INSERT INTO `activity_registration` VALUES (2, 3, '2026-04-06 16:30:51.069837', '已报名', '2026-04-06 16:30:51.070841', 4);
INSERT INTO `activity_registration` VALUES (3, 1, '2026-04-06 21:19:56.465315', '已报名', '2026-04-06 21:19:56.465315', 5);
INSERT INTO `activity_registration` VALUES (4, 3, '2026-04-06 21:20:39.665524', '已报名', '2026-04-06 21:20:39.665524', 6);
INSERT INTO `activity_registration` VALUES (5, 2, '2026-04-06 21:20:45.521940', '已报名', '2026-04-06 21:20:45.521940', 6);
INSERT INTO `activity_registration` VALUES (6, 6, '2026-04-07 15:05:25.625424', '已报名', '2026-04-07 15:05:25.626423', 5);
INSERT INTO `activity_registration` VALUES (7, 2, '2026-04-08 18:45:00.660668', '已报名', '2026-04-08 18:45:00.660668', 4);

-- ----------------------------
-- Table structure for appointment
-- ----------------------------
DROP TABLE IF EXISTS `appointment`;
CREATE TABLE `appointment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `appointment_date` date NOT NULL COMMENT '预约日期',
  `reason` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '预约原因',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态（待确认/已确认/已完成/已取消）',
  `time_slot` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '预约时段',
  `doctor_id` bigint NOT NULL COMMENT '医生用户ID',
  `patient_id` bigint NOT NULL COMMENT '患者用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FK3sxvfdbbj39l5m9iamlbvsb91`(`doctor_id` ASC) USING BTREE,
  INDEX `FKm0fb8ss9hcp2qndp9bwc3ve5q`(`patient_id` ASC) USING BTREE,
  CONSTRAINT `FK3sxvfdbbj39l5m9iamlbvsb91` FOREIGN KEY (`doctor_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKm0fb8ss9hcp2qndp9bwc3ve5q` FOREIGN KEY (`patient_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '预约挂号表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of appointment
-- ----------------------------
INSERT INTO `appointment` VALUES (4, '2026-04-07', '头疼', 'completed', '上午', 2, 4);
INSERT INTO `appointment` VALUES (5, '2026-04-07', '感冒了', 'completed', '上午', 2, 5);
INSERT INTO `appointment` VALUES (16, '2026-03-20', '头晕乏力，想中医调理', 'completed', '下午', 22, 4);
INSERT INTO `appointment` VALUES (17, '2026-03-25', '胸口闷，复查心脏', 'completed', '上午', 21, 5);
INSERT INTO `appointment` VALUES (18, '2026-04-01', '膝盖疼痛加重，走路困难', 'completed', '上午', 23, 6);
INSERT INTO `appointment` VALUES (20, '2026-04-05', '近期记忆力下降明显，想做个认知评估', 'confirmed', '上午', 24, 4);
INSERT INTO `appointment` VALUES (21, '2026-04-08', '腰背酸痛，怀疑骨质疏松加重', 'confirmed', '下午', 23, 5);
INSERT INTO `appointment` VALUES (22, '2026-04-10', '血压波动较大，想调整用药方案', 'confirmed', '上午', 21, 6);
INSERT INTO `appointment` VALUES (25, '2026-03-10', '头晕失眠，想咨询神经系统问题', 'completed', '下午', 3, 6);
INSERT INTO `appointment` VALUES (27, '2026-04-06', '看看身体不舒服', 'pending', '上午', 21, 4);
INSERT INTO `appointment` VALUES (28, '2026-04-06', '预约', 'pending', '上午', 24, 4);
INSERT INTO `appointment` VALUES (29, '2026-04-06', '预约', 'completed', '下午', 2, 5);
INSERT INTO `appointment` VALUES (30, '2026-04-07', '看病', 'pending', '上午', 21, 5);
INSERT INTO `appointment` VALUES (31, '2026-04-07', '不舒服', 'pending', '下午', 23, 6);
INSERT INTO `appointment` VALUES (36, '2026-04-08', '头疼', 'completed', '下午', 2, 4);

-- ----------------------------
-- Table structure for doctor_info
-- ----------------------------
DROP TABLE IF EXISTS `doctor_info`;
CREATE TABLE `doctor_info`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `department` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属科室',
  `gender` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '性别',
  `introduction` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '个人简介',
  `specialty` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '擅长领域',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职称',
  `work_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '工作电话',
  `work_years` int NULL DEFAULT NULL COMMENT '从业年限',
  `user_id` bigint NOT NULL COMMENT '关联用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK8op3cdixoyupplelnwisevhhy`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FK2tvpxlo265iuktukfrxri10na` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医生信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of doctor_info
-- ----------------------------
INSERT INTO `doctor_info` VALUES (2, '心血管内科', '男', '从事心血管内科临床工作十余年，擅长冠心病、高血压、心律失常等常见心血管疾病的诊治，曾在省级医院进修两年，临床经验丰富。', '冠心病、高血压、心律失常', '副主任医师', '0571-88012301', 15, 21);
INSERT INTO `doctor_info` VALUES (3, '中医科', '女', '专注中医康复领域，擅长运用针灸、推拿等中医传统疗法治疗脑卒中后遗症、颈肩腰腿痛等疾病，注重中西医结合康复方案。', '脑卒中康复、颈肩腰腿痛、针灸推拿', '主治医师', '0571-88012302', 8, 22);
INSERT INTO `doctor_info` VALUES (4, '骨科', '男', '骨科副主任医师，专注于老年骨质疏松症、关节置换术后的康复治疗，对老年人骨折的微创治疗有深入研究。', '骨质疏松、关节置换、老年骨折微创治疗', '主任医师', '0571-88012303', 22, 23);
INSERT INTO `doctor_info` VALUES (5, '神经内科', '女', '神经内科主治医师，擅长帕金森病、阿尔茨海默病等老年神经退行性疾病的早期诊断与规范化治疗，关注老年人认知功能评估。', '帕金森病、阿尔茨海默病、认知功能障碍', '主治医师', '0571-88012304', 10, 24);
INSERT INTO `doctor_info` VALUES (6, '内科', '女', '内科主任医师，从事老年慢性病管理工作二十余年，对糖尿病、慢性阻塞性肺疾病等老年常见慢性病的综合管理有丰富经验，注重个体化治疗方案。', '糖尿病、慢性阻塞性肺疾病、老年慢性病管理', '主任医师', '0571-88012305', 25, 2);
INSERT INTO `doctor_info` VALUES (7, '康复科', '女', '康复科副主任医师，专注于老年患者术后康复和功能障碍恢复，擅长制定个性化的康复训练计划，帮助老年患者恢复日常生活自理能力。', '术后康复、老年功能恢复、康复训练', '副主任医师', '0571-88012306', 18, 3);

-- ----------------------------
-- Table structure for forum_comment
-- ----------------------------
DROP TABLE IF EXISTS `forum_comment`;
CREATE TABLE `forum_comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '评论内容',
  `create_time` datetime(6) NULL DEFAULT NULL,
  `update_time` datetime(6) NULL DEFAULT NULL,
  `post_id` bigint NOT NULL COMMENT '帖子ID',
  `user_id` bigint NOT NULL COMMENT '评论用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKcd6dtk9l07gt6pdngutp0cx53`(`post_id` ASC) USING BTREE,
  INDEX `FKn2mrsqc63jx8vylisee7dggt3`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FKcd6dtk9l07gt6pdngutp0cx53` FOREIGN KEY (`post_id`) REFERENCES `forum_post` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKn2mrsqc63jx8vylisee7dggt3` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '论坛评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of forum_comment
-- ----------------------------
INSERT INTO `forum_comment` VALUES (1, '王大爷分享的经验非常实用。补充一点建议：高血压患者在家测量血压时，建议每次测量两到三遍，取平均值更准确。测量前要静坐休息五分钟，避免在情绪激动或运动后立即测量。如果血压持续偏高，请及时到医院就诊调整用药方案。', '2026-03-20 15:30:00.000000', '2026-03-20 15:30:00.000000', 1, 2);
INSERT INTO `forum_comment` VALUES (2, '您好，高血压患者除了饮食和运动控制外，还需要定期检查肾功能和眼底，因为长期高血压可能对这些器官造成损害。建议每半年做一次全面体检。', '2026-03-21 09:10:00.000000', '2026-03-21 09:10:00.000000', 1, 3);
INSERT INTO `forum_comment` VALUES (3, '谢谢王大爷分享！我也有高血压，以前总是忘记吃药。现在设了手机闹钟提醒，每天按时吃了，血压确实控制得好多了。', '2026-03-22 08:45:00.000000', '2026-03-22 08:45:00.000000', 1, 5);
INSERT INTO `forum_comment` VALUES (4, '刘奶奶您好，膝关节退行性病变是老年人常见的问题。建议您可以尝试以下方法缓解：一、控制体重，减轻膝关节的负重；二、避免长时间站立和爬楼梯；三、可以做一些股四头肌的力量训练，比如坐在椅子上抬腿练习，增强膝关节周围肌肉的稳定性；四、急性疼痛期可以局部热敷，每次十五到二十分钟。如果疼痛加重，建议到骨科门诊做进一步检查。', '2026-03-25 16:20:00.000000', '2026-03-25 16:20:00.000000', 2, 2);
INSERT INTO `forum_comment` VALUES (5, '同意张医生的建议。另外，您可以考虑到康复科做一些理疗，如超声波治疗和低频电刺激，对缓解膝关节疼痛也有一定效果。平时注意膝盖保暖，阴雨天可以戴护膝。', '2026-03-26 10:00:00.000000', '2026-03-26 10:00:00.000000', 2, 3);
INSERT INTO `forum_comment` VALUES (6, '我也有关节痛的问题，去做了几次针灸理疗，感觉好了一些。刘奶奶可以去社区医院问问有没有针灸科。', '2026-03-27 14:30:00.000000', '2026-03-27 14:30:00.000000', 2, 4);
INSERT INTO `forum_comment` VALUES (7, '我妈妈也有膝盖痛，给她买了氨糖软骨素的保健品，吃了两个月说好像有点用。不过最好还是问医生能不能吃。', '2026-03-28 09:15:00.000000', '2026-03-28 09:15:00.000000', 2, 6);
INSERT INTO `forum_comment` VALUES (8, '关于保健品，建议谨慎选择。目前关于氨糖的临床研究结果不一，部分患者有效果但并非所有人。如果有药物过敏史或正在服用其他药物，请先咨询医生，避免药物相互作用。', '2026-03-29 11:00:00.000000', '2026-03-29 11:00:00.000000', 2, 2);
INSERT INTO `forum_comment` VALUES (9, '赵阿姨的饮食管理方法很科学。补充说明：糖尿病患者在选择水果时，建议在两餐之间食用，每次量控制在一个拳头大小。另外，建议定期监测糖化血红蛋白，这个指标能反映近三个月的平均血糖水平，比空腹血糖更有参考价值。', '2026-04-02 09:30:00.000000', '2026-04-02 09:30:00.000000', 3, 3);
INSERT INTO `forum_comment` VALUES (10, '赵阿姨提到吃饭顺序的问题，这在营养学上叫做餐序疗法，确实有一定的科学依据。先吃蔬菜可以增加饱腹感，减少主食的摄入量，从而有助于控制餐后血糖。', '2026-04-02 15:45:00.000000', '2026-04-02 15:45:00.000000', 3, 2);
INSERT INTO `forum_comment` VALUES (11, '太极拳确实是非常好的运动方式。有研究表明，长期练习太极拳可以改善老年人的平衡功能，降低跌倒风险约百分之五十。建议王大爷坚持练习，同时注意循序渐进，不要急于求成。', '2026-04-03 16:00:00.000000', '2026-04-03 16:00:00.000000', 4, 2);
INSERT INTO `forum_comment` VALUES (12, '这篇帖子总结得很好。我想强调一点：运动强度的判断可以用说话测试来衡量。如果运动时能正常说话但不能唱歌，说明强度适中；如果说不出话来，说明强度过大需要降低。老年人运动安全第一，宁可慢一些也不要勉强。', '2026-04-05 14:30:00.000000', '2026-04-05 14:30:00.000000', 5, 2);
INSERT INTO `forum_comment` VALUES (13, '补充一个建议：老年人运动时最好结伴而行，万一出现身体不适可以互相照应。随身携带急救药品和家人的联系方式，尤其是有心血管疾病的老人。', '2026-04-05 16:20:00.000000', '2026-04-05 16:20:00.000000', 5, 3);
INSERT INTO `forum_comment` VALUES (14, '感谢分享！我每天晚饭后和老伴一起去散步，已经坚持三年了。感觉身体比以前灵活多了，睡眠也变好了。运动贵在坚持。', '2026-04-06 08:00:00.000000', '2026-04-06 08:00:00.000000', 5, 5);
INSERT INTO `forum_comment` VALUES (15, '我选择的是游泳，对关节的压力小。夏天去社区游泳馆，冬天就在家做八段锦。找到自己喜欢的运动方式才能长期坚持。', '2026-04-06 09:30:00.000000', '2026-04-06 09:30:00.000000', 5, 6);

-- ----------------------------
-- Table structure for forum_post
-- ----------------------------
DROP TABLE IF EXISTS `forum_post`;
CREATE TABLE `forum_post`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `comment_count` int NULL DEFAULT NULL COMMENT '评论数量',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '帖子内容',
  `create_time` datetime(6) NULL DEFAULT NULL,
  `is_featured` int NULL DEFAULT NULL COMMENT '是否精选（0否 1是）',
  `is_pinned` int NULL DEFAULT NULL COMMENT '是否置顶（0否 1是）',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '帖子标题',
  `update_time` datetime(6) NULL DEFAULT NULL,
  `view_count` int NULL DEFAULT NULL COMMENT '浏览次数',
  `user_id` bigint NOT NULL COMMENT '发帖用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKr8sr87hn13u3h0oe5wc5rx46`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FKr8sr87hn13u3h0oe5wc5rx46` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '社区论坛帖子表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of forum_post
-- ----------------------------
INSERT INTO `forum_post` VALUES (1, 3, '我今年68岁，患高血压已经十年了。这些年摸索出一些日常护理经验，分享给大家。首先，每天早上起床后和晚上睡觉前各量一次血压并记录在笔记本上，这样方便复诊时给医生看。其次，饮食上尽量清淡，我家现在做饭都少盐少油，多吃新鲜蔬菜水果。每天早上去公园散步半小时，晚上在家做做简单的拉伸运动。最重要的是按时服药，千万不要觉得血压正常了就自己停药。希望能帮到有同样困扰的老友们。', '2026-03-20 08:30:00.000000', 1, 0, '老年人高血压日常护理经验分享', '2026-04-06 11:57:16.236142', 86, 4);
INSERT INTO `forum_post` VALUES (2, 5, '各位老朋友们好，我最近半年膝盖总是隐隐作痛，尤其是上下楼梯的时候特别明显。去社区医院拍了片子，医生说是膝关节退行性病变。想请教一下大家有没有好的缓解方法？平时需要注意些什么？有没有做过相关理疗的朋友可以分享一下经验？', '2026-03-25 10:15:00.000000', 0, 0, '关于膝关节疼痛的求助', '2026-04-06 11:50:50.840584', 121, 5);
INSERT INTO `forum_post` VALUES (3, 2, '我患二型糖尿病五年了，刚开始确诊的时候完全不知道该怎么吃。后来在医生和营养师的指导下，慢慢摸索出了一些饮食管理的方法。主食方面，我把白米饭换成了糙米和杂粮饭，每餐控制在拳头大小。多吃绿叶蔬菜，水果选含糖量低的如苹果、柚子。吃饭顺序也有讲究，先喝汤再吃菜最后吃主食，这样血糖波动会小一些。', '2026-04-01 14:20:00.000000', 0, 1, '糖尿病饮食管理心得交流', '2026-04-08 18:45:02.931920', 71, 6);
INSERT INTO `forum_post` VALUES (4, 1, '上个月报名了社区的太极拳班，已经上了四节课了。说实话效果比我想象的好很多！以前经常失眠，现在每天打完太极拳晚上睡得特别香。而且王师傅教得很耐心，动作分解得很细致，我们这些老年人跟得上。已经推荐给好几个老邻居了，大家一起锻炼身体更有动力。', '2026-04-03 09:45:00.000000', 1, 1, '社区太极拳班报名体验', '2026-04-08 18:46:50.256387', 47, 4);
INSERT INTO `forum_post` VALUES (5, 4, '随着年龄增长，选择适合自己身体状况的运动非常重要。我个人的经验是：七十岁以上的老人适合散步、太极拳、八段锦等舒缓运动；六十到七十岁可以选择慢跑、游泳、骑自行车等中等强度运动。运动前一定要做好热身，运动后要拉伸放松。如果有慢性病，最好先咨询医生的意见再制定运动计划。', '2026-04-05 11:00:00.000000', 1, 1, '老年人如何选择适合自己的运动方式', '2026-04-08 18:46:52.087089', 101, 5);

-- ----------------------------
-- Table structure for health_article
-- ----------------------------
DROP TABLE IF EXISTS `health_article`;
CREATE TABLE `health_article`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `author` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '作者',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文章分类',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文章内容',
  `create_time` datetime(6) NULL DEFAULT NULL,
  `publish_date` date NULL DEFAULT NULL COMMENT '发布日期',
  `summary` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文章摘要',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文章标题',
  `update_time` datetime(6) NULL DEFAULT NULL,
  `view_count` int NULL DEFAULT NULL COMMENT '浏览次数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 45 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '健康文章表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of health_article
-- ----------------------------
INSERT INTO `health_article` VALUES (1, '陈医生', '饮食养生', '春季万物复苏，老年人应顺应时节调整饮食。建议多食用新鲜蔬菜如菠菜、芹菜、韭菜等，这些蔬菜富含维生素和矿物质，有助于增强免疫力。同时适量增加优质蛋白摄入，如鸡蛋、豆制品、鱼肉等。春季宜少吃辛辣刺激食物，多喝温水，保持身体水分平衡。每日饮食应以清淡为主，少油少盐，烹饪方式以蒸煮炖为宜。', '2026-03-14 10:30:00.000000', '2026-03-15', '春季饮食应以清淡为主，多食用新鲜蔬菜和优质蛋白，顺应时节调整饮食习惯。', '春季老年人饮食调理指南', '2026-04-08 18:44:53.417238', 130);
INSERT INTO `health_article` VALUES (2, '王教练', '运动健身', '太极拳是一种非常适合老年人的运动方式，动作柔和缓慢，不会对关节造成过大负担。长期练习太极拳可以有效改善平衡能力，降低跌倒风险，同时有助于调节血压和血糖。建议老年人每天早晨练习30至40分钟，选择空气清新的公园或广场。初学者应从简化太极拳开始，循序渐进，注意动作规范，避免运动损伤。', '2026-03-19 14:20:00.000000', '2026-03-20', '太极拳动作柔和缓慢，适合老年人练习，可改善平衡能力，降低跌倒风险。', '太极拳对老年人健康的益处', '2026-04-06 03:09:36.663187', 98);
INSERT INTO `health_article` VALUES (3, '林心理师', '心理健康', '老年人常因退休、独居、身体功能下降等原因出现孤独、焦虑、抑郁等心理问题。预防措施包括：保持规律的生活作息，每天定时起床和睡眠；积极参加社区活动和兴趣小组，与邻居朋友保持社交往来；培养养花、书法、下棋等兴趣爱好，丰富精神生活；家人应多关心陪伴老人，定期通话或探访。如发现老人持续情绪低落应及时就医。', '2026-03-24 16:40:00.000000', '2026-03-25', '老年人应保持规律作息和社交活动，培养兴趣爱好，家人应多关心陪伴。', '如何预防老年人常见心理问题', '2026-04-08 18:32:28.569397', 77);
INSERT INTO `health_article` VALUES (4, '陈医生', '疾病预防', '高血压是老年人最常见的慢性病之一，良好的日常管理非常重要。建议每天定时测量血压并记录，血压控制目标一般为140/90毫米汞柱以下。饮食上要严格控制盐的摄入，每日不超过5克；坚持服用降压药物，不可自行停药或减量；保持适度运动如散步、慢跑等，每周至少5天，每次30分钟以上；保持心情舒畅，避免情绪激动。', '2026-03-31 09:00:00.000000', '2026-04-01', '老年高血压患者应每天监测血压，控盐饮食，坚持服药，适度运动。', '老年高血压的日常管理', '2026-04-01 08:00:00.000000', 203);
INSERT INTO `health_article` VALUES (7, '陈医生', '疾病预防', '糖尿病是老年人高发慢性病之一，科学合理的饮食管理是控制血糖的关键。建议每日主食摄入量控制在200至250克之间，优先选择糙米、燕麦、荞麦等全谷物，避免精白米面。蔬菜每日摄入不少于500克，以绿叶蔬菜为主，少吃根茎类淀粉含量高的蔬菜。水果选择低糖品种如柚子、草莓、猕猴桃，在两餐之间食用。戒烟限酒，定期监测空腹和餐后血糖，遵医嘱按时服药或注射胰岛素。', '2026-04-02 10:00:00.000000', '2026-04-03', '老年糖尿病患者应科学控制主食摄入，多吃全谷物和绿叶蔬菜，定期监测血糖。', '老年糖尿病患者日常饮食与血糖管理', '2026-04-06 03:09:42.395312', 57);
INSERT INTO `health_article` VALUES (8, '林心理师', '生活常识', '良好的睡眠对老年人身体健康至关重要。建议养成规律的作息时间，每天固定时间上床和起床，包括周末。睡前一小时避免使用手机和电视，可以泡脚或听轻音乐帮助放松。卧室保持安静、黑暗和适宜的温度，选择舒适透气的床上用品。午后避免饮用浓茶和咖啡，晚餐不宜过饱。白天可适当进行散步等轻度运动，但睡前两小时避免剧烈运动。长期失眠应及时就医，切勿自行服用安眠药物。', '2026-04-04 15:00:00.000000', '2026-04-05', '老年人应养成规律作息，睡前放松身心，营造舒适睡眠环境，长期失眠需就医。', '改善老年人睡眠质量的有效方法', '2026-04-05 09:00:00.000000', 89);

-- ----------------------------
-- Table structure for health_record
-- ----------------------------
DROP TABLE IF EXISTS `health_record`;
CREATE TABLE `health_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `blood_pressure` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '血压',
  `blood_sugar` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '血糖',
  `create_time` datetime(6) NULL DEFAULT NULL COMMENT '创建时间',
  `diagnosis` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '诊断结果',
  `medical_advice` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '医嘱建议',
  `medication` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '用药处方',
  `appointment_id` bigint NOT NULL COMMENT '关联预约ID',
  `doctor_id` bigint NOT NULL COMMENT '接诊医生用户ID',
  `patient_id` bigint NOT NULL COMMENT '患者用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UKkyo20l1x2qvyyvlph7dlttkwp`(`appointment_id` ASC) USING BTREE,
  INDEX `FKneoxspe3617g6rcwagma8o0gq`(`doctor_id` ASC) USING BTREE,
  INDEX `FKqt86sn4ma98ekdlukmndkxjrr`(`patient_id` ASC) USING BTREE,
  CONSTRAINT `FKbore5u76xwmnv4rhgoe42q0r7` FOREIGN KEY (`appointment_id`) REFERENCES `appointment` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKneoxspe3617g6rcwagma8o0gq` FOREIGN KEY (`doctor_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKqt86sn4ma98ekdlukmndkxjrr` FOREIGN KEY (`patient_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '健康诊疗记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of health_record
-- ----------------------------
INSERT INTO `health_record` VALUES (2, '148/92 mmHg', '7.5 mmol/L', '2026-03-20 14:30:00.000000', '气虚血瘀型眩晕，高血压病合并2型糖尿病', '忌食辛辣油腻，保持情绪平稳，配合太冲穴、百会穴按摩，一周后复诊', '天麻钩藤饮加减，每日一剂水煎服，配合耳穴压豆治疗', 16, 22, 4);
INSERT INTO `health_record` VALUES (3, '128/78 mmHg', '5.9 mmol/L', '2026-03-25 10:45:00.000000', '冠心病稳定型心绞痛，心脏支架术后状态良好', '规律作息，避免剧烈运动，随身携带硝酸甘油，三个月后复查冠脉造影', '阿司匹林肠溶片 100mg 每日一次，阿托伐他汀钙片 20mg 每晚一次', 17, 21, 5);
INSERT INTO `health_record` VALUES (5, '130/82 mmHg', '5.4 mmol/L', '2026-04-01 11:00:00.000000', '双膝关节退行性骨关节炎（中度），建议保守治疗', '控制体重，避免上下楼梯和深蹲，加强股四头肌等长收缩训练，必要时关节腔注射玻璃酸钠', '硫酸氨基葡萄糖胶囊 0.48g 每日两次，布洛芬缓释胶囊 0.3g 疼痛时服用', 18, 23, 6);
INSERT INTO `health_record` VALUES (7, '135/85 mmHg', '5.6 mmol/L', '2026-04-07 11:15:00.000000', '急性上呼吸道感染，冠心病稳定期', '多饮温水，注意保暖休息，避免受凉感冒，冠心病常规药物继续服用，一周后复查', '阿莫西林克拉维酸钾片 0.375g 每日三次，复方甘草合剂 10ml 每日三次', 5, 2, 5);
INSERT INTO `health_record` VALUES (9, '120/80', '5.6', '2026-04-06 19:38:27.058288', '不舒服', '', '', 4, 2, 4);
INSERT INTO `health_record` VALUES (10, '120/80', '5.6', '2026-04-08 18:45:56.201821', '无', '无', '无', 36, 2, 4);

-- ----------------------------
-- Table structure for message
-- ----------------------------
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `content` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '消息内容',
  `is_read` tinyint(1) NOT NULL COMMENT '是否已读（0未读 1已读）',
  `receiver_id` bigint NOT NULL COMMENT '接收者用户ID',
  `send_time` datetime(6) NOT NULL COMMENT '发送时间',
  `sender_id` bigint NOT NULL COMMENT '发送者用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_receiver_read`(`receiver_id` ASC, `is_read` ASC) USING BTREE,
  INDEX `idx_sender_receiver`(`sender_id` ASC, `receiver_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '站内消息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message
-- ----------------------------
INSERT INTO `message` VALUES (31, '你好', 1, 2, '2026-04-08 18:44:19.743709', 4);
INSERT INTO `message` VALUES (32, '你好，有什么事？', 0, 4, '2026-04-08 18:44:27.125429', 2);
INSERT INTO `message` VALUES (33, '头疼', 1, 2, '2026-04-08 18:44:29.812250', 4);
INSERT INTO `message` VALUES (34, '好', 0, 4, '2026-04-08 18:44:32.060344', 2);
INSERT INTO `message` VALUES (35, '来看看', 0, 4, '2026-04-08 18:44:35.059374', 2);
INSERT INTO `message` VALUES (36, '好的', 1, 2, '2026-04-08 18:44:40.041746', 4);

-- ----------------------------
-- Table structure for patient_health_profile
-- ----------------------------
DROP TABLE IF EXISTS `patient_health_profile`;
CREATE TABLE `patient_health_profile`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `allergy_history` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '过敏史',
  `blood_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '血型',
  `family_history` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '家族病史',
  `past_history` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '既往病史',
  `patient_id` bigint NOT NULL COMMENT '关联患者用户ID',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UKmoi1yjs10rb96jqrotlx7xm7p`(`patient_id` ASC) USING BTREE,
  CONSTRAINT `FKlem3yfwfrfvynxnwa707g5mn7` FOREIGN KEY (`patient_id`) REFERENCES `sys_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '患者健康档案表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of patient_health_profile
-- ----------------------------
INSERT INTO `patient_health_profile` VALUES (2, '青霉素过敏，磺胺类药物过敏', 'AB型', '父亲有高血压病史，母亲有糖尿病病史', '高血压病史10年，2020年确诊2型糖尿病，长期服用降压药和降糖药', 4);
INSERT INTO `patient_health_profile` VALUES (3, '无已知药物过敏史', 'O型', '父亲因心脏病去世，母亲患有骨质疏松症', '冠心病病史8年，2019年做过心脏支架手术，骨质疏松症3年', 5);
INSERT INTO `patient_health_profile` VALUES (4, '花粉过敏，海鲜过敏', 'B型', '父亲有高血脂症，母亲有膝关节疾病', '高血脂症5年，膝关节退行性病变2年，轻度白内障', 6);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '密码',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `real_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色（ADMIN/DOCTOR/USER）',
  `status` int NULL DEFAULT NULL COMMENT '状态（1启用 0禁用）',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像地址',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK51bvuyvihefoh4kp5syh2jpi4`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 157 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin@example.com', '123456', '13800000001', '项少龙', '管理员', 1, 'admin', '/uploads/avatar_1_1775406478554.jpeg');
INSERT INTO `sys_user` VALUES (2, 'doctor1@example.com', '123456', '13800000002', '琴清', '医生', 1, 'doctor1', '/uploads/avatar_2_1775406789771.jpeg');
INSERT INTO `sys_user` VALUES (3, 'doctor2@example.com', '123456', '13800000003', '李医生', '医生', 1, 'doctor2', NULL);
INSERT INTO `sys_user` VALUES (4, 'user1@example.com', '123456', '13800000004', '乌廷芳', '用户', 1, 'user1', '/uploads/avatar_4_1775408309553.jpeg');
INSERT INTO `sys_user` VALUES (5, 'user2@example.com', '123456', '13800000005', '刘奶奶', '用户', 1, 'user2', NULL);
INSERT INTO `sys_user` VALUES (6, 'user3@example.com', '123456', '13800000006', '赵阿姨', '用户', 1, 'user3', NULL);
INSERT INTO `sys_user` VALUES (21, 'chenzhiyuan@hospital.com', '123456', '13912345601', '陈志远', '医生', 1, 'doctor3', NULL);
INSERT INTO `sys_user` VALUES (22, 'wangxiaoyan@hospital.com', '123456', '13912345602', '王晓燕', '医生', 1, 'doctor4', NULL);
INSERT INTO `sys_user` VALUES (23, 'liujianguo@hospital.com', '123456', '13912345603', '刘建国', '医生', 1, 'doctor5', NULL);
INSERT INTO `sys_user` VALUES (24, 'linmeihua@hospital.com', '123456', '13912345604', '林美华', '医生', 1, 'doctor6', NULL);

SET FOREIGN_KEY_CHECKS = 1;
