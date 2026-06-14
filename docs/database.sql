CREATE DATABASE IF NOT EXISTS activity_system
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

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
