package gay.amethyst.colourfuleverywhere;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceProvider;

import java.io.IOException;

public class DarkShaderInstance extends ShaderInstance {

    public final Uniform LightColour;
    public final Uniform DarkColour;
    public final Uniform PerceptionScale;

    public DarkShaderInstance(ResourceProvider p_173336_, ResourceLocation shaderLocation, VertexFormat p_173338_) throws IOException {
        super(p_173336_, shaderLocation, p_173338_);
        this.LightColour = this.getUniform("LightColour");
        this.DarkColour = this.getUniform("DarkColour");
        this.PerceptionScale = this.getUniform("PerceptionScale");
    }
}
