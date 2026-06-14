CREATE DATABASE IF NOT EXISTS activity_system
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

SET NAMES utf8mb4;
USE activity_system;

CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(40) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  email VARCHAR(80) NOT NULL UNIQUE,
  nickname VARCHAR(30),
  phone VARCHAR(20),
  bio VARCHAR(200),
  role VARCHAR(20) NOT NULL DEFAULT 'USER',
  created_at DATETIME NOT NULL
);

CREATE TABLE activities (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(120) NOT NULL,
  category VARCHAR(40) NOT NULL,
  location VARCHAR(100) NOT NULL,
  start_time DATETIME NOT NULL,
  end_time DATETIME,
  capacity INT NOT NULL,
  description VARCHAR(1000) NOT NULL,
  publisher_id BIGINT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'PUBLISHED',
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  CONSTRAINT fk_activity_user FOREIGN KEY (publisher_id) REFERENCES users(id)
);

CREATE TABLE registrations (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  activity_id BIGINT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'REGISTERED',
  created_at DATETIME NOT NULL,
  UNIQUE KEY uk_registration_user_activity (user_id, activity_id),
  CONSTRAINT fk_registration_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_registration_activity FOREIGN KEY (activity_id) REFERENCES activities(id)
);

CREATE TABLE comments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  activity_id BIGINT NOT NULL,
  content VARCHAR(500) NOT NULL,
  created_at DATETIME NOT NULL,
  CONSTRAINT fk_comment_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_comment_activity FOREIGN KEY (activity_id) REFERENCES activities(id)
);

CREATE TABLE favorites (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  activity_id BIGINT NOT NULL,
  created_at DATETIME NOT NULL,
  UNIQUE KEY uk_favorite_user_activity (user_id, activity_id),
  CONSTRAINT fk_favorite_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_favorite_activity FOREIGN KEY (activity_id) REFERENCES activities(id)
);

INSERT INTO users (id, username, password, email, nickname, phone, bio, role, created_at)
VALUES
  (1, 'demo', '$2a$10$8zuLN0lybfclQGbFg7jWMu.EDDV0QioU4zSlj36UGvY8Nc/sgNEdC', 'demo@example.com', '演示用户', '13800000000', '校园活动爱好者', 'USER', NOW()),
  (2, 'alice', '$2a$10$8zuLN0lybfclQGbFg7jWMu.EDDV0QioU4zSlj36UGvY8Nc/sgNEdC', 'alice@example.com', 'Alice', '13800000001', '喜欢组织活动', 'USER', NOW()),
  (3, 'bob', '$2a$10$8zuLN0lybfclQGbFg7jWMu.EDDV0QioU4zSlj36UGvY8Nc/sgNEdC', 'bob@example.com', 'Bob', '13800000002', '技术社团成员', 'USER', NOW()),
  (4, 'cindy', '$2a$10$8zuLN0lybfclQGbFg7jWMu.EDDV0QioU4zSlj36UGvY8Nc/sgNEdC', 'cindy@example.com', 'Cindy', '13800000003', '热爱运动和志愿服务', 'USER', NOW())
ON DUPLICATE KEY UPDATE
  email = VALUES(email),
  nickname = VALUES(nickname),
  phone = VALUES(phone),
  bio = VALUES(bio);

INSERT INTO activities (id, title, category, location, start_time, end_time, capacity, description, publisher_id, status, created_at, updated_at)
VALUES
  (1, '校园音乐节志愿者招募', '志愿服务', '大学生活动中心', '2026-07-01 18:30:00', '2026-07-01 21:30:00', 80, '协助现场检票、引导、秩序维护，适合想参与大型活动组织的同学。', 1, 'PUBLISHED', NOW(), NOW()),
  (2, '前端 Vue 实战工作坊', '技术学习', '信息楼 302', '2026-07-05 14:00:00', '2026-07-05 17:00:00', 40, '从组件、路由到接口请求，完成一个小型前端功能。', 2, 'PUBLISHED', NOW(), NOW()),
  (3, '周末羽毛球友谊赛', '体育运动', '体育馆 2 号场', '2026-07-06 09:00:00', '2026-07-06 11:00:00', 24, '轻松组队，友谊第一，适合新手和进阶同学。', 3, 'PUBLISHED', NOW(), NOW()),
  (4, '校园摄影采风活动', '文化艺术', '南门广场', '2026-07-08 16:00:00', '2026-07-08 18:00:00', 30, '带上相机或手机，一起记录校园最美角落。', 4, 'PUBLISHED', NOW(), NOW()),
  (5, '考研经验分享会', '学业规划', '图书馆报告厅', '2026-07-10 19:00:00', '2026-07-10 21:00:00', 120, '邀请学长学姐分享备考资料、时间安排和心态调整经验。', 1, 'PUBLISHED', NOW(), NOW())
ON DUPLICATE KEY UPDATE
  title = VALUES(title),
  category = VALUES(category),
  location = VALUES(location),
  start_time = VALUES(start_time),
  end_time = VALUES(end_time),
  capacity = VALUES(capacity),
  description = VALUES(description),
  publisher_id = VALUES(publisher_id),
  status = VALUES(status),
  updated_at = NOW();

INSERT INTO registrations (id, user_id, activity_id, status, created_at)
VALUES
  (1, 1, 2, 'REGISTERED', NOW()),
  (2, 1, 3, 'REGISTERED', NOW()),
  (3, 2, 1, 'REGISTERED', NOW()),
  (4, 2, 4, 'REGISTERED', NOW()),
  (5, 3, 1, 'REGISTERED', NOW()),
  (6, 3, 5, 'REGISTERED', NOW()),
  (7, 4, 2, 'REGISTERED', NOW()),
  (8, 4, 3, 'REGISTERED', NOW())
ON DUPLICATE KEY UPDATE
  status = VALUES(status),
  created_at = VALUES(created_at);

INSERT INTO comments (id, user_id, activity_id, content, created_at)
VALUES
  (1, 2, 1, '这个志愿服务活动很适合锻炼组织能力。', NOW()),
  (2, 3, 2, '课程内容很实用，适合想入门前端的同学。', NOW()),
  (3, 4, 3, '羽毛球赛时间安排很友好，周末参加正好。', NOW()),
  (4, 1, 4, '摄影采风听起来很有意思，期待成片分享。', NOW()),
  (5, 2, 5, '考研分享会信息很全，能帮我少走很多弯路。', NOW())
ON DUPLICATE KEY UPDATE
  content = VALUES(content),
  created_at = VALUES(created_at);

INSERT INTO favorites (id, user_id, activity_id, created_at)
VALUES
  (1, 1, 1, NOW()),
  (2, 1, 5, NOW()),
  (3, 2, 2, NOW()),
  (4, 2, 4, NOW()),
  (5, 3, 3, NOW()),
  (6, 4, 1, NOW()),
  (7, 4, 2, NOW())
ON DUPLICATE KEY UPDATE
  created_at = VALUES(created_at);
