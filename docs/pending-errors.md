# 已发现但未立即修改的错误清单

## 1. 异步操作日志报错（报名成功后出现）
- 时间：2026-03-26 18:55
- 模块：`boot-framework` / `boot-module-system`
- 现象：报名接口主流程成功入库，但异步日志线程报错。
- 关键报错：`javax.validation.ConstraintViolationException: createOperateLog.arg0.userId: 用户编号不能为空`
- 当前影响：
  - 不影响报名主流程成功（SQL 已执行成功）
  - 会导致操作日志留痕不完整
  - 会持续污染错误日志，增加排障噪音
- 当前状态：未修改

## 2. RaceCountryDO 主键注解缺失告警
- 时间：2026-03-26 11:21
- 模块：`boot-module-competition`
- 现象：启动时出现 MyBatis-Plus 告警。
- 关键告警：
  - `Can not find table primary key in Class: "com.srwasu.module.race.dal.dataobject.country.RaceCountryDO"`
  - `Not found @TableId annotation, Cannot use Mybatis-Plus 'xxById' Method`
- 当前影响：
  - 若使用 `xxById` 相关方法，存在运行风险
  - 当前流程未见直接阻断启动
- 当前状态：未修改

## 3. Maven 模型告警（依赖重复）
- 时间：2026-03-26 11:19 ~ 11:23
- 模块：`boot-module-competition-biz`、`boot-module-ozon-biz`
- 现象：编译通过，但 Maven 给出重复依赖告警。
- 关键告警：
  - `junit:junit` 重复声明（competition-biz）
  - `boot-module-ozon-api` 依赖版本声明冲突（ozon-biz）
- 当前影响：
  - 当前不阻断编译
  - 可能影响后续构建稳定性和可维护性
- 当前状态：未修改

---

> 说明：本清单仅记录“已发现但未立即修改”的问题，便于后续集中治理。
