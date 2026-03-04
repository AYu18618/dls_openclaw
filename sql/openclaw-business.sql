-- ---------------------------------------------------------
-- OpenClaw 实例交易平台 - 业务表结构设计 (MySQL版 - 适配若依框架)
-- ---------------------------------------------------------

-- 1. 用户表 (oc_user) - 独立于若依的 sys_user，专门用于前端买家/创作者
DROP TABLE IF EXISTS `oc_user`;
CREATE TABLE `oc_user` (
  `id` varchar(36) NOT NULL COMMENT '用户ID(UUID)',
  `email` varchar(100) NOT NULL COMMENT '邮箱',
  `password` varchar(100) NOT NULL COMMENT '密码（加密）',
  `name` varchar(50) NOT NULL COMMENT '昵称',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
  `bio` varchar(500) DEFAULT NULL COMMENT '个人简介',
  `role` varchar(20) NOT NULL DEFAULT 'USER' COMMENT '角色(USER/CREATOR/ADMIN)',
  `membership_level` varchar(20) NOT NULL DEFAULT 'FREE' COMMENT '会员等级(FREE/MONTHLY/YEARLY/LIFETIME)',
  `membership_expire_at` datetime DEFAULT NULL COMMENT '会员到期时间',
  `balance` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '余额（创作者收益）',
  `total_earnings` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '总收益',
  `is_verified` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否认证',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_email` (`email`),
  KEY `idx_role` (`role`),
  KEY `idx_membership_level` (`membership_level`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='前端业务用户表';

-- 2. 实例表 (oc_instance)
DROP TABLE IF EXISTS `oc_instance`;
CREATE TABLE `oc_instance` (
  `id` varchar(36) NOT NULL COMMENT '实例ID(UUID)',
  `title` varchar(100) NOT NULL COMMENT '标题',
  `slug` varchar(100) NOT NULL COMMENT 'URL友好标识',
  `description` varchar(500) NOT NULL COMMENT '简介',
  `content` text NOT NULL COMMENT '详细介绍（Markdown）',
  `cover_image` varchar(255) NOT NULL COMMENT '封面图URL',
  `preview_images` json DEFAULT NULL COMMENT '预览图URL数组',
  `file_url` varchar(255) NOT NULL COMMENT '配置文件URL',
  `file_size` bigint(20) NOT NULL COMMENT '文件大小（字节）',
  `category` varchar(50) NOT NULL COMMENT '分类',
  `price` decimal(10,2) NOT NULL COMMENT '价格',
  `original_price` decimal(10,2) DEFAULT NULL COMMENT '原价（用于显示折扣）',
  `status` varchar(20) NOT NULL DEFAULT 'PENDING' COMMENT '状态(PENDING/APPROVED/REJECTED/ARCHIVED)',
  `reject_reason` varchar(255) DEFAULT NULL COMMENT '拒绝原因',
  `view_count` int(11) NOT NULL DEFAULT '0' COMMENT '浏览量',
  `purchase_count` int(11) NOT NULL DEFAULT '0' COMMENT '购买量',
  `favorite_count` int(11) NOT NULL DEFAULT '0' COMMENT '收藏量',
  `rating` decimal(3,2) NOT NULL DEFAULT '0.00' COMMENT '评分（0-5）',
  `review_count` int(11) NOT NULL DEFAULT '0' COMMENT '评价数',
  `creator_id` varchar(36) NOT NULL COMMENT '创作者ID',
  `published_at` datetime DEFAULT NULL COMMENT '发布时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_slug` (`slug`),
  KEY `idx_creator_id` (`creator_id`),
  KEY `idx_category` (`category`),
  KEY `idx_status` (`status`),
  KEY `idx_rating` (`rating`),
  KEY `idx_purchase_count` (`purchase_count`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实例信息表';

-- 3. 订单表 (oc_order)
DROP TABLE IF EXISTS `oc_order`;
CREATE TABLE `oc_order` (
  `id` varchar(36) NOT NULL COMMENT '订单ID(UUID)',
  `order_no` varchar(50) NOT NULL COMMENT '订单号',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `instance_id` varchar(36) NOT NULL COMMENT '实例ID',
  `amount` decimal(10,2) NOT NULL COMMENT '订单金额',
  `original_amount` decimal(10,2) NOT NULL COMMENT '原价',
  `discount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '折扣金额',
  `platform_fee` decimal(10,2) NOT NULL COMMENT '平台抽成',
  `affiliate_fee` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '推广佣金',
  `creator_earnings` decimal(10,2) NOT NULL COMMENT '创作者收益',
  `payment_method` varchar(50) NOT NULL COMMENT '支付方式',
  `payment_id` varchar(100) DEFAULT NULL COMMENT '支付ID（如Stripe ID）',
  `status` varchar(20) NOT NULL DEFAULT 'PENDING' COMMENT '状态(PENDING/PAID/FAILED/REFUNDED)',
  `affiliate_link_id` varchar(36) DEFAULT NULL COMMENT '推广链接ID',
  `paid_at` datetime DEFAULT NULL COMMENT '支付时间',
  `refunded_at` datetime DEFAULT NULL COMMENT '退款时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_instance_id` (`instance_id`),
  KEY `idx_status` (`status`),
  KEY `idx_affiliate_link_id` (`affiliate_link_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='交易订单表';

-- 4. 评价表 (oc_review)
DROP TABLE IF EXISTS `oc_review`;
CREATE TABLE `oc_review` (
  `id` varchar(36) NOT NULL COMMENT '评价ID(UUID)',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `instance_id` varchar(36) NOT NULL COMMENT '实例ID',
  `order_id` varchar(36) NOT NULL COMMENT '订单ID',
  `rating` int(11) NOT NULL COMMENT '评分（1-5）',
  `content` text NOT NULL COMMENT '评价内容',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_id` (`order_id`) COMMENT '一个订单只能评价一次',
  KEY `idx_user_id` (`user_id`),
  KEY `idx_instance_id` (`instance_id`),
  KEY `idx_rating` (`rating`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实例评价表';

-- 5. 标签表 (oc_tag)
DROP TABLE IF EXISTS `oc_tag`;
CREATE TABLE `oc_tag` (
  `id` varchar(36) NOT NULL COMMENT '标签ID(UUID)',
  `name` varchar(50) NOT NULL COMMENT '标签名称',
  `slug` varchar(50) NOT NULL COMMENT 'URL友好标识',
  `count` int(11) NOT NULL DEFAULT '0' COMMENT '使用次数',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`),
  UNIQUE KEY `uk_slug` (`slug`),
  KEY `idx_count` (`count`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实例标签表';

-- 6. 实例标签关联表 (oc_instance_tag)
DROP TABLE IF EXISTS `oc_instance_tag`;
CREATE TABLE `oc_instance_tag` (
  `instance_id` varchar(36) NOT NULL COMMENT '实例ID',
  `tag_id` varchar(36) NOT NULL COMMENT '标签ID',
  PRIMARY KEY (`instance_id`,`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实例与标签关联表';

-- 7. 会员记录表 (oc_membership)
DROP TABLE IF EXISTS `oc_membership`;
CREATE TABLE `oc_membership` (
  `id` varchar(36) NOT NULL COMMENT '记录ID(UUID)',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `level` varchar(20) NOT NULL COMMENT '会员等级(MONTHLY/YEARLY/LIFETIME)',
  `amount` decimal(10,2) NOT NULL COMMENT '支付金额',
  `payment_id` varchar(100) DEFAULT NULL COMMENT '支付ID',
  `start_at` datetime NOT NULL COMMENT '开始时间',
  `expire_at` datetime DEFAULT NULL COMMENT '到期时间',
  `status` varchar(20) NOT NULL DEFAULT 'ACTIVE' COMMENT '状态(ACTIVE/EXPIRED/CANCELLED)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_expire_at` (`expire_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会员购买记录表';

-- 8. 推广链接表 (oc_affiliate_link)
DROP TABLE IF EXISTS `oc_affiliate_link`;
CREATE TABLE `oc_affiliate_link` (
  `id` varchar(36) NOT NULL COMMENT '链接ID(UUID)',
  `code` varchar(20) NOT NULL COMMENT '推广码',
  `user_id` varchar(36) NOT NULL COMMENT '推广者ID',
  `instance_id` varchar(36) NOT NULL COMMENT '实例ID',
  `click_count` int(11) NOT NULL DEFAULT '0' COMMENT '点击量',
  `order_count` int(11) NOT NULL DEFAULT '0' COMMENT '订单量',
  `total_earnings` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '总收益',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_instance_id` (`instance_id`),
  KEY `idx_user_instance` (`user_id`,`instance_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='推广链接记录表';

-- 9. 提现记录表 (oc_withdrawal)
DROP TABLE IF EXISTS `oc_withdrawal`;
CREATE TABLE `oc_withdrawal` (
  `id` varchar(36) NOT NULL COMMENT '记录ID(UUID)',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `amount` decimal(10,2) NOT NULL COMMENT '提现金额',
  `fee` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '手续费',
  `actual_amount` decimal(10,2) NOT NULL COMMENT '实际到账金额',
  `method` varchar(20) NOT NULL COMMENT '提现方式(ALIPAY/WECHAT/BANK)',
  `account_info` varchar(500) NOT NULL COMMENT '账户信息（加密）',
  `status` varchar(20) NOT NULL DEFAULT 'PENDING' COMMENT '状态(PENDING/PROCESSING/COMPLETED/REJECTED)',
  `reject_reason` varchar(255) DEFAULT NULL COMMENT '拒绝原因',
  `processed_at` datetime DEFAULT NULL COMMENT '处理时间',
  `completed_at` datetime DEFAULT NULL COMMENT '完成时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='创作者提现记录表';

-- 10. 收藏表 (oc_favorite)
DROP TABLE IF EXISTS `oc_favorite`;
CREATE TABLE `oc_favorite` (
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `instance_id` varchar(36) NOT NULL COMMENT '实例ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`user_id`,`instance_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_instance_id` (`instance_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户收藏记录表';