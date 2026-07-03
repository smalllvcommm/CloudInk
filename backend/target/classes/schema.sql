CREATE DATABASE IF NOT EXISTS cloudink CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE cloudink;

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE,
    avatar VARCHAR(255),
    role TINYINT DEFAULT 1,
    status TINYINT DEFAULT 1,
    create_time DATETIME NOT NULL,
    update_time DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    description VARCHAR(255),
    sort_order INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    parent_id BIGINT DEFAULT 0,
    create_time DATETIME NOT NULL,
    update_time DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS tag (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    color VARCHAR(20),
    count INT DEFAULT 0,
    create_time DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS article (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content LONGTEXT,
    summary VARCHAR(500),
    category_id BIGINT,
    user_id BIGINT NOT NULL,
    views INT DEFAULT 0,
    likes INT DEFAULT 0,
    status VARCHAR(20) DEFAULT 'draft',
    cover VARCHAR(255),
    create_time DATETIME NOT NULL,
    update_time DATETIME NOT NULL,
    FOREIGN KEY (category_id) REFERENCES category(id),
    FOREIGN KEY (user_id) REFERENCES sys_user(id)
);

CREATE TABLE IF NOT EXISTS article_tag (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    article_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    FOREIGN KEY (article_id) REFERENCES article(id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES tag(id) ON DELETE CASCADE,
    UNIQUE KEY uk_article_tag (article_id, tag_id)
);

INSERT INTO sys_user (username, password, email, role, status, create_time, update_time) 
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'admin@cloudink.com', 0, 1, NOW(), NOW());

INSERT INTO category (name, description, sort_order, status, parent_id, create_time, update_time)
VALUES 
('技术', '技术文章分类', 1, 1, 0, NOW(), NOW()),
('生活', '生活随笔分类', 2, 1, 0, NOW(), NOW()),
('读书', '读书心得分类', 3, 1, 0, NOW(), NOW()),
('前端', '前端开发', 1, 1, 1, NOW(), NOW()),
('后端', '后端开发', 2, 1, 1, NOW(), NOW());

INSERT INTO tag (name, color, count, create_time)
VALUES 
('Java', '#FF6B6B', 0, NOW()),
('Spring Boot', '#4ECDC4', 0, NOW()),
('React', '#45B7D1', 0, NOW()),
('Vue', '#96CEB4', 0, NOW()),
('MySQL', '#FFEAA7', 0, NOW()),
('Redis', '#DDA0DD', 0, NOW()),
('Linux', '#98D8C8', 0, NOW()),
('Docker', '#F7DC6F', 0, NOW());