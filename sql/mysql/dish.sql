-- 创建菜品表
CREATE TABLE IF NOT EXISTS `dish` (
  `id` VARCHAR(36) NOT NULL COMMENT '菜品ID',
  `name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
  `price` DECIMAL(10,2) NOT NULL COMMENT '菜品价格',
  `category` VARCHAR(20) NOT NULL COMMENT '菜品分类',
  `description` TEXT COMMENT '菜品描述',
  `ingredients` TEXT COMMENT '主要食材（JSON格式）',
  `image` TEXT COMMENT '菜品图片URL',
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- 创建订单表
CREATE TABLE IF NOT EXISTS `order` (
  `id` VARCHAR(36) NOT NULL COMMENT '订单ID',
  `total_price` DECIMAL(10,2) NOT NULL COMMENT '订单总价',
  `status` VARCHAR(20) NOT NULL COMMENT '订单状态',
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 创建订单菜品表
CREATE TABLE IF NOT EXISTS `order_item` (
  `id` VARCHAR(36) NOT NULL COMMENT '订单菜品ID',
  `order_id` VARCHAR(36) NOT NULL COMMENT '订单ID',
  `dish_id` VARCHAR(36) NOT NULL COMMENT '菜品ID',
  `quantity` INT NOT NULL COMMENT '菜品数量',
  `price` DECIMAL(10,2) NOT NULL COMMENT '菜品单价',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_dish_id` (`dish_id`),
  CONSTRAINT `fk_order_item_order` FOREIGN KEY (`order_id`) REFERENCES `order` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_order_item_dish` FOREIGN KEY (`dish_id`) REFERENCES `dish` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单菜品表';

-- 初始化菜品数据
INSERT INTO `dish` (`id`, `name`, `price`, `category`, `description`, `ingredients`, `image`) VALUES
('1', '宫保鸡丁', 28.00, 'hot', '经典川菜，鸡肉嫩滑，花生香脆，麻辣鲜香', '["鸡肉", "花生", "辣椒", "葱姜蒜"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=kung%20pao%20chicken%20dish&image_size=landscape_4_3'),
('2', '麻婆豆腐', 22.00, 'hot', '四川传统名菜，豆腐嫩滑，麻辣鲜香', '["豆腐", "牛肉末", "辣椒", "豆瓣酱"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=mapo%20tofu%20dish&image_size=landscape_4_3'),
('3', '凉拌黄瓜', 12.00, 'cold', '清爽开胃，黄瓜脆嫩，酸辣可口', '["黄瓜", "蒜", "醋", "辣椒"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=cucumber%20salad%20dish&image_size=landscape_4_3'),
('4', '番茄鸡蛋汤', 18.00, 'soup', '经典家常汤，酸甜可口，营养丰富', '["番茄", "鸡蛋", "葱花"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=tomato%20and%20egg%20soup&image_size=landscape_4_3'),
('5', '米饭', 2.00, 'staple', '香喷喷的白米饭', '["大米"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=bowl%20of%20rice&image_size=landscape_4_3'),
('6', '提拉米苏', 38.00, 'dessert', '经典意大利甜点，口感层次丰富', '["马斯卡彭奶酪", "咖啡", "手指饼干"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=tiramisu%20dessert&image_size=landscape_4_3'),
('7', '鱼香肉丝', 26.00, 'hot', '经典川菜，肉丝嫩滑，酸甜可口', '["猪肉", "木耳", "胡萝卜", "青椒"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=fish%20fragrant%20shredded%20pork&image_size=landscape_4_3'),
('8', '蒜蓉西兰花', 18.00, 'cold', '清爽健康，蒜蓉香味浓郁', '["西兰花", "蒜", "蚝油"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=garlic%20broccoli&image_size=landscape_4_3'),
('9', '酸辣汤', 15.00, 'soup', '酸辣开胃，口感丰富', '["豆腐", "木耳", "鸡蛋", "酸辣调料"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=hot%20and%20sour%20soup&image_size=landscape_4_3'),
('10', '馒头', 1.50, 'staple', '传统面食，松软可口', '["面粉", "酵母"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=steamed%20buns&image_size=landscape_4_3'),
('11', '水果沙拉', 25.00, 'dessert', '新鲜水果，营养健康', '["苹果", "香蕉", "橙子", "沙拉酱"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=fruit%20salad&image_size=landscape_4_3'),
('12', '红烧肉', 38.00, 'hot', '传统名菜，肥而不腻，入口即化', '["五花肉", "酱油", "冰糖", "八角"]', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=braised%20pork&image_size=landscape_4_3');

-- 初始化订单数据（创建一个待处理订单）
INSERT INTO `order` (`id`, `total_price`, `status`) VALUES
('1', 0.00, 'pending');
