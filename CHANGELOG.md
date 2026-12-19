# Changelog

## 0.1.0 — 2026-12-19

首次独立发布（NeoForge 1.21.1 / Java 21）。

- 将 NeoForge Hammer 从 `me_parallel_compat` 拆分为独立模组 `neoforge_hammer`（显示名 NeoForge Hammer），移植/适配自 StaTech Companion Mod (stcm) 1.0.7 —— StaTech Industry 2 的配套模组；原作者的 MIT 声明与 Modern Industrialization 的 MIT 声明保留在 `LICENSE` / `THIRD_PARTY_NOTICES`。
- 迁入全部实现与资源：方块、方块物品、方块实体、菜单、客户端界面、创造标签页、服务端配方填入载荷、blockstate/模型/贴图/lang(en_us, zh_cn)/战利品表/镐与石质工具标签。
- Modern Industrialization 解耦：核心零 `aztech.*` 编译期依赖；新增 `HammerRecipe` DTO、`HammerRecipeSource` 接口（`EMPTY` 回退）与可选适配器 `compat/mi/MiHammerRecipeSource`，仅 MI 已加载时通过 `ModList` 守卫加载，失败/缺席时回退空配方列表。界面改用原版 `GuiGraphics` 绘制图标，内置 GUI 贴图（MIT，来自 MI）。TOML 中 MI 为 optional。
- 两条转换配方改到新命名空间并带 `neoforge:mod_loaded("modern_industrialization")` 数据条件，仅 MI 在场时加载。
- **破坏性迁移**：新 ID 统一为 `neoforge_hammer:neoforge_hammer`，不提供旧 `me_parallel_compat:neoforge_hammer` 别名或自动存档迁移；旧锤子需重新获取，升级前备份存档；不可与仍含 hammer 的旧 `me_parallel_compat` 同装。
- 保留既有休眠协议 `neoforge_hammer:neoforge_hammer_move_recipe` 与 `moveRecipe` 逻辑；0.1.0 不新增 EMI 处理器或新玩法功能。
