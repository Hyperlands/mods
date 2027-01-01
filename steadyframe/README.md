# SteadyFrame

Client-side mod for Minecraft 26.2 (Fabric). It fixes two stalls and changes nothing you can see.

## What it fixes

1. Armor Hider with Entity Model Features. EMF asks Armor Hider whether an entity is in combat for every model part. Entities other than players have no name, Armor Hider calls `isEmpty()` on that null name, and the resulting exception is caught by EMF and counted as "no". The mod returns `false` when the name is empty. This only applies to players who have both Armor Hider and Entity Model Features installed, together with a resource pack that ships custom entity models. Reported to Armor Hider: https://github.com/zannagh/armor-hider/issues/412 . This fix is not needed once the author fixes it there.
2. Iris. With shaders on and a resource pack that ships normal maps, Iris generates the normal and specular textures of an atlas the first time the atlas is drawn, so the first chest or shulker box you see stalls. The mod starts them for every atlas during the world-loading screen.

## Installing

Put the jar in `mods`. Minecraft 26.2 on Fabric only. Fabric API is not required.

## Switches

- `-Dsteadyframe.armorHider=false` turns off the Armor Hider fix.
- `-Dsteadyframe.atlases=false` turns off the Iris fix.

## Building

Run `./gradlew build` in the repository root. The jar is written to `build/steadyframe/libs/`.

## License

[GPL-3.0](../LICENSE)

---

## 中文

Minecraft 26.2 的 Fabric 客户端模组。修两处卡顿，画面观感不变。

### 修什么

1. Armor Hider 与 Entity Model Features（EMF）同时安装时。EMF 画每个模型零件都要问 Armor Hider「这个实体是不是在战斗」。不是玩家的实体没有名字，Armor Hider 对空名字调 `isEmpty()` 抛异常，EMF 接住后当作「不是」。模组在名字为空时直接返回 `false`。只有同时装了 Armor Hider 和 EMF，并且资源包带自定义生物模型的人用得上。问题已报给 Armor Hider 作者：https://github.com/zannagh/armor-hider/issues/412 ，作者修好后这一项就不需要了。
2. Iris。开了光影、资源包又带法线贴图时，Iris 在第一次画到某张图集时才生成它的法线和材质贴图，所以第一次看到箱子、潜影盒会卡一下。模组在进世界读条期间把所有图集的都生成好。

### 安装

放进 `mods`。只支持 Minecraft 26.2 的 Fabric。不需要 Fabric API。

### 开关

- `-Dsteadyframe.armorHider=false` 关掉 Armor Hider 那一项。
- `-Dsteadyframe.atlases=false` 关掉 Iris 那一项。

### 构建

在仓库根目录运行 `./gradlew build`，jar 在 `build/steadyframe/libs/`。

### 许可证

[GPL-3.0](../LICENSE)
