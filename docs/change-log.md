# 修改日志（Change Log）

> 用途：记录本项目每次有效修改，便于回溯、联调和排障。

## 记录规范
- 每次代码、配置、脚本、文档变更都追加一条。
- 一次需求可拆成多条，按模块记录。
- 统一使用北京时间（UTC+8）。
- 建议在提交代码前或提交后立即补充。

## 日志格式（复制使用）

```md
## YYYY-MM-DD HH:mm
- 变更人：
- 分支：
- 模块：
- 变更类型：feat | fix | refactor | docs | chore | ops
- 变更说明：
- 影响范围：
- 验证结果：
- 关联文件：
```

---

## 2026-03-25 16:36
- 变更人：Codex
- 分支：main
- 模块：仓库配置
- 变更类型：chore
- 变更说明：优化 `.gitignore`，新增本地数据库大文件与备份文件忽略规则，避免超大文件再次进入版本库。
- 影响范围：Git 提交与推送流程
- 验证结果：规则生效；后续可阻止 `script/docker/cbec_data.sql` 这类文件被跟踪
- 关联文件：`.gitignore`

## 2026-03-25 16:39
- 变更人：Codex
- 分支：main
- 模块：仓库历史
- 变更类型：ops
- 变更说明：清理历史中的超大 SQL 文件并强制推送 `main`，解决 GitHub 100MB 限制导致的 push 失败。
- 影响范围：Git 历史（提交哈希重写）
- 验证结果：`main -> origin/main` 推送成功
- 关联文件：`script/docker/cbec_data.sql`（从历史移除）

## 2026-03-25 17:00
- 变更人：Codex
- 分支：main
- 模块：项目文档
- 变更类型：docs
- 变更说明：新增系统高度概括文档 `agent.md`。
- 影响范围：文档
- 验证结果：文档可读、内容简洁
- 关联文件：`agent.md`

## 2026-03-25 17:10
- 变更人：Codex
- 分支：main
- 模块：项目文档
- 变更类型：docs
- 变更说明：新增并更新本地开发调试文档，整理为 8 个启动与排障环节。
- 影响范围：本地开发流程
- 验证结果：命令与路径已核对
- 关联文件：`docs/local-dev.md`

## 2026-03-25 17:29
- 变更人：Codex
- 分支：main
- 模块：竞赛报名（后端）
- 变更类型：fix
- 变更说明：补齐赛道附件上传与状态查询接口，并兼容历史拼写 `attchmentStatus`，修复前端 404。
- 影响范围：`/admin-api/race/tracks/social/*`、`/admin-api/race/tracks/school/*`
- 验证结果：`mvn -pl boot-module-competition/boot-module-competition-biz -am -DskipTests compile` 成功
- 关联文件：
  - `boot-module-competition/.../TrackController.java`
  - `boot-module-competition/.../TrackService.java`
  - `boot-module-competition/.../TrackServiceImpl.java`
  - `boot-module-competition/.../TracksMapper.java`
  - `boot-module-competition/.../TracksMapper.xml`
  - `boot-module-competition/.../vo/*Attachment*.java`
  - `boot-module-competition/.../SocialTracksDO.java`
  - `boot-module-competition/.../SchoolTracksDO.java`

## 2026-03-25 18:30
- 变更人：Codex
- 分支：main
- 模块：联调排查
- 变更类型：ops
- 变更说明：定位“改完仍 404”原因为运行中 `boot-server.jar` 为旧版本；重打包并重启后恢复正常。
- 影响范围：本地运行环境
- 验证结果：问题复现关闭，页面恢复
- 关联文件：`boot-server/target/boot-server.jar`（运行产物）

## 2026-03-26 10:50
- 变更人：Codex
- 分支：main
- 模块：项目文档
- 变更类型：docs
- 变更说明：补充并统一本地环境基线（JDK8/Maven3.8+/Node18/pnpm8.6+/MySQL8/Redis6-7），并更新前端启动命令为 `pnpm` 优先。
- 影响范围：本地开发启动说明
- 验证结果：文档与仓库脚本、`packageManager` 约束一致
- 关联文件：`agent.md`、`docs/local-dev.md`

## 2026-03-26 10:54
- 变更人：Codex
- 分支：main
- 模块：项目文档
- 变更类型：docs
- 变更说明：将本地开发文档改为纯步骤命令格式，按 1-6 顺序给出启动执行命令，移除冗余解释。
- 影响范围：本地开发启动说明
- 验证结果：文档结构清晰，可直接按步骤执行
- 关联文件：`docs/local-dev.md`

## 2026-03-26 10:55
- 变更人：Codex
- 分支：main
- 模块：项目文档
- 变更类型：docs
- 变更说明：在后端启动步骤新增 IDE 直接启动方式（推荐），保留 Jar 启动作为可选，避免开发时每次重新打包。
- 影响范围：本地开发启动说明
- 验证结果：后端步骤已包含 IDE 直启说明与启动类路径
- 关联文件：`docs/local-dev.md`

## 2026-03-26 11:19
- 变更人：Codex
- 分支：main
- 模块：Lazada 模块
- 变更类型：fix
- 变更说明：修复 `LazadaFanCouponController` 包名与目录不一致导致的 Spring 启动失败。
- 影响范围：后端启动流程、Lazada 粉丝券控制器 Bean 装配
- 验证结果：`mvn -pl boot-module-lazada/boot-module-lazada-biz -am -DskipTests compile` 成功
- 关联文件：`boot-module-lazada/boot-module-lazada-biz/src/main/java/com/srwasu/module/lazada/controller/admin/fancoupon/LazadaFanCouponController.java`

## 2026-03-26 11:23
- 变更人：Codex
- 分支：main
- 模块：Lazada 模块
- 变更类型：fix
- 变更说明：修复 `LazadaOtherCouponServiceImpl` 包名与目录不一致导致的 Bean 实例化失败。
- 影响范围：后端启动流程、Lazada 其他优惠券服务装配
- 验证结果：`mvn -pl boot-module-lazada/boot-module-lazada-biz -am -DskipTests compile` 成功
- 关联文件：`boot-module-lazada/boot-module-lazada-biz/src/main/java/com/srwasu/module/lazada/service/othercoupon/LazadaOtherCouponServiceImpl.java`

## 2026-03-26 18:59
- 变更人：Codex
- 分支：main
- 模块：项目文档
- 变更类型：docs
- 变更说明：新增“已发现但未立即修改的错误清单”文档，汇总当前遗留问题与影响。
- 影响范围：问题追踪与后续治理
- 验证结果：文档已创建，内容可直接用于排期处理
- 关联文件：`docs/pending-errors.md`

## 2026-03-26 19:13
- 变更人：Codex
- 分支：main
- 模块：登录页（前端）
- 变更类型：fix
- 变更说明：修复登录页“返回”逻辑，移除写死线上域名跳转，改为优先 `history.back()`，避免本地联调返回后进入 `aicbec.cn`。
- 影响范围：`srwasu-cbec-web` 登录页返回链路
- 验证结果：代码已更新；返回入口不再固定跳线上域名
- 关联文件：`srwasu-cbec-web/src/views/Login/components/LoginForm.vue`

## 2026-03-26 19:56
- 变更人：Codex
- 分支：main
- 模块：参赛者正式竞赛页（前端）
- 变更类型：fix
- 变更说明：修复 Shopee 条目二次进入时无法跳转的问题，原因是分支仅 `return "/shopee"` 返回字符串未触发路由；改为 `router.push('/shopee')`。
- 影响范围：`/contestant/competition` 页面的 Shopee「开始比赛/答案修改」跳转
- 验证结果：代码逻辑已修正，满足条件时会实际导航到 `/shopee`
- 关联文件：`srwasu-cbec-web/src/views/contestant/competition/index.vue`

## 2026-03-26 20:18
- 变更人：Codex
- 分支：main
- 模块：参赛者正式竞赛页（前端）
- 变更类型：fix
- 变更说明：修复团队承诺书/团队形象照上传后文件名不回显问题，新增 URL 提取文件名逻辑并在状态回填时写入 `item.fileName`。
- 影响范围：`/contestant/competition` 页面 AI 赛道文件展示
- 验证结果：代码已更新；列表刷新后可显示已上传文件名
- 关联文件：`srwasu-cbec-web/src/views/contestant/competition/index.vue`

## 2026-03-26 20:28
- 变更人：Codex
- 分支：main
- 模块：登录页（前端）
- 变更类型：fix
- 变更说明：调整登录页“返回”按钮逻辑为固定跳转首页，避免基于历史记录返回到非首页页面。
- 影响范围：`srwasu-cbec-web` 登录页返回行为
- 验证结果：点击返回将直接跳转 `/`
- 关联文件：`srwasu-cbec-web/src/views/Login/components/LoginForm.vue`

## 2026-03-26 20:33
- 变更人：Codex
- 分支：main
- 模块：登录页（前端）
- 变更类型：fix
- 变更说明：将登录页“返回”按钮目标从当前站点首页改为本地报名入口地址 `http://localhost:5173`。
- 影响范围：本地联调返回路径
- 验证结果：点击返回将跳转到 `http://localhost:5173`
- 关联文件：`srwasu-cbec-web/src/views/Login/components/LoginForm.vue`
