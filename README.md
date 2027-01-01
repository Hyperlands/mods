# Hyperlands mods

Small client-side Minecraft mods from Hyperlands. Each mod has its own directory, version and release.

| Mod | What it does | Minecraft and loader | Download |
| --- | --- | --- | --- |
| [SteadyFrame](steadyframe/) | Fixes extra CPU work when Armor Hider and Entity Model Features are used together, and the hitch when Iris shaders first draw a chest or shulker box | 26.2, Fabric | [Releases](https://github.com/Hyperlands/mods/releases) |

## Building

With JDK 25 in `JAVA_HOME`, run `./gradlew build`. The jars are written to `build/<mod>/libs/`.

Releases are tagged `<mod directory>-v<version>`, for example `steadyframe-v1.1.0`.

## License

[GPL-3.0](LICENSE)

---

## 中文

Hyperlands 的小模组合集。一个模组一个目录，各自有版本号和发布页。

| 模组 | 做什么 | Minecraft 版本与加载器 | 下载页 |
| --- | --- | --- | --- |
| [SteadyFrame](steadyframe/) | 修正两处影响帧数的问题：Armor Hider 与 Entity Model Features 同时安装时的多余开销；Iris 光影下第一次看到箱子、潜影盒时的卡顿 | 26.2、Fabric | [Releases](https://github.com/Hyperlands/mods/releases) |

### 构建

`JAVA_HOME` 指向 JDK 25，运行 `./gradlew build`，产物在 `build/<模组>/libs/`。

发版的标签是 `<模组目录名>-v<版本>`，例如 `steadyframe-v1.1.0`。

### 许可证

[GPL-3.0](LICENSE)
