# There You Go, Sea Pickle

一个 Minecraft 1.21.10 Fabric 小模组：取消海泡菜的发光，让海底重新暗下来。可在配置里随时开关。

*A small Fabric mod for Minecraft 1.21.10 that stops sea pickles from glowing, with a config toggle.*

## 前置

| 模组 | 是否必需 |
| --- | --- |
| Fabric Loader ≥ 0.17.0 | 必需 |
| [Cloth Config API](https://modrinth.com/mod/cloth-config) ≥ 20 | 必需 |
| [Mod Menu](https://modrinth.com/mod/modmenu) ≥ 16（它需要 Fabric API） | 可选，用于在游戏内打开配置界面 |
| [Iris](https://modrinth.com/mod/iris) | 可选，使用光影时需要 |

## 配置

默认**关闭**海泡菜发光。

- **游戏内**：Mod Menu → There You Go, Sea Pickle → 配置 → “海泡菜发光”，保存后立即生效。
- **配置文件**：`config/there-you-go-sea-pickle.json`，修改后需重启游戏。

```json
{
  "seaPickleGlow": false
}
```

已有存档也有效：区块加载时会重新计算海泡菜处的光照，不需要重新放置。

## 光影

支持 [Iris](https://modrinth.com/mod/iris)（可选）。光影包会按方块 ID 自行绘制海泡菜的自发光，与游戏内的亮度无关；关闭发光后，本模组会让光影把水下的海泡菜当作不发光的干燥海泡菜处理，无需修改光影包。使用光影时切换开关会自动重载光影，可能卡顿几秒。

如果资源包给海泡菜贴图附带了自发光贴图（如 LabPBR 的 `_s` 贴图），那部分发光来自资源包，本模组无法去除。

## 多人游戏

服务端和客户端都要安装，并使用相同的设置（配置不会自动同步）。只装一边时，光照可能显示不一致。

## 注意

- 关闭发光后，海泡菜附近的亮度会真实降低，怪物生成也会按新的亮度判断。
- 要卸载模组，请先开启发光，并让去过的区块重新加载一次，否则这些区块里会保留变暗后的光照。

## 构建

需要 JDK 21：

```bash
./gradlew build
```

产物在 `build/libs/`。
