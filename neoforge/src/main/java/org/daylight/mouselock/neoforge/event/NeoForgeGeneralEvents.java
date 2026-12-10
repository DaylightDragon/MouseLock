package org.daylight.mouselock.neoforge.event;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.daylight.mouselock.ModKeybindListeners;
import org.daylight.mouselock.MouseLock;
import org.daylight.mouselock.neoforge.NeoForgeCommands;

@EventBusSubscriber(modid = MouseLock.MOD_ID)
public class NeoForgeGeneralEvents {
    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        ModKeybindListeners.KEYBIND_CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath(MouseLock.MOD_ID, "main"));
        ModKeybindListeners.initCommonKeybinds();

        event.registerCategory(ModKeybindListeners.KEYBIND_CATEGORY);

        event.register(ModKeybindListeners.MOUSE_LOCK_SWITCH_KEY);
    }

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(NeoForgeCommands.register());
    }
}
