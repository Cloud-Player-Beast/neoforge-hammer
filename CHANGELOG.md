# Changelog

## 0.1.1 — 2026-12-19

Modern Industrialization（2.5+）改为**硬前置**，移除全部可选适配与降级路径。

- `gradle.properties`：`mod_version=0.1.1`；描述改为 `Requires Modern Industrialization (2.5+) for its forge_hammer recipes.`（来源/移植句保留）。
- `META-INF/neoforge.mods.toml`：`modern_industrialization` 依赖 `type="required"`，`versionRange="[2.5.0,)"`、`ordering="AFTER"`、`side="BOTH"`；缺少 MI 2.5+ 时由 NeoForge 依赖解析拒绝加载。
- 构建：删除 `withoutMi` 开关、`includeMiAdapter` 条件、条件 `compileOnly` 与 `sourceSets` 里 `compat/mi/**` 的条件排除。`compileOnly files(miJar)` 无条件生效；未提供本地 MI jar 时构建以清晰的 `GradleException` 失败。`miJar` 默认为 `libs/mi.jar`，也可用 `-PmiJar=<路径>` 指定；第三方 jar 仍被 `.gitignore` 忽略，不随仓库提交或分发。镜像仓库与 license/third-party notices 打包不变。
- 源码：`hammer/HammerRecipeSources.java` 直接 `import` 并调用 `MiHammerRecipeSource.create()`，日志为 `Using required Modern Industrialization forge_hammer recipes`；删除 `ModList` 检测、`Class.forName`/反射、`catch Throwable` 与 `EMPTY` 降级。`HammerRecipeSource.EMPTY` 无任何引用，一并删除；`compat/mi/MiHammerRecipeSource` 包名与类名不变，仅更新注释。配方读取行为（MI `forge_hammer` 类型、工具标签 `ForgeTool.TAG`）不变。
- 文档：README 与 `libs/README.md` 删除“可选 MI / 无 MI 空 GUI 优雅降级 / 仅核心构建”口径；依赖明确为 Minecraft 1.21.1 + NeoForge 21.1.x +Modern Industrialization 2.5+，三者均必需。
- 验证：`mc_gradle build` 成功并核对 jar 内嵌 TOML、条目与字节码；仅构建/静态核验，未启动游戏，未做无 MI 的动态运行测试。

## 0.1.0 — 2026-12-19（历史版本，已被 0.1.1 取代）

> 以下 0.1.0 记录中的“MI 可选 / 无 MI 仍可加载 / 空配方回退 / withoutMi 降级构建”均属旧版行为，自 0.1.1 起全部废弃，不再受支持。

首次独立发布（NeoForge 1.21.1 / Java 21）。

- 将 NeoForge Hammer 从 `me_parallel_compat` 拆分为独立模组 `neoforge_hammer`（显示名 NeoForge Hammer），移植/适配自 StaTech Companion Mod (stcm) 1.0.7 —— StaTech Industry 2 的配套模组；原作者的 MIT 声明与 Modern Industrialization 的 MIT 声明保留在 `LICENSE` / `THIRD_PARTY_NOTICES`。
- 迁入全部实现与资源：方块、方块物品、方块实体、菜单、客户端界面、创造标签页、服务端配方填入载荷、blockstate/模型/贴图/lang(en_us, zh_cn)/战利品表/镐与石质工具标签。
- Modern Industrialization 解耦（仅 0.1.0）：核心零 `aztech.*` 编译期依赖；新增 `HammerRecipe` DTO、`HammerRecipeSource` 接口（`EMPTY` 回退）与适配器 `compat/mi/MiHammerRecipeSource`，仅 MI 已加载时通过 `ModList` 守卫加载，失败/缺席时回退空配方列表。界面改用原版 `GuiGraphics` 绘制图标，内置 GUI 贴图（MIT，来自 MI）。TOML 中 MI 为 optional。
- 两条转换配方改到新命名空间并带 `neoforge:mod_loaded("modern_industrialization")` 数据条件，仅 MI 在场时加载。
- **破坏性迁移**：新 ID 统一为 `neoforge_hammer:neoforge_hammer`，不提供旧 `me_parallel_compat:neoforge_hammer` 别名或自动存档迁移；旧锤子需重新获取，升级前备份存档；不可与仍含 hammer 的旧 `me_parallel_compat` 同装。
- 保留既有休眠协议 `neoforge_hammer:neoforge_hammer_move_recipe` 与 `moveRecipe` 逻辑；0.1.0 不新增 EMI 处理器或新玩法功能。
