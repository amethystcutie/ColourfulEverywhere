package gay.amethyst.colourfuleverywhere.mixins;

import gay.amethyst.colourfuleverywhere.ClassUtil;
import gay.amethyst.colourfuleverywhere.ClientProxy;
import gay.amethyst.colourfuleverywhere.DarkModeEverywhere;
import gay.amethyst.colourfuleverywhere.DarkShaderInstance;
import com.mojang.blaze3d.vertex.VertexBuffer;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VertexBuffer.class)
public class VertexBufferMixin {

    @Inject(method="_drawWithShader", at=@At(value="HEAD"))
    private void _drawWithShader(Matrix4f p_253705_, Matrix4f p_253737_, ShaderInstance p_166879_, CallbackInfo ci) {
        if (!(p_166879_ instanceof DarkShaderInstance darkShaderInstance)) return;

        if (darkShaderInstance.LightColour != null) {
            float[] rgb = ClassUtil.intToFloats(ClientProxy.getSelectedShaderValue().lightColour);
            darkShaderInstance.LightColour.set(
                    rgb[0], rgb[1], rgb[2]
            );
        }

        if (darkShaderInstance.DarkColour != null) {
            float[] rgb = ClassUtil.intToFloats(ClientProxy.getSelectedShaderValue().darkColour);
            darkShaderInstance.DarkColour.set(
                    rgb[0], rgb[1], rgb[2]
            );
        }

//        if (darkShaderInstance.LightColour == null && darkShaderInstance.DarkColour == null) return;
//        darkShaderInstance.LightColour.set(ClientProxy.getSelectedShaderValue().lightColour);
//        darkShaderInstance.DarkColour.set(ClientProxy.getSelectedShaderValue().darkColour);
    }


}
