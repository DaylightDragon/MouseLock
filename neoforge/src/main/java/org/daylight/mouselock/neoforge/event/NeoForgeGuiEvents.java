package org.daylight.mouselock.neoforge.event;

import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import org.daylight.mouselock.MouseLock;
import org.daylight.mouselock.gui.MouseLockedOverlay;

@EventBusSubscriber(modid = MouseLock.MOD_ID)
public class NeoForgeGuiEvents {
    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerBelowAll(
                Identifier.fromNamespaceAndPath(MouseLock.MOD_ID, "mouse_locked_text_overlay"),
                MouseLockedOverlay::drawIfNeeded
        );
    }
}
