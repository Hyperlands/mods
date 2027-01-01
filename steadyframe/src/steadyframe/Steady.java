package steadyframe;

/** 开关，能用 -Dsteadyframe.armorHider=false 关掉。 */
public final class Steady {
    /** armor-hider：名字为空时直接返回，不抛异常。 */
    public static boolean armorHider = Boolean.parseBoolean(System.getProperty("steadyframe.armorHider", "true"));
}
