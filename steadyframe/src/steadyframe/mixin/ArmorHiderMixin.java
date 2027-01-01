package steadyframe.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import steadyframe.Steady;

/**
 * EMF 画每个模型零件时都问 armor-hider「这个实体是不是在战斗」。不是玩家就没有名字，原代码对空名字调 isEmpty()，
 * 抛空指针异常再被 EMF 接住，结果等同于「不是」。每帧一千多次，每次都要抓整条调用栈。
 */
@Pseudo
@Mixin(targets = "de.zannagh.armorhider.combat.CombatManager", remap = false)
public class ArmorHiderMixin {
    @Inject(method = "isInCombat", at = @At("HEAD"), cancellable = true)
    private void steadyframe$noName(String name, CallbackInfoReturnable<Boolean> ci) {
        if (name == null && Steady.armorHider) ci.setReturnValue(false);
    }
}
