package gay.amethyst.colourfuleverywhere;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import org.joml.Vector3d;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ShaderConfig {

    private List<ShaderValue> shaders;
    private int version;
    private int selectedShaderIndex;
    private static final File configFilePath = new File("config" + File.separator + "colourfuleverywhere_shaders.json");

    public ShaderConfig() {
        this.shaders = new ArrayList<>();
        this.version = 2;
        this.selectedShaderIndex = 0;
    }

    void reloadPresets() {
        this.shaders.clear();
        this.shaders.add(null);

        ResourceLocation tex_shader_location = ResourceLocation.fromNamespaceAndPath("colourfuleverywhere", "dark_position_tex");
        ResourceLocation tex_color_shader_location = ResourceLocation.fromNamespaceAndPath("colourfuleverywhere", "dark_position_tex_color");

        for (String entry : DarkConfig.CLIENT.PRESETS.get()) {
            try {
                String[] p = entry.split("\\|");
                this.shaders.add(new ShaderValue(
                        tex_shader_location, tex_color_shader_location,
                        Component.literal(p[0]),
                        Integer.parseInt(p[1], 16),
                        Integer.parseInt(p[2], 16),
                        Integer.parseInt(p[3], 16)
                ));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public List<ShaderValue> getShaders() {
        reloadPresets();
        return shaders;
    }

    public void setSelectedShaderIndex(int index) {
        selectedShaderIndex = index;
        DarkModeEverywhere.LOGGER.debug("Selected shader index updated to {}", selectedShaderIndex);
        new Thread(ShaderConfig::createDefaultConfigFile).start();
    }

    public int getSelectedShaderIndex() {
        return selectedShaderIndex;
    }

    private static Gson createGson() {
        return new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(MutableComponent.class, new Component.SerializerAdapter(RegistryAccess.EMPTY))
                .create();
    }

    public static void load(){
        if (!configFilePath.exists()){
            createDefaultConfigFile();
        }
        Gson gson = createGson();
        try (FileReader reader = new FileReader(configFilePath)) {
            ClientProxy.CONFIG = gson.fromJson(reader, ShaderConfig.class);
            if (ClientProxy.CONFIG.version != new ShaderConfig().version) {
                throw new Exception("Invalid config version.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ClientProxy.CONFIG = new ShaderConfig();
            createDefaultConfigFile();
        }
    }

    private static void createDefaultConfigFile(){
        Gson gson = createGson();
        try (FileWriter fileWriter = new FileWriter(ShaderConfig.configFilePath)) {
            gson.toJson(ClientProxy.CONFIG, fileWriter);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static class ShaderValue {
        public ResourceLocation texShaderLocation;
        public ResourceLocation texColorShaderLocation;
        public MutableComponent displayName;
        public int lightColour;
        public int darkColour;
        public int darkColorReplacement;

        public ShaderValue(ResourceLocation texShaderLocation, ResourceLocation texColorShaderLocation, MutableComponent displayName, int lightColour, int darkColour, int darkColorReplacement) {
            this.texShaderLocation = texShaderLocation;
            this.texColorShaderLocation = texColorShaderLocation;
            this.displayName = displayName;
            this.lightColour = lightColour;
            this.darkColour = darkColour;
            this.darkColorReplacement = darkColorReplacement;
        }
    }
}
