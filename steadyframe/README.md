# SteadyFrame

A client-side Fabric mod for Minecraft 26.2. It fixes two performance problems and does not change how the game looks.

## What it fixes

1. **Armor Hider with Entity Model Features (EMF).** EMF asks Armor Hider whether an entity is in combat for every model part it draws. Entities that are not players have no name, so Armor Hider throws an exception each time, and EMF catches it and carries on. Nothing looks wrong, but it costs CPU time, and more of it when many mobs are nearby. With this mod, Armor Hider answers "no" when there is no name. You need this only if you have both mods and a resource pack with custom entity models. The problem has been [reported to Armor Hider](https://github.com/zannagh/armor-hider/issues/412); this fix will not be needed once it is fixed there.
2. **Iris.** With shaders on and a resource pack that includes normal maps, Iris creates the normal and specular textures of an atlas only when that atlas is first drawn, so the game hitches the first time you see a chest or a shulker box. This mod creates them while the world is loading.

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

Minecraft 26.2 的 Fabric 客户端模组，修正两处影响帧数的问题，不改变画面。

### 修什么

1. **Armor Hider 与 Entity Model Features（EMF）同时安装。** EMF 每画一个模型零件，都会问 Armor Hider 这个实体是不是在战斗。不是玩家的实体没有名字，Armor Hider 每次都会抛出一次异常，再由 EMF 接住。画面没有问题，但要占用处理器时间，附近生物越多占用越多。装上本模组后，没有名字时 Armor Hider 直接回答「不是」。只有同时装了这两个模组，并且资源包带自定义生物模型，才需要这一项。问题已经[报告给 Armor Hider](https://github.com/zannagh/armor-hider/issues/412)，那边修好后就不再需要。
2. **Iris。** 开着光影，并且资源包带法线贴图时，Iris 要等某张图集第一次被画到，才生成它的法线和材质贴图，所以第一次看到箱子、潜影盒时会卡一下。本模组在进入世界的读条期间提前生成。

### 安装

放进 `mods`。只支持 Minecraft 26.2 的 Fabric。不需要 Fabric API。

### 开关

- `-Dsteadyframe.armorHider=false` 关掉 Armor Hider 那一项。
- `-Dsteadyframe.atlases=false` 关掉 Iris 那一项。

### 构建

在仓库根目录运行 `./gradlew build`，jar 在 `build/steadyframe/libs/`。

### 许可证

[GPL-3.0](../LICENSE)
