-- 修改dish表的image字段类型从VARCHAR(255)改为TEXT
ALTER TABLE `dish` MODIFY COLUMN `image` TEXT COMMENT '菜品图片URL';