# 三人分工与 Git 分支流程

## 分工

| 成员 | 负责模块 | 分支示例 |
| --- | --- | --- |
| A 同学 | 用户注册、登录、JWT 鉴权、个人信息管理 | feature/user-auth, feature/user-profile |
| B 同学 | 活动发布、编辑、删除、活动列表和详情 | feature/activity-crud |
| C 同学 | 报名、评论、收藏、数据可视化、AI 文案接口 | feature/registration, feature/comment-favorite, feature/dashboard-ai |

## 分支规范

- main: 最终稳定版本
- dev: 日常集成分支
- feature/xxx: 每个新功能一个分支
- bugfix/xxx: 每个 bug 一个分支

## 开发流程

```bash
git checkout dev
git pull origin dev
git checkout -b feature/activity-crud
```

开发完成后：

```bash
git add .
git commit -m "feat: add activity crud"
git push origin feature/activity-crud
```

然后在 GitHub 创建 Pull Request，方向是：

```text
feature/activity-crud -> dev
```

验收完成后：

```text
dev -> main
```

## 推荐提交信息

```text
feat: add user login
feat: add activity registration
fix: prevent duplicate registration
docs: add api document
```

