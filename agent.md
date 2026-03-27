# Agent

## 系统概览
跨境电商竞赛平台，采用「Java 多模块后端 + Vue 前端」架构，覆盖教、学、训、赛一体化业务。

## 架构
- 后端：Spring Boot 2.7 + Maven 多模块（`boot-server` 聚合 `system/infra/member/competition/teaching/bi` 及多平台模块）。
- 前端：Vue3 + Vite + Element Plus（主前端 `srwasu-cbec-web`，调试前端 `ui-debug-project`）。

## 业务模块
- 平台公共能力：系统管理、基础设施、会员体系。
- 竞赛与教学：竞赛管理、教学流程、数据分析（BI）。
- 平台扩展：Amazon、Shopee、Lazada、Ozon、TikTok、AliExpress、B2B 等跨境场景模块。

## 运行依赖
MySQL（主数据源）、Redis；可扩展接入 Quartz、MQ（RocketMQ/RabbitMQ/Kafka）。

## 本地环境基线（开发约定）
- JDK 8（必须是 Java 8 / 1.8）
- Maven 3.8+（项目未内置 `mvnw`，需本机安装 Maven）
- Node.js 18 LTS（项目要求 `>=16`，建议 18）
- pnpm 8.6+
- MySQL 8.x
- Redis 6.x（7.x 也可）

## 一句话
这是一个面向跨境电商教学与竞赛场景的模块化全栈系统，强调可扩展、多平台、可运营。

## 协作约定
- 每次完成代码/配置/文档修改后，需在 `docs/change-log.md` 追加一条变更记录。
