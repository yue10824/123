USE activity_system;

INSERT INTO users (id, username, password, email, nickname, phone, bio, role, created_at)
VALUES
  (1, 'demo', '$2a$10$8zuLN0lybfclQGbFg7jWMu.EDDV0QioU4zSlj36UGvY8Nc/sgNEdC', 'demo@example.com', '演示用户', '13800000000', '校园活动爱好者', 'USER', NOW())
ON DUPLICATE KEY UPDATE username = username;

INSERT INTO activities (id, title, category, location, start_time, end_time, capacity, description, publisher_id, status, created_at)
VALUES
  (1, '校园音乐节志愿者招募', '志愿服务', '大学生活动中心', '2026-07-01 18:30:00', '2026-07-01 21:30:00', 80, '协助现场检票、引导、秩序维护，适合想参与大型活动组织的同学。', 1, 'PUBLISHED', NOW()),
  (2, '前端 Vue 实战工作坊', '技术学习', '信息楼 302', '2026-07-05 14:00:00', '2026-07-05 17:00:00', 40, '从组件、路由到接口请求，完成一个小型前端功能。', 1, 'PUBLISHED', NOW()),
  (3, '周末羽毛球友谊赛', '体育运动', '体育馆 2 号场', '2026-07-06 09:00:00', '2026-07-06 11:00:00', 24, '轻松组队，友谊第一，适合新手和进阶同学。', 1, 'PUBLISHED', NOW())
ON DUPLICATE KEY UPDATE title = VALUES(title);

