package org.daylight.mouselock.fabric.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;
import org.daylight.mouselock.MouseLock;
import org.daylight.mouselock.gui.MouseLockedOverlay;

public class FabricHud {
    public static void init() {
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(MouseLock.MOD_ID, "mouse_locked_text_overlay"),
                MouseLockedOverlay::drawIfNeeded
        );
    }
}
