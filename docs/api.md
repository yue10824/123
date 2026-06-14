# API 接口说明

Base URL: `http://localhost:8080/api`

## 用户

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| POST | /auth/register | 用户注册 |
| POST | /auth/login | 用户登录 |
| GET | /users/me | 查看个人信息 |
| PUT | /users/me | 修改个人信息 |

## 活动

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| GET | /activities | 活动列表 |
| GET | /activities/{id} | 活动详情 |
| POST | /activities | 发布活动 |
| PUT | /activities/{id} | 编辑活动 |
| DELETE | /activities/{id} | 删除活动 |

## 报名

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| POST | /activities/{id}/registrations | 报名活动 |
| DELETE | /activities/{id}/registrations | 取消报名 |
| GET | /users/me/registrations | 查看我的报名 |
| GET | /activities/{id}/registrations | 查看活动报名信息 |

## 评论

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| GET | /comments/activity/{activityId} | 查看活动评论 |
| POST | /activities/{activityId}/comments | 评论活动 |

## 收藏

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| POST | /activities/{id}/favorites | 收藏活动 |
| DELETE | /activities/{id}/favorites | 取消收藏 |
| GET | /users/me/favorites | 我的收藏 |

## 数据与 AI

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| GET | /stats/overview | 数据可视化统计 |
| POST | /ai/activity-copy | DeepSeek AI 活动文案生成 |

## DeepSeek 配置

后端通过环境变量读取 DeepSeek API Key，不要把 Key 写入代码。

PowerShell:

```powershell
$env:DEEPSEEK_API_KEY="your_new_deepseek_api_key"
$env:DEEPSEEK_MODEL="deepseek-v4-flash"
```

默认配置：

| 配置 | 默认值 |
| --- | --- |
| DEEPSEEK_BASE_URL | https://api.deepseek.com |
| DEEPSEEK_MODEL | deepseek-v4-flash |

如果没有配置 `DEEPSEEK_API_KEY`，接口会返回本地模拟文案，方便演示。

