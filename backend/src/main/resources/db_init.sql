-- 添加tag字段到news表（如果不存在）
SET @exist := (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = 'pkb' AND TABLE_NAME = 'news' AND COLUMN_NAME = 'tag');
SET @sql := IF(@exist = 0, 'ALTER TABLE news ADD COLUMN tag VARCHAR(50) AFTER category', 'SELECT 1');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 创建标签表（如果不存在）
CREATE TABLE IF NOT EXISTS tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建分类表（如果不存在）
CREATE TABLE IF NOT EXISTS category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入默认标签（忽略重复）
INSERT IGNORE INTO tag (name) VALUES ('技术'), ('生活'), ('学习');

-- 插入默认分类（忽略重复）
INSERT IGNORE INTO category (name) VALUES ('知识库'), ('技术分享'), ('学习笔记');
