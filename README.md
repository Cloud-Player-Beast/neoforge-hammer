# NeoForge Hammer

**NeoForge Hammer**（mod id `neoforge_hammer`，MC 1.21.1 / NeoForge 21.1.x）是 **StaTech Companion Mod**（mod id `stcm`，v1.0.7）中 “NeoForge Hammer” 的**独立、非官方移植版**。StaTech Companion Mod 是整合包 **StaTech Industry 2**（此前需求资料中写作 “Statech Industry2”，实指该整合包）的配套模组。本项目只把这一个锤子拆成单独模组，并适配到 NeoForge 1.21.1。

本仓库不是 Statech/StaTech Industry 2 官方发布，与原作者、整合包团队无隶属关系，亦未获其背书。原作者未对本移植进行审核或背书。

## 来源与致谢（Provenance）

> **来源声明**：本模组（NeoForge Hammer，mod id `neoforge_hammer`）是 **StaTech Companion Mod**（mod id `stcm`，v1.0.7）中 NeoForge Hammer 的独立移植版；StaTech Companion Mod 是整合包 **StaTech Industry 2** 的配套模组。原模组作者：TheStaticVoid（其发布元数据署名 `staitc`，GitHub 账号 `TheStaticVoid`，上游仓库 `TheStaticVoid/StaTech-Companion-Mod`，来自原 jar 元数据，未在线复核）。移植与适配：Cloud-Player-Beast。本模组为非官方移植，与原作者及 StaTech Industry 2 整合包团队无隶属关系，亦未获原作者背书。仅移植并适配到 Minecraft 1.21.1 / NeoForge。原模组中该锤子的实现大部分取自 Modern Industrialization 的 Forge Hammer（依 MIT 许可，版权归 Azercoco & Technici4n 等原作者所有）。原模组在元数据中声明 MIT 许可；本模组保留上游版权与许可声明。

> **Provenance**: NeoForge Hammer (mod id `neoforge_hammer`) is an independent port of the NeoForge Hammer from **StaTech Companion Mod** (mod id `stcm`, v1.0.7), the companion mod for the **StaTech Industry 2** modpack. Original author: TheStaticVoid (credited as `staitc` in the original mod metadata; GitHub `TheStaticVoid/StaTech-Companion-Mod`, taken from the original jar metadata and not re-verified online). Port and adaptation: Cloud-Player-Beast. This is an unofficial port, not affiliated with or endorsed by the original author or the StaTech Industry 2 team. Ported and adapted for Minecraft 1.21.1 / NeoForge only. The hammer in the original mod is largely derived from Modern Industrialization's Forge Hammer implementation (MIT licensed; copyright Azercoco & Technici4n and contributors). The original mod declares the MIT license in its metadata; upstream copyright and license notices are retained.

许可与第三方声明见 [LICENSE](LICENSE) 与 [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES)（两者也随 jar 分发）。上游事实依据来自本地 `stcm-1.0.7.jar` / 反编译参考的元数据与 `Modern-Industrialization-2.5.12/2.5.14.jar`；未在线核实原项目的版权年份/权利人版权行，未编造任何年份、许可证或项目链接。

## 功能（以 0.1.1 代码为准）

- 新增独立模组内容 `neoforge_hammer:neoforge_hammer`：单方块、其方块物品、方块实体、菜单、客户端界面，以及只包含本锤子物品的独立创造模式标签页 `neoforge_hammer:main`（中英文名均为 “NeoForge Hammer / NeoForge 锤”）。
- **单方块即时合成台（MI Forge Hammer 的 GUI 版本）**：没有多方块、没有能量/流体、没有后台 tick 自动加工。右键打开界面；界面为 1 格输入 + 1 格工具 + 1 格输出 + 玩家背包/快捷栏。
- 放入材料后按配方列出可做条目（最多显示 4 列 × 3 行图标，悬停显示产物提示，点击图标选择配方）；取出输出槽产物时即时消耗对应数量的输入，并按配方要求消耗工具耐久（工具损坏时播放音效/清空槽位）；不需要工具的配方（`hammerDamage == 0`）直接出产物。
- 配方读取自 Modern Industrialization 的 `forge_hammer` 配方类型；工具槽只接受 MI 的锻造工具标签 `ForgeTool.TAG`；同一产物去重、排序、选中保持、快捷移动与 EMI 风格的“填入配方”服务端逻辑（`HammerMoveRecipePayload` / `moveRecipe`）与旧实现保持一致。
- 网络载荷 `neoforge_hammer:neoforge_hammer_move_recipe`（协议版本 `1`）随模组注册；0.1.0 未内置 EMI 处理器，因此没有仓内发送者（休眠协议，仅保留既有能力）。
- 用两条原版无序合成在工作台互换：`modern_industrialization:forge_hammer` ↔ `neoforge_hammer:neoforge_hammer`。这两条数据配方带 `neoforge:mod_loaded("modern_industrialization")` 条件；由于 MI 已是硬前置，运行时该条件恒满足。
- 方块属性与掉落表：金属地图色、硬度 6.0、爆炸抗性 1200、铁砧音效、需要正确工具才掉落（镐可采、需要石质工具）；破坏时掉出内部 3 格物品。无指令、无配置项、无自定义网络频道以外的扩展。

## 依赖与安装

| 项目 | 要求 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x（构建针对 21.1.262，依赖区间 `[21.1,)`） |
| Java | 21 |
| 安装侧 | 客户端与服务端都需安装（方块/方块实体/菜单/界面/载荷）；单机放入客户端即可 |
| Modern Industrialization | **必需（硬前置）**：2.5+，Minecraft 1.21.1 版本。TOML 依赖 `type="required"`、区间 `[2.5.0,)`、`ordering="AFTER"`、`side="BOTH"`；缺少 MI 或版本低于 2.5.0 时由 NeoForge 依赖解析拒绝加载本模组。锤子直接读取 MI 的 `forge_hammer` 配方，没有降级路径。编译对照 2.5.12，本机参考运行环境为 2.5.14 |

Minecraft 1.21.1、NeoForge 21.1.x、Modern Industrialization 2.5+ 三者均为必需。

安装：将 `neoforge_hammer-0.1.1.jar` 与 Modern Industrialization 2.5+ 一起放入实例 `mods/`。本模组不捆绑 Modern Industrialization 或任何其他模组。

## ⚠ 破坏性迁移与旧 ID（自 0.1.0 起）

- 全部注册与资源使用干净的新命名空间/ID：方块、物品、方块实体类型、菜单类型均为 `neoforge_hammer:neoforge_hammer`；创造标签页 `neoforge_hammer:main`；载荷 `neoforge_hammer:neoforge_hammer_move_recipe`；资源、语言键、模型引用均在 `neoforge_hammer` 命名空间下。
- **不提供旧 ID 别名或存档自动迁移**。旧 `me_parallel_compat:neoforge_hammer` 的方块、方块实体、物品不会被新模组识别：旧存档中已放置的锤子会消失、旧物品会变成无效物品，**旧锤子物品/方块需重新获取**（创造标签页，或用 `modern_industrialization:forge_hammer` 的转换配方重新合成）；旧存档请先备份再升级。旧创造栏标签页/旧载荷命名空间亦不再注册。
- **切勿把 0.1.0 与仍包含 hammer 的旧 `me_parallel_compat`（例如 0.19.5 或更早）同时安装**：旧 jar 仍注册 `me_parallel_compat:neoforge_hammer`，并可能与新模组/清理后的新版本发生重复注册冲突。请仅在 `me_parallel_compat` 已移除 hammer 的新版本旁边安装本模组。
- 整合包侧如有 KubeJS、FTB Quests、Collapsible Groups、书签等引用旧 `me_parallel_compat:neoforge_hammer`，属于下游数据，不在本仓库修改范围；迁移后需把这些引用改为 `neoforge_hammer:neoforge_hammer`，否则对应脚本/任务/分组会悬空。

## 构建

要求：JDK 21（Gradle 9.2.1 wrapper 随仓库提供，moddev 2.0.144；foojay 可自动提供工具链）。首次构建可能较久（NeoForm 反编译/下载）。

```bat
:: Windows
gradlew.bat build

:: Linux / macOS
./gradlew build
```

产物：`build/libs/neoforge_hammer-0.1.1.jar`。构建只读取标准 Gradle 缓存与项目内相对路径；不引用任何开发者机器上的绝对路径，不向 `mods/` 部署。

### 必需的 MI 编译输入（自备 `libs/mi.jar`）

Modern Industrialization 2.5+ 是硬前置，编译**必须**有本地 MI jar，仓库不携带、不提交、不重新分发第三方 jar：

1. 将自己的合法 Modern Industrialization 1.21.1 jar（2.5.x）放到 `libs/mi.jar`（被 `.gitignore` 的 `libs/*.jar` 忽略，**绝不提交**），或执行 `gradlew build -PmiJar=<本地 MI jar 路径>`。
2. `build.gradle` 中 `def miJar = file(providers.gradleProperty('miJar').getOrElse('libs/mi.jar'))`；该文件不存在时立即抛出 `GradleException`，提示需提供 Modern Industrialization 2.5.x jar 到 `libs/mi.jar` 或 `-PmiJar`。
3. 依赖为无条件的 `compileOnly files(miJar)`：只用于编译，不进入运行时 classpath，也不会把 MI 类打进本模组 jar。
4. **没有**无 MI / 仅核心构建，`-PwithoutMi` 开关已删除，`compat/mi/**` 不再被条件排除。
5. **仓库克隆**：克隆后必须先自备合法 MI jar 才能构建；勿将第三方 jar 提交到仓库。运行实例同样必须安装 Modern Industrialization 2.5+。

Gradle 依赖仓库：NeoForged 官方 maven（脚本把 `maven.neoforged.net` 官方主机重定向到官方 CDN 镜像 `neoforged.forgecdn.net`，同坐标同制品；可自行改回）与 Maven Central、Gradle Plugin Portal、foojay。无需任何私有仓库或密钥。

## 仓库结构

```
gradle/wrapper/, gradlew, gradlew.bat        Gradle 9.2.1 wrapper（应纳入版本控制）
build.gradle, settings.gradle, gradle.properties
src/main/java/com/compat/neoforgehammer/
  NeoForgeHammerMod.java                     @Mod 主类（MODID = neoforge_hammer）
  hammer/HammerRegistry.java                 DeferredRegister：block/item/BE/menu/creative tab/payload
  hammer/NeoForgeHammerBlock.java            方块（外形/交互/掉落内容）
  hammer/NeoForgeHammerBlockEntity.java      3 槽方块实体 + 当前配方索引 NBT
  hammer/NeoForgeHammerMenu.java             菜单/配方匹配/工具损耗/快速移动/moveRecipe
  hammer/HammerRecipe.java                   引擎无关的配方 DTO（core 零 MI 类型）
  hammer/HammerRecipeSource.java             配方源接口（无回退实现）
  hammer/HammerRecipeSources.java            硬前置直连 MiHammerRecipeSource（无 ModList/反射/降级）
  hammer/HammerMoveRecipePayload.java        服务端载荷（填入配方）
  client/HammerClient.java                   客户端注册菜单界面
  client/NeoForgeHammerScreen.java           界面（vanilla GuiGraphics 绘制，自带贴图）
  compat/mi/MiHammerRecipeSource.java        唯一引用 aztech.* 的必需适配器（无条件编译）
src/main/resources/
  META-INF/neoforge.mods.toml                1.21.1 元数据（javafml，MIT，MI 为 required 硬前置）
  assets/neoforge_hammer/...                 blockstates/models/方块贴图/GUI 贴图/lang(en_us, zh_cn)
  data/neoforge_hammer/...                   战利品表 + 两条带 mod_loaded 条件的转换配方
  data/minecraft/tags/block/...              pickaxe 与 needs_stone_tool 标签（只含本模组方块）
  LICENSE, THIRD_PARTY_NOTICES               根目录同名文件在构建时一并打进 jar
libs/README.md                               本地必需 MI jar（编译输入）说明（libs/*.jar 被忽略）
```

## 已知边界与验证口径（0.1.1）

- **仅构建与静态核验**：0.1.1 已通过 `mc_gradle build` 成功编译并检查 jar 条目/内嵌 TOML/哈希/字节码引用；按任务要求**未启动游戏**。因此方块放置、GUI 观感与交互、真实配方匹配/合成、工具耐久、网络载荷往返、与 MI 2.5.12/2.5.14 的运行时联动、与剔除了 hammer 的新版 `me_parallel_compat` 同装等，均属于**实机待验**，不声称为已通过。
- 硬前置本身仅做了构建/静态验证：内嵌 TOML 的 MI 依赖为 `required`/`[2.5.0,)`/`AFTER`/`BOTH`，源码为编译期直连；**未做缺少 MI 时的动态启动测试**，不声称无 MI 场景已动态实测。构建侧缺少本地 MI jar 时抛 `GradleException` 属配置期静态失败。
- 0.1.1 保留旧实现的既有行为细节（含未使用的 `SLOT_*` 常量、休眠的配方填入载荷）；未新增 EMI/JEI 处理器、自有配方类型、配置界面、指令或任何未要求功能。
- 旧存档不迁移（见上）。
- 仓库已初始化（默认分支 `main`）并提交源码；`.gitignore` 排除 `.gradle/`、`build/`、`run/`、`backup/`、`libs/*.jar`、IDE 与日志文件，版本控制只包含源码、Gradle wrapper、构建脚本与文档（本地 `libs/mi.jar` 不入库）。

## 变更记录

见 [CHANGELOG.md](CHANGELOG.md)。
