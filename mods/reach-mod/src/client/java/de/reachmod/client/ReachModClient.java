package de.reachmod.client;

import de.reachmod.config.ReachConfig;
import de.reachmod.gui.ReachConfigScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class ReachModClient implements ClientModInitializer {

    public static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        // Taste registrieren (Standard: R) – in Tastenbelegungen änderbar
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.reachmod.open_menu",         // Übersetzungsschlüssel
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,                  // Standardtaste: R
                "category.reachmod.general"        // Kategorie in Einstellungen
        ));

        // Jedes Tick prüfen ob Taste gedrückt wurde
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new ReachConfigScreen(client.currentScreen));
                }
            }
        });

        ReachConfig.getInstance(); // Config einmal laden beim Start
    }
}
