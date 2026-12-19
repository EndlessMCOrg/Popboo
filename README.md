# Popboo

[简体中文](#简体中文) | [English (US)](#english-us)

> **AI 生成声明**：本项目包含 AI 生成内容，代码仅供正常使用、参考和学习，**请不要将其再次用于 AI 训练**！
> **AI Generated Disclaimer**: This project contains AI-generated content. The code is provided for normal use, reference, and learning only. **Please do not use it for AI training again!**

[![License](https://img.shields.io/badge/license-Apache_2.0-blue.svg)](LICENSE)
[![Version](https://img.shields.io/badge/version-1.2-informational.svg)](https://github.com/EndlessMCOrg/Popboo/releases)

---

## 简体中文

### 简介

Popboo（爆竹声中一命除）是一个面向 Bukkit/Spigot/Paper/Purpur/Folia 服务器的插件。它把竹子及其制品当作“爆竹”：当它们被火点燃或作为熔炉燃料燃烧时，会按概率在随机延迟后爆炸，并支持爆炸连锁引爆。

### 功能特性

- **方块燃烧引爆**：火出现或蔓延时，检查六个相邻方块；若为竹子及其制品，则按概率挂载爆竹并在延迟窗口内爆炸。
- **烧毁引爆**：已挂载的竹子方块被火烧毁时立即引爆；可选开启烧毁兜底，让未挂载的竹子方块也有概率在烧毁时爆炸。
- **熔炉燃料引爆**：竹子及其制品作为熔炉、高炉、烟熏炉燃料开始燃烧时，按概率在炉子位置挂载爆竹。
- **连锁引爆**：任意爆炸发生时，扫描附近已挂载的爆竹点并引爆，半径与单次数量均可配置。
- **跨版本兼容**：基于 Material 名称规则判定竹子制品，兼容 Minecraft 1.14+ 及 Folia 调度。

### 环境要求

- 服务端核心：Bukkit、Spigot、Paper、Purpur、Folia。
- Minecraft 版本：1.14+（竹子引入版本）。
- Java：8 或更高版本（目标字节码为 Java 8）。
- 构建工具：Maven（仅构建时需要）。

### 安装

1. 将构建生成的 `Popboo.jar` 放入服务器的 `plugins/` 目录。
2. 启动服务器，生成默认配置 `plugins/Popboo/config.yml`。
3. 按需修改配置后执行 `/popboo reload`，或重启服务器。

### 配置（`config.yml`）

- `enabled`：是否启用插件，默认 `true`。
- `chance.blockIgnite`：方块点火/火焰蔓延时，竹子方块被挂载的概率，默认 `0.6`。
- `chance.furnaceFuel`：竹子相关物品作为燃料开始燃烧时，被挂载的概率，默认 `0.3`。
- `blockBurnFallback.enabled`：是否启用烧毁兜底，默认 `false`。
- `blockBurnFallback.chance`：烧毁兜底的触发概率，默认 `0.2`。
- `delayTicks.min` / `delayTicks.max`：延迟爆炸时间窗口（ticks），默认 `10` / `60`。
- `explosion.power`：爆炸威力，默认 `4.5`。
- `explosion.createFire`：爆炸是否产生火焰，默认 `false`。
- `explosion.breakBlocks`：爆炸是否破坏方块，默认 `true`。
- `explosion.chainEnabled`：是否开启连锁引爆，默认 `true`。
- `explosion.chainRadius`：连锁半径（方块距离），默认 `6`。
- `explosion.chainMaxCount`：单次爆炸最多连锁引爆数量，默认 `20`。
- `furnace.cooldownTicks`：同一炉子位置的触发冷却（ticks），默认 `40`。
- `debug`：是否输出调试日志，默认 `false`。

常用调参建议：

- 想更频繁：提高 `chance.blockIgnite` / `chance.furnaceFuel`，并缩短 `delayTicks` 范围。
- 想更凶：提高 `explosion.power`，并保持 `breakBlocks: true`。
- 想更“爆竹”但不炸地形：设置 `breakBlocks: false`。

### 命令与权限

- `/popboo reload`：重载配置。
- `popboo.admin`：使用管理命令的权限，默认 OP 拥有。

### 竹子及其制品判定

为保证跨版本兼容，插件默认采用 Material 名称规则：

- `Material.name()` 包含 `BAMBOO` 的方块/物品：都视为竹子相关（例如 `BAMBOO_PLANKS`、`BAMBOO_TRAPDOOR` 等）。
- 额外白名单：`SCAFFOLDING`。

如果某个版本存在“竹子制品但名称不含 BAMBOO”，请打开 `debug: true` 后把控制台输出的 `fuel=xxx` 反馈到项目仓库。

### 排障

当出现“某个竹子制品不触发”时：

1. 将 `debug` 设为 `true`。
2. 执行 `/popboo reload`。
3. 复现一次（点火或燃料燃烧）。
4. 查看控制台关键日志：
   - `furnace_event ... fuel=XXX`
   - `furnace_armed ...` 或 `furnace_arm_skip ...`
   - `block_armed ...` 或 `block_arm_skip ...`
   - `chain_triggered ...`

### 构建

- JDK：8 或更高版本（目标字节码为 Java 8）。
- 构建工具：Maven。
- 执行 `mvn clean package` 生成插件。
- 默认版本号由 `pom.xml` 中的 `revision` 属性控制；构建时可覆盖，例如 `mvn -Drevision=1.2.1 clean package`。
- 构建产物位于 `target/Popboo-<版本>.jar`。

### 兼容性

- 支持核心：Bukkit、Spigot、Paper、Purpur、Folia。
- 目标版本：Minecraft 1.14+。
- Folia：通过反射检测区域调度器，存在时使用区域调度，否则回退到 Bukkit 主线程调度。

### 变更日志

- `1.2`：包名迁移至 `org.endlessmc.popboo`，更新作者与项目地址，补充开源许可证（现为 Apache-2.0），完善 `.gitignore`，清理无效代码与冗余逻辑，版本号步进至 `1.2`（支持构建时覆盖），`README.md` 改为简体中文与美式英语双语。
- `1.1`：支持方块燃烧、烧毁兜底、熔炉燃料与连锁引爆。

### 许可证

本项目使用 Apache License 2.0 许可证，详见 [LICENSE](LICENSE)。

Copyright (c) 2024-2026 EndlessMC Organization

---

## English (US)

### Overview

Popboo is a plugin for Bukkit/Spigot/Paper/Purpur/Folia servers that treats bamboo and bamboo-related items as firecrackers. When they are ignited or burn as furnace fuel, they may explode after a random delay, and explosions can chain-detonate nearby armed points.

### Features

- **Block ignition**: when fire appears or spreads, adjacent blocks are checked; bamboo-related blocks may be armed and explode after a random delay.
- **Burn detonation**: armed bamboo blocks explode immediately when burned away; an optional burn fallback lets unarmed bamboo blocks explode on burn with a chance.
- **Furnace fuel**: bamboo-related items used as fuel in furnaces, blast furnaces, and smokers may arm an explosion at the furnace location.
- **Chain detonation**: any explosion scans nearby armed points and detonates them, with configurable radius and per-explosion cap.
- **Cross-version compatibility**: bamboo-related materials are matched by Material name, supporting Minecraft 1.14+ and Folia scheduling.

### Requirements

- Server cores: Bukkit, Spigot, Paper, Purpur, and Folia.
- Minecraft version: 1.14+ (the version that introduced bamboo).
- Java: 8 or newer (the project targets Java 8 bytecode).
- Build tool: Maven (build only).

### Installation

1. Place the built `Popboo.jar` into the server's `plugins/` directory.
2. Start the server to generate the default configuration at `plugins/Popboo/config.yml`.
3. Edit the configuration as needed and run `/popboo reload`, or restart the server.

### Configuration (`config.yml`)

- `enabled`: enable or disable the plugin, default `true`.
- `chance.blockIgnite`: chance to arm bamboo blocks when ignited or when fire spreads nearby, default `0.6`.
- `chance.furnaceFuel`: chance to arm when bamboo-related items start burning as furnace fuel, default `0.3`.
- `blockBurnFallback.enabled`: enable the burn fallback, default `false`.
- `blockBurnFallback.chance`: burn fallback chance, default `0.2`.
- `delayTicks.min` / `delayTicks.max`: delayed explosion window in ticks, default `10` / `60`.
- `explosion.power`: explosion power, default `4.5`.
- `explosion.createFire`: whether explosions create fire, default `false`.
- `explosion.breakBlocks`: whether explosions break blocks, default `true`.
- `explosion.chainEnabled`: enable chain detonation, default `true`.
- `explosion.chainRadius`: chain radius in blocks, default `6`.
- `explosion.chainMaxCount`: maximum chained triggers per explosion, default `20`.
- `furnace.cooldownTicks`: per-furnace cooldown in ticks, default `40`.
- `debug`: enable debug logs, default `false`.

Tuning tips:

- For more frequent explosions: increase `chance.blockIgnite` / `chance.furnaceFuel` and shorten the `delayTicks` range.
- For stronger explosions: increase `explosion.power` and keep `breakBlocks: true`.
- For a firecracker feel without terrain damage: set `breakBlocks: false`.

### Commands and Permissions

- `/popboo reload`: reload the configuration.
- `popboo.admin`: permission for admin commands, granted to OPs by default.

### Bamboo Matching

To keep cross-version compatibility, the plugin matches Material names by default:

- Blocks/items whose `Material.name()` contains `BAMBOO` are treated as bamboo-related (for example, `BAMBOO_PLANKS` and `BAMBOO_TRAPDOOR`).
- Additional whitelist: `SCAFFOLDING`.

If a version has a bamboo-related item whose name does not contain `BAMBOO`, enable `debug: true` and report the `fuel=xxx` console output to the project repository.

### Troubleshooting

When a bamboo-related item does not trigger:

1. Set `debug` to `true`.
2. Run `/popboo reload`.
3. Reproduce the issue (ignite a block or burn fuel).
4. Check the key console logs:
   - `furnace_event ... fuel=XXX`
   - `furnace_armed ...` or `furnace_arm_skip ...`
   - `block_armed ...` or `block_arm_skip ...`
   - `chain_triggered ...`

### Building

- JDK: 8 or newer (the project targets Java 8 bytecode).
- Build tool: Maven.
- Run `mvn clean package` to build the plugin.
- The default version is controlled by the `revision` property in `pom.xml`; it can be overridden at build time, for example: `mvn -Drevision=1.2.1 clean package`.
- The output is `target/Popboo-<version>.jar`.

### Compatibility

- Supported cores: Bukkit, Spigot, Paper, Purpur, and Folia.
- Target version: Minecraft 1.14+.
- Folia: the region scheduler is detected via reflection and used when available; otherwise scheduling falls back to the Bukkit main thread.

### Changelog

- `1.2`: migrated the package to `org.endlessmc.popboo`, updated authors and project URL, added an open-source license (now Apache-2.0), improved `.gitignore`, removed dead code and redundant logic, bumped the version to `1.2` (overridable at build time), and made `README.md` bilingual (Simplified Chinese and English (US)).
- `1.1`: added block ignition, burn fallback, furnace fuel, and chain detonation.

### License

This project is licensed under the Apache License 2.0. See [LICENSE](LICENSE) for details.

Copyright (c) 2024-2026 EndlessMC Organization

---

## 致谢 / Thanks

- Bukkit/Spigot/Paper 社区 / community
- Purpur/Folia 项目 / projects
- pama1234 的经济支持 / financial support
