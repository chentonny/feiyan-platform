-- 创建数据库
CREATE DATABASE IF NOT EXISTS pkb DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE pkb;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(50),
    role VARCHAR(20) DEFAULT 'user',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 新闻表
CREATE TABLE IF NOT EXISTS news (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    category VARCHAR(50) COMMENT '时事新闻、军事新闻',
    cover_image VARCHAR(500),
    video_url VARCHAR(500),
    author_id BIGINT,
    author_name VARCHAR(50),
    view_count INT DEFAULT 0,
    status TINYINT DEFAULT 1 COMMENT '1:已发布 0:草稿',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入默认管理员账号 (密码: admin123)
-- BCrypt哈希值由Spring Boot启动时自动生成，或手动注册
INSERT INTO user (username, password, nickname, role) VALUES 
('admin', '$2a$10$EqKcp1WFKVQISheBxkV3FeYMmM8sOBfKLOlLGiXfY6H0gZQ6F0F6a', '管理员', 'admin');

-- 插入示例新闻
INSERT INTO news (title, content, category, author_name) VALUES 
('示例新闻标题1', '这是示例新闻内容，可以包含时事新闻或军事新闻的详细描述。', '时事新闻', '管理员'),
('示例新闻标题2', '这是另一条示例新闻内容。', '军事新闻', '管理员');
