# 数据分析平台

## 🛠 技术栈
- Frontend: Vue 3 + TailwindCSS + ECharts
- Backend: Spring Boot 3 + Java 17
- Database: MySQL 8.0

## 🚀 启动指南 (How to Run)
1. 确保 Docker Desktop 已启动。
2. 在根目录执行：`docker compose up --build`
3. 等待容器启动完成...

## 🔗 服务地址 (Services)
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080/api
- Database: localhost:3306 (user: root / pass: root)

## 🧪 测试账号
- Admin: admin / 123456

## 🐳 Docker 配置
本项目完全容器化，使用 `docker-compose.yml` 编排。
- **Database**: 使用 `mysql:8.0`，数据持久化挂载到 `db_data` volume。初始化脚本位于 `init.sql`。
- **Backend**: 多阶段构建，基于 `maven` 和 `eclipse-temurin` 镜像。
- **Frontend**: 多阶段构建，基于 `node` 和 `nginx` 镜像。

## ✨ 功能特性
1. **登录页**: 现代化的登录界面，包含默认账号提示。
2. **数据大盘**: 包含三种图表展示销售数据：
    - 柱状图 (Bar Chart): 各品类销售额。
    - 饼图 (Pie Chart): 各区域销售占比。
    - 折线图 (Line Chart): 销售趋势分析。
3. **自适应**: 支持响应式布局，适配不同屏幕尺寸。