-- 菜品数据SQL脚本
-- 包含34个菜品的详细信息

INSERT INTO dish (id, name, price, category, description, ingredients, image, created_at, updated_at) VALUES
-- 热菜
('1', '红烧明虾', NULL, 'hot', '新鲜明虾，红烧口味，肉质鲜嫩，口感丰富', '["明虾", "姜", "蒜", "料酒", "生抽", "老抽", "白糖"]', 'https://example.com/images/dish1.jpg', NOW(), NOW()),
('2', '卤牛肉', NULL, 'hot', '精选牛肉，传统卤制工艺，肉质紧实，香味浓郁', '["牛肉", "八角", "桂皮", "香叶", "生抽", "老抽", "料酒"]', 'https://example.com/images/dish2.jpg', NOW(), NOW()),
('3', '小炒肉', NULL, 'hot', '优质五花肉，搭配辣椒爆炒，肥而不腻，香辣可口', '["五花肉", "辣椒", "蒜", "姜", "生抽", "料酒"]', 'https://example.com/images/dish3.jpg', NOW(), NOW()),
('4', '红烧排骨', NULL, 'hot', '精选排骨，红烧工艺，肉质酥烂，口感醇厚', '["排骨", "姜", "蒜", "料酒", "生抽", "老抽", "白糖"]', 'https://example.com/images/dish4.jpg', NOW(), NOW()),
('5', '爆炒四季豆', NULL, 'hot', '新鲜四季豆，爆炒工艺，口感清脆，味道鲜美', '["四季豆", "蒜", "干辣椒", "生抽", "盐"]', 'https://example.com/images/dish5.jpg', NOW(), NOW()),
('6', '清煮明虾', NULL, 'hot', '新鲜明虾，清煮工艺，保持原味，肉质鲜嫩', '["明虾", "姜", "葱", "盐", "料酒"]', 'https://example.com/images/dish6.jpg', NOW(), NOW()),
('7', '土豆炖牛肉', NULL, 'hot', '精选牛肉和土豆，慢炖而成，肉质酥烂，土豆绵软', '["牛肉", "土豆", "胡萝卜", "姜", "蒜", "生抽", "老抽"]', 'https://example.com/images/dish7.jpg', NOW(), NOW()),

-- 凉菜
('8', '肉丝拌川', NULL, 'cold', '手工面条，搭配肉丝和蔬菜，口感丰富，味道鲜美', '["面条", "猪肉", "青菜", "胡萝卜", "生抽", "老抽", "料酒"]', 'https://example.com/images/dish8.jpg', NOW(), NOW()),

-- 汤类
('9', '玉米羹', NULL, 'soup', '新鲜玉米制作，口感细腻，味道清甜', '["玉米", "淀粉", "鸡蛋", "糖"]', 'https://example.com/images/dish9.jpg', NOW(), NOW()),
('10', '南瓜羹', NULL, 'soup', '新鲜南瓜制作，口感顺滑，营养丰富', '["南瓜", "牛奶", "糖"]', 'https://example.com/images/dish10.jpg', NOW(), NOW()),

-- 主食
('11', '虾仁炒饭', NULL, 'staple', '优质大米，搭配新鲜虾仁，口感丰富，味道鲜美', '["大米", "虾仁", "鸡蛋", "胡萝卜", "葱", "盐"]', 'https://example.com/images/dish11.jpg', NOW(), NOW()),
('12', '炒河粉', NULL, 'staple', '正宗河粉，搭配蔬菜和鸡蛋，口感爽滑，味道鲜美', '["河粉", "鸡蛋", "青菜", "胡萝卜", "生抽", "盐"]', 'https://example.com/images/dish12.jpg', NOW(), NOW()),
('13', '海鲜面', NULL, 'staple', '手工面条，搭配海鲜，汤鲜味美，营养丰富', '["面条", "虾仁", "蟹肉", "青菜", "姜", "葱", "盐"]', 'https://example.com/images/dish13.jpg', NOW(), NOW()),
('14', '煎饺', NULL, 'staple', '手工饺子，煎至金黄，外酥里嫩，口感丰富', '["面粉", "猪肉", "韭菜", "鸡蛋", "盐", "生抽"]', 'https://example.com/images/dish14.jpg', NOW(), NOW()),
('15', '手抓饼', NULL, 'staple', '手工制作，层次分明，口感酥脆，可搭配各种食材', '["面粉", "油", "盐"]', 'https://example.com/images/dish15.jpg', NOW(), NOW()),
('16', '蒸米糕', NULL, 'staple', '传统工艺制作，口感软糯，味道香甜', '["大米", "糯米", "糖", "水"]', 'https://example.com/images/dish16.jpg', NOW(), NOW()),

-- 其他
('17', '水蒸蛋', NULL, 'other', '新鲜鸡蛋，蒸制而成，口感滑嫩，营养丰富', '["鸡蛋", "水", "盐", "葱"]', 'https://example.com/images/dish17.jpg', NOW(), NOW()),
('18', '西红柿鸡蛋虾滑', NULL, 'other', '新鲜西红柿和鸡蛋，搭配虾滑，口感丰富，味道鲜美', '["西红柿", "鸡蛋", "虾滑", "葱", "盐", "糖"]', 'https://example.com/images/dish18.jpg', NOW(), NOW()),
('19', '清蒸大闸蟹', NULL, 'other', '新鲜大闸蟹，清蒸工艺，保持原味，肉质鲜美', '["大闸蟹", "姜", "醋", "盐"]', 'https://example.com/images/dish19.jpg', NOW(), NOW()),
('20', '青菜炒香菇', NULL, 'other', '新鲜青菜和香菇，清炒工艺，口感清爽，营养丰富', '["青菜", "香菇", "蒜", "盐"]', 'https://example.com/images/dish20.jpg', NOW(), NOW()),
('21', '玉米炖排骨', NULL, 'other', '新鲜玉米和排骨，慢炖而成，汤鲜味美，营养丰富', '["玉米", "排骨", "姜", "葱", "盐"]', 'https://example.com/images/dish21.jpg', NOW(), NOW()),
('22', '香肠蒸蛋', NULL, 'other', '香肠和鸡蛋，蒸制而成，口感丰富，味道鲜美', '["香肠", "鸡蛋", "盐", "葱"]', 'https://example.com/images/dish22.jpg', NOW(), NOW()),
('23', '油焖春笋', NULL, 'other', '新鲜春笋，油焖工艺，口感脆嫩，味道鲜美', '["春笋", "生抽", "老抽", "糖", "盐"]', 'https://example.com/images/dish23.jpg', NOW(), NOW()),
('24', '炒花蛤', NULL, 'other', '新鲜花蛤，爆炒工艺，味道鲜美，口感丰富', '["花蛤", "姜", "蒜", "干辣椒", "生抽", "料酒"]', 'https://example.com/images/dish24.jpg', NOW(), NOW()),
('25', '鸡米花', NULL, 'other', '鸡肉制作，油炸工艺，外酥里嫩，口感丰富', '["鸡肉", "面粉", "鸡蛋", "盐", "胡椒粉"]', 'https://example.com/images/dish25.jpg', NOW(), NOW()),
('26', '虾仁水饺', NULL, 'other', '手工饺子，搭配虾仁，口感鲜美，营养丰富', '["面粉", "虾仁", "猪肉", "韭菜", "盐", "生抽"]', 'https://example.com/images/dish26.jpg', NOW(), NOW()),
('27', '甜豆玉米香肠', NULL, 'other', '新鲜甜豆、玉米和香肠，清炒工艺，口感丰富，味道鲜美', '["甜豆", "玉米", "香肠", "蒜", "盐"]', 'https://example.com/images/dish27.jpg', NOW(), NOW()),
('28', '西红柿炒蛋', NULL, 'other', '经典家常菜，西红柿和鸡蛋的完美搭配，酸甜可口', '["西红柿", "鸡蛋", "糖", "盐", "葱"]', 'https://example.com/images/dish28.jpg', NOW(), NOW()),
('29', '虾滑炒蛋', NULL, 'other', '新鲜虾滑和鸡蛋，炒制而成，口感嫩滑，味道鲜美', '["虾滑", "鸡蛋", "葱", "盐"]', 'https://example.com/images/dish29.jpg', NOW(), NOW()),
('30', '牛肉滑蛋', NULL, 'other', '牛肉和鸡蛋，炒制而成，口感嫩滑，营养丰富', '["牛肉", "鸡蛋", "葱", "生抽", "料酒"]', 'https://example.com/images/dish30.jpg', NOW(), NOW()),
('31', '清蒸南瓜', NULL, 'other', '新鲜南瓜，清蒸工艺，保持原味，口感软糯', '["南瓜", "糖"]', 'https://example.com/images/dish31.jpg', NOW(), NOW()),
('32', '糖心荷包蛋', NULL, 'other', '鸡蛋煎制而成，糖心工艺，口感丰富，味道鲜美', '["鸡蛋", "盐", "油"]', 'https://example.com/images/dish32.jpg', NOW(), NOW()),
('33', '炒莴笋', NULL, 'other', '新鲜莴笋，清炒工艺，口感脆嫩，味道鲜美', '["莴笋", "蒜", "盐"]', 'https://example.com/images/dish33.jpg', NOW(), NOW()),
('34', '虾仁水饺', NULL, 'other', '手工饺子，搭配虾仁，口感鲜美，营养丰富', '["面粉", "虾仁", "猪肉", "韭菜", "盐", "生抽"]', 'https://example.com/images/dish34.jpg', NOW(), NOW());
