package org.daylight.mouselock.fabric;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;

import org.daylight.mouselock.MouseLock;
import org.daylight.mouselock.config.MouseLockConfig;
import org.daylight.mouselock.fabric.client.FabricCommands;
import org.daylight.mouselock.fabric.client.FabricHud;
import org.daylight.mouselock.fabric.client.FabricKeybinds;
import org.daylight.mouselock.fabric.client.events.FabricGeneralEvents;
import org.daylight.mouselock.fabric.client.events.FabricWorldEvents;

public final class MouseLockFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ConfigRegistry.INSTANCE.register(
                MouseLock.MOD_ID,
                ModConfig.Type.CLIENT,
                MouseLockConfig.SPEC
        );

        MouseLock.init();

        FabricKeybinds.init();
        FabricHud.init();
        FabricCommands.init();

        registerEvents();
    }

    private void registerEvents() {
        FabricGeneralEvents.init();
        FabricWorldEvents.init();
    }
}
