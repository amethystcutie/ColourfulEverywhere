package gay.amethyst.colourfuleverywhere;

import com.mojang.logging.LogUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod("colourfuleverywhere")
public class ColourfulEverywhere {

    public static final Logger LOGGER = LogUtils.getLogger();
    public static final String MODID = "colourfuleverywhere";
    
    public ColourfulEverywhere() {
        ModLoadingContext.get().registerExtensionPoint(IExtensionPoint.DisplayTest.class, () -> new IExtensionPoint.DisplayTest(() -> "ANY", (remote, isServer) -> true));
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, DarkConfig.CLIENT.SPEC);
        if (FMLEnvironment.dist == Dist.CLIENT){
            new ClientProxy();
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> ModConfigMenu.create(parent)));
        }
        FMLJavaModLoadingContext.get().getModEventBus().addListener(DarkConfig.CLIENT::onConfigReload);
    }
}
