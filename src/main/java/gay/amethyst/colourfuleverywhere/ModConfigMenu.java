package gay.amethyst.colourfuleverywhere;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class ModConfigMenu {
    private static void saveAndReload(List<String> currentPresetStrings, boolean allowReload) {
        boolean requireReload = !DarkConfig.CLIENT.PRESETS.get().equals(currentPresetStrings) || DarkConfig.CLIENT.reloadNextTime;

        DarkConfig.CLIENT.PRESETS.set(currentPresetStrings);

        DarkConfig.CLIENT.SPEC.save();

        if (ClientProxy.CONFIG != null) {
            ClientProxy.CONFIG.reloadPresets();
        }

        if (requireReload) {
            if (allowReload) {
                DarkConfig.CLIENT.reloadNextTime = false;
                Minecraft.getInstance().reloadResourcePacks();
            } else {
                DarkConfig.CLIENT.reloadNextTime = true;
            }
        };
    }

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("colourfuleverywhere.configuration.title"));

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));

        general.addEntry(entryBuilder.startStrList(Component.translatable("config.colourfuleverywhere.method_shader_blacklist"),
                (List<String>) DarkConfig.CLIENT.METHOD_SHADER_BLACKLIST.get())
                .setSaveConsumer(DarkConfig.CLIENT.METHOD_SHADER_BLACKLIST::set).build());

        general.addEntry(entryBuilder.startBooleanToggle(Component.translatable("config.colourfuleverywhere.method_shader_dump"),
                DarkConfig.CLIENT.METHOD_SHADER_DUMP.get())
                .setSaveConsumer(DarkConfig.CLIENT.METHOD_SHADER_DUMP::set).build());

        general.addEntry(entryBuilder.startBooleanToggle(Component.translatable("colourfuleverywhere.configuration.Inventory Button"),
                DarkConfig.CLIENT.SHOW_BUTTON_IN_INVENTORY.get())
                .setSaveConsumer(DarkConfig.CLIENT.SHOW_BUTTON_IN_INVENTORY::set).build());
        general.addEntry(entryBuilder.startIntField(Component.translatable("config.colourfuleverywhere.button_position_x"),
                DarkConfig.CLIENT.GUI_BUTTON_X_OFFSET.get())
                .setSaveConsumer(DarkConfig.CLIENT.GUI_BUTTON_X_OFFSET::set).build());
        general.addEntry(entryBuilder.startIntField(Component.translatable("config.colourfuleverywhere.button_position_y"),
                DarkConfig.CLIENT.GUI_BUTTON_Y_OFFSET.get())
                .setSaveConsumer(DarkConfig.CLIENT.GUI_BUTTON_Y_OFFSET::set).build());

        general.addEntry(entryBuilder.startBooleanToggle(Component.translatable("colourfuleverywhere.configuration.Main Menu Button"),
                        DarkConfig.CLIENT.SHOW_BUTTON_IN_TITLE_SCREEN.get())
                .setSaveConsumer(DarkConfig.CLIENT.SHOW_BUTTON_IN_TITLE_SCREEN::set).build());
        general.addEntry(entryBuilder.startIntField(Component.translatable("config.colourfuleverywhere.button_position_x"),
                        DarkConfig.CLIENT.TITLE_SCREEN_BUTTON_X_OFFSET.get())
                .setSaveConsumer(DarkConfig.CLIENT.TITLE_SCREEN_BUTTON_X_OFFSET::set).build());
        general.addEntry(entryBuilder.startIntField(Component.translatable("config.colourfuleverywhere.button_position_y"),
                        DarkConfig.CLIENT.TITLE_SCREEN_BUTTON_Y_OFFSET.get())
                .setSaveConsumer(DarkConfig.CLIENT.TITLE_SCREEN_BUTTON_Y_OFFSET::set).build());

        ConfigCategory presets = builder.getOrCreateCategory(Component.literal("Presets"));

        List<String> currentPresetStrings = new ArrayList<>(DarkConfig.CLIENT.PRESETS.get());

        presets.addEntry(entryBuilder.startBooleanToggle(Component.translatable("config.colourfuleverywhere.preset.category"),  false)
                .setYesNoTextSupplier(bool -> Component.translatable("config.colourfuleverywhere.preset.new"))
                .setSaveConsumer(state -> {
                    if (state) {
                        currentPresetStrings.add("New Preset|ffffff|000000|000000");
                    }
                }).build());

        for (int i = 0; i < currentPresetStrings.size(); i++) {
            String raw = currentPresetStrings.get(i);
            String[] split = raw.split("\\|");

            if (split.length < 4) continue;

            final int index = i;
            SubCategoryBuilder sub = entryBuilder.startSubCategory(
                    Component.translatable("config.colourfuleverywhere.preset_sub_header")
                            .append(Component.literal(": " + split[0])));

            sub.add(entryBuilder.startTextField(Component.translatable("config.colourfuleverywhere.preset.name"),
                    split[0])
                    .setSaveConsumer(newName -> updatePreset(currentPresetStrings, index, 0, newName)).build());

            sub.add(entryBuilder.startColorField(Component.translatable("config.colourfuleverywhere.preset.light_colour"),
                            Integer.parseInt(split[1], 16))
                    .setSaveConsumer(newCol -> updatePreset(currentPresetStrings, index, 1, Integer.toHexString(newCol))).build());

            sub.add(entryBuilder.startColorField(Component.translatable("config.colourfuleverywhere.preset.dark_colour"),
                            Integer.parseInt(split[2], 16))
                    .setSaveConsumer(newCol -> updatePreset(currentPresetStrings, index, 2, Integer.toHexString(newCol))).build());

            sub.add(entryBuilder.startColorField(Component.translatable("config.colourfuleverywhere.preset.text_colour"),
                            Integer.parseInt(split[3], 16))
                    .setSaveConsumer(newCol -> updatePreset(currentPresetStrings, index, 3, Integer.toHexString(newCol))).build());

            sub.add(entryBuilder.startBooleanToggle(Component.empty(), false)
                    .setYesNoTextSupplier(bool -> {
                        if (bool) {
                            return Component.translatable("config.colourfuleverywhere.preset.delconfirm").withStyle(ChatFormatting.DARK_RED);
                        } else {
                            return Component.translatable("config.colourfuleverywhere.preset.delete").withStyle(ChatFormatting.RED);
                        }
                    })
                    .setSaveConsumer(state -> {
                        if (state) {
                            if (currentPresetStrings.size() >= index) currentPresetStrings.remove(index);

                            ClientProxy.CONFIG.setSelectedShaderIndex(0);
                        }
                    }).build());

            presets.addEntry(sub.build());
        }

        builder.setSavingRunnable(() -> saveAndReload(currentPresetStrings, true));

        return builder.build();
    }

    private static void updatePreset(List<String> list, int listIndex, int partIndex, String newValue) {
        String[] split = list.get(listIndex).split("\\|");
        split[partIndex] = newValue.replace("#", "");
        list.set(listIndex, String.join("|", split));
    }
}
