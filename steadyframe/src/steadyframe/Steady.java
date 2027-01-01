package steadyframe;

/** 两个开关，都能用 -Dsteadyframe.xxx=false 关掉。 */
public final class Steady {
    /** armor-hider：名字为空时直接返回，不抛异常。 */
    public static boolean armorHider = Boolean.parseBoolean(System.getProperty("steadyframe.armorHider", "true"));
    /** Iris：进服读条时就把所有图集的法线贴图生成好，不等第一次看到。 */
    public static boolean atlases = Boolean.parseBoolean(System.getProperty("steadyframe.atlases", "true"));
}
