# 四个模块分支推送方案

项目可以按 4 个功能模块拆分到 GitHub 分支展示。

## 模块 1：用户管理模块

分支：

```text
feature/user-module
```

功能：

- 用户注册
- 用户登录
- JWT 鉴权
- 个人信息查看与修改

主要文件：

```text
backend/src/main/java/com/example/activity/controller/AuthController.java
backend/src/main/java/com/example/activity/controller/UserController.java
backend/src/main/java/com/example/activity/config/
frontend/src/views/LoginView.vue
frontend/src/views/ProfileView.vue
frontend/src/stores/auth.js
```

## 模块 2：活动管理模块

分支：

```text
feature/activity-module
```

功能：

- 发布活动
- 编辑活动
- 删除活动
- 活动列表
- 活动详情

主要文件：

```text
backend/src/main/java/com/example/activity/controller/ActivityController.java
backend/src/main/java/com/example/activity/entity/Activity.java
backend/src/main/java/com/example/activity/repository/ActivityRepository.java
frontend/src/views/HomeView.vue
frontend/src/views/ActivityDetailView.vue
frontend/src/views/ActivityEditView.vue
```

## 模块 3：报名、评论、收藏模块

分支：

```text
feature/interaction-module
```

功能：

- 用户报名活动
- 查看报名信息
- 用户评论活动
- 收藏感兴趣的活动

主要文件：

```text
backend/src/main/java/com/example/activity/controller/RegistrationController.java
backend/src/main/java/com/example/activity/controller/CommentController.java
backend/src/main/java/com/example/activity/controller/FavoriteController.java
backend/src/main/java/com/example/activity/entity/Registration.java
backend/src/main/java/com/example/activity/entity/Comment.java
backend/src/main/java/com/example/activity/entity/Favorite.java
frontend/src/views/ActivityDetailView.vue
frontend/src/views/ProfileView.vue
```

## 模块 4：数据展示与 AI 模块

分支：

```text
feature/dashboard-ai-module
```

功能：

- 数据可视化统计
- 热门活动展示
- DeepSeek AI 活动文案生成

主要文件：

```text
backend/src/main/java/com/example/activity/controller/StatsController.java
backend/src/main/java/com/example/activity/controller/AiController.java
frontend/src/views/DashboardView.vue
docs/api.md
```

## 推送命令

```bash
git push -u origin feature/user-module
git push -u origin feature/activity-module
git push -u origin feature/interaction-module
git push -u origin feature/dashboard-ai-module
```

如果还要推送主分支：

```bash
git push -u origin main
git push -u origin dev
```

