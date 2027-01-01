package steadyframe.mixin;

import com.mojang.blaze3d.opengl.GlTexture;
import net.irisshaders.iris.pbr.texture.PBRTextureManager;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import steadyframe.Steady;

/**
 * Iris 等某张图集第一次被画到，下一帧才生成它的法线和材质贴图，第一次看到箱子会卡 50 毫秒左右。
 * 这里在它生成第一张（方块图集，还在进服读条）时把其余图集一起排进去。已有的不会重排；重载后 Iris 自己清空，再走一遍这里。
 * 光影关着或者不用法线贴图时，Iris 不会走到这一步，也就不多占显存。
 */
@Pseudo
@Mixin(targets = "net.irisshaders.iris.pbr.texture.PBRTextureManager", remap = false)
public class PbrAtlasMixin {
    @Inject(method = "onNewFrame", require = 0, at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/ints/IntSet;iterator()Lit/unimi/dsi/fastutil/ints/IntIterator;"))
    private void steadyframe$allAtlases(CallbackInfo ci) {
        if (!Steady.atlases) return;
        try {
            Minecraft.getInstance().getAtlasManager().forEach((name, atlas) -> PBRTextureManager.INSTANCE.getOrLoadHolder(((GlTexture) atlas.getTexture()).glId()));
        } catch (LinkageError | RuntimeException e) { // Iris 换了写法：退回它原来的做法
            Steady.atlases = false;
            System.out.println("[steadyframe] Atlas textures are not created in advance, Iris behaves as usual: " + e);
        }
    }
}
