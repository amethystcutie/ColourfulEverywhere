package gay.amethyst.colourfuleverywhere;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;

import java.util.function.BiFunction;

@Mod("colourfuleverywhere")
public class ColourfulEverywhere {

    public static final Logger LOGGER = LogUtils.getLogger();
    public static final String MODID = "colourfuleverywhere";

    public ColourfulEverywhere() {

        //modContainer.registerExtensionPoint(IExtensionPoint.DisplayTest.class, () -> new IExtensionPoint.DisplayTest(() -> "ANY", (remote, isServer) -> true));
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, DarkConfig.CLIENT.SPEC);

//        if (FMLEnvironment.dist == Dist.CLIENT){
//            new ClientProxy(modEventBus, modContainer);
//            modContainer.registerExtensionPoint(IConfigScreenFactory.class,
//                    (container, parent) -> ModConfigMenu.create(parent));
//        }
    }

    @SubscribeEvent
    public void onClientSetup(final FMLClientSetupEvent event) {
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, screen) -> ModConfigMenu.create(screen)));
    }
}
