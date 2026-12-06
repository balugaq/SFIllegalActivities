# AGENTS.md — SFIllegalActivities 操作契约

> 本文件是 AI 编程助手与本仓库开发者的**操作契约**。所有改动（代码、构建、文档）均须遵守本文约定。

## TL;DR

1. 本仓库是 **Minecraft Paper + Slimefun4 附属插件**（Java 17 语义 / Gradle Kotlin DSL），改动必须通过 `./gradlew clean build` 验收后才能提交。
2. 本地直接在 `master` 分支开发；提交信息遵循 Conventional Commits；推送由开发者本人执行。
3. 禁止：`git push -f`、改动物品/Slimefun ID（存量 ID 被 config/存档引用）、`System.out.println`（用 `getLogger()`）。

## 1. 项目身份

| 维度 | 事实 |
| --- | --- |
| 定位 | Slimefun4 附属，毒品产业链 + Boss + 动力装甲玩法 |
| 入口类 | `me.cworldstar.sfdrugs.SFDrugs`（`extends JavaPlugin`） |
| 版本目标 | Java 17（`options.release = 17`）、`api-version: 1.19`、Slimefun4 2025.1（JitPack） |
| 构建 | Gradle Kotlin DSL + Shadow（`com.gradleup.shadow` 9.x）；shade InfinityLib 并 relocate 到 `me.cworldstar.sfdrugs.infinitylib`；产物 `build/libs/SFDrugs-<version>-all.jar` |
| 版本号 | 唯一来源 `gradle.properties` 的 `version=`；`plugin.yml` 用 `${version}` 占位符，由 `processResources` 注入 |
| 依赖 | compileOnly：spigot-api / Slimefun4（排除 dough-api）/ FAWE（经 `bom-newest` 平台对齐版本）；implementation（shade）：InfinityLib |

## 2. 包地图

| 包 | 职责 |
| --- | --- |
| `me.cworldstar.sfdrugs` | 主类 `SFDrugs`（启动/命令注册） |
| `...sfdrugs.utils` | `Items`（**所有物品定义与注册集中在此**）、`Constants`、`Texts` 等工具 |
| `...sfdrugs.implementations` | 机器与玩法：`NaniteSynthesizer`、`Centrifuge`、`Dryer`、`MoneyPrinter`、`CorporationTradingTerminal` 等；子包 `bosses` / `traders` / `powerarmor` / `loot` / `multiblocks` / `inworldcrafting` / `gui` / `commands` / `events` / `world` 等 |
| `src/main/resources` | `plugin.yml`、`config.yml`、`corporate_building.schem`（多方块结构） |

## 3. 决策树

- **新增物品/机器**：在 `Items` 里定义 `SlimefunItemStack`（ID 前缀 `SFDRUGS_`）并在同一处注册；配方若用 `RecipeType.SMELTERY`，输入放在数组前部，输出由 `getRecipeOutput()` 提供。
- **新增配方**：注意配方类型本身的规则（如加热压力舱、冶炼炉各自的格式约束），不确定时对照 Slimefun 源码。
- **新增命令**：同步更新 `plugin.yml` 的 `commands` + `permissions`，实现类放 `implementations.commands`。
- **改 `plugin.yml`**：`version:` 必须保持 `${version}` 占位符，禁止写死。

## 4. CI 验收

- `build.yml`：JDK 17，push/PR 触发，`./gradlew`（提交信息 `[ci skip]` 开头可跳过）。
- `test-compatibility.yml`：矩阵 `1.20.1,26.2`（可在 workflow_dispatch 覆盖），下载 Slimefun4 真实开服，以 `Done (` 与 `Enabling/Disabling` 日志判定加载成败；按 Paper API 返回的最低 Java 自动切 JDK 21/25。
- `release.yml`：`gradle.properties` 的 `version` 变更且无同名 tag 时自动打 `v<version>` 发布。
- `dependabot.yml`：gradle 依赖月度检查。
- `gradlew` 的 git mode 必须是 `100755`（Windows 提交后用 `git update-index --chmod=+x gradlew` 修正）。

## 5. 已知债务

- `config.yml` 大部分配置项代码里未完整消费（原仓库遗留），改配置相关逻辑前先确认实际生效路径。
- 旧 Maven 仓库痕迹：`sonar.organization` 配置随 pom.xml 删除，如需 SonarCloud 请另行接入。
