package org.daylight.mouselock.fabric.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.daylight.mouselock.MouseLock;
import org.jspecify.annotations.NonNull;

public class MouseLockModMenu implements ModMenuApi {
    @Override
    public @NonNull ConfigScreenFactory<?> getModConfigScreenFactory() {
        ModContainer container = FabricLoader.getInstance().getModContainer(MouseLock.MOD_ID).orElse(null);
        if (container == null) throw new RuntimeException("MouseLock mod container not found");

        return parent -> new ConfigurationScreen(container, parent);
    }
}
