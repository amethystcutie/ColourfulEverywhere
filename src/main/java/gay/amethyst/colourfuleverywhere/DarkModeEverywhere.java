package gay.amethyst.colourfuleverywhere;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.slf4j.Logger;

@Mod("colourfuleverywhere")
public class DarkModeEverywhere {

    public static final Logger LOGGER = LogUtils.getLogger();
    public static final String MODID = "colourfuleverywhere";

    public DarkModeEverywhere(IEventBus modEventBus, ModContainer modContainer) {
        //modContainer.registerExtensionPoint(IExtensionPoint.DisplayTest.class, () -> new IExtensionPoint.DisplayTest(() -> "ANY", (remote, isServer) -> true));
        modContainer.registerConfig(ModConfig.Type.CLIENT, DarkConfig.CLIENT.SPEC);
        if (FMLEnvironment.dist == Dist.CLIENT){
            new ClientProxy(modEventBus, modContainer);
            modContainer.registerExtensionPoint(IConfigScreenFactory.class,
                    (container, parent) -> ModConfigMenu.create(parent));
        }

        //modEventBus.addListener(DarkConfig.CLIENT::onConfigReload);
    }
}
