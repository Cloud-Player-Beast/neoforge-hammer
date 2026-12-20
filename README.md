# NeoForge Hammer

面向 Minecraft 1.21.1、NeoForge 21.1.x 的独立模组（模组 ID `neoforge_hammer`，当前版本 0.1.1）。

它把 Modern Industrialization 的锻锤配方做成一个可以直接右键交互的方块——**NeoForge 锤**。不需要搭建多方块结构，也不必为它接电或接流体：放下锤子，放入材料和锻造工具，挑一个配方，取出成品即可。

## 功能

- **右键打开锻锤界面**：界面内有 1 格材料输入、1 格工具、1 格成品输出，以及玩家自己的背包与快捷栏。
- **按 Modern Industrialization 的锻锤配方加工**：界面会列出当前材料能做出的条目，最多同时显示 4 列、3 行；悬停可查看产物提示，点击图标即可选中配方。
- **取出成品时结算消耗**：取走输出槽的成品时，会一次性扣除对应数量的材料，并按配方要求消耗工具的耐久。工具在加工中损坏会播放音效并清空槽位；不需要工具的配方会直接产出成品。
- **工具槽**只接受 Modern Industrialization 的锻造工具。
- **和 Modern Industrialization 的锻锤互相转换**：在工作台里，`modern_industrialization:forge_hammer` 与 `neoforge_hammer:neoforge_hammer` 可以用无序合成一比一互换。
- **独立的创造模式标签页**：标签页名为“NeoForge 锤”，内含这个锤子。
- 方块可用镐采集，需要石质或更高等级的工具；破坏时会掉出内部存放的物品。

## 运行环境

| 项目 | 要求 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x |
| Java | 21 |
| Modern Industrialization | **必需**，2.5 或更高版本 |
| 安装位置 | 客户端与服务端都需要安装；单人游戏只装在客户端即可 |

Modern Industrialization 是本模组的必需前置，缺少它或版本低于 2.5 时不会加载本模组。本模组不会替你安装 Modern Industrialization，也不包含它的任何文件。

## 安装

1. 准备 Minecraft 1.21.1、NeoForge 21.1.x 与 Java 21 的客户端和服务端。
2. 安装 Modern Industrialization 2.5 或更高版本。
3. 把 `neoforge_hammer-0.1.1.jar` 放进客户端和服务端的 `mods/` 文件夹。
4. 启动游戏，在“NeoForge 锤”创造模式标签页里取用，或在工作台把 Modern Industrialization 的锻锤转换成它。

## 来源与许可

NeoForge Hammer 是 **StaTech Companion Mod**（整合包 StaTech Industry 2 的配套模组）中同名锤子的独立、非官方移植版，原作者为 **TheStaticVoid**。原模组中的这个锤子主要取自 Modern Industrialization 的锻锤实现（MIT 许可，版权归 Azercoco、Technici4n 及贡献者所有）。移植与适配：Cloud-Player-Beast。

本模组与原作者、StaTech Industry 2 整合包团队没有隶属关系，也未获得他们的审核或背书。本项目采用 **MIT 许可**，保留上游版权与许可声明；详见 [LICENSE](LICENSE) 与 [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES)。

## 构建

构建需要 Java 21，仓库自带 Gradle 启动脚本。编译前需自备 Modern Industrialization 的 jar 作为编译输入；具体放置方式与要求见 [libs/README.md](libs/README.md)。第三方 jar 不随仓库分发。

## 版本说明

见 [CHANGELOG.md](CHANGELOG.md)。English documentation: [README_EN.md](README_EN.md).
