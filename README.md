# SFIllegalActivities (SFDrugs)

一个 Slimefun4 附属插件：往游戏里加入毒品产业链、帮派 Boss、纳米动力装甲等「非法活动」内容。

## 项目定位

- 插件名 `SFDrugs`（仓库托管名 `SFIllegalActivities`），入口类 `me.cworldstar.sfdrugs.SFDrugs`
- 目标版本：Minecraft `api-version: 1.19`（已验证可跑 1.20.1+）
- 硬依赖：Slimefun4；软依赖：InfinityExpansion、WorldEdit / FastAsyncWorldEdit
- 进度玩法：Compounder 起步 → 毒品合成链 → 神秘商人图纸 → 公司/红狼 Boss 掉落装备

## 安装

1. 服务器需要安装 Paper 1.19+ 与 [Slimefun4](https://github.com/SlimefunGuguProject/Slimefun4)
2. 将插件 jar 放入 `plugins/` 目录，重启服务器

## 命令

| 命令 | 权限 | 说明 |
| --- | --- | --- |
| `/test` | `sfdrugs.dev.test` | 测试 Boss 战斗 |
| `/give_upgrade` | `sfdrugs.dev.give_upgrade` | 给予升级组件 |
| `/refresh_trader <trader/all>` | `sfdrugs.dev.refresh_trader` | 刷新商人 |

以上均为管理员/开发者用命令，无普通玩家命令。

## 构建

构建产物 `build/libs/SFDrugs-<version>-all.jar`（已 shade InfinityLib 并 relocate）：

```bash
./gradlew clean build
```

## 兼容性

CI 在每次 push/PR 时对 Paper 版本矩阵跑「真实开服加载」测试（见 `.github/workflows/test-compatibility.yml`）。

## 反馈

遇到问题请使用 [Issue 模板](https://github.com/balugaq/SFIllegalActivities/issues/new/choose)，并附上完整服务端日志。
