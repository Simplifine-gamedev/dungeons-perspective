package com.dungeonsperspective.client;

import com.dungeonsperspective.DungeonsPerspectiveMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class DungeonsPerspectiveClient implements ClientModInitializer {
    private static KeyBinding toggleTopDownKey;
    private static boolean topDownEnabled = false;
    public static final float CAMERA_HEIGHT = 20.0f;

    @Override
    public void onInitializeClient() {
        // Register F6 keybinding
        toggleTopDownKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.dungeons-perspective.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_F6,
            "category.dungeons-perspective"
        ));

        // Register /topdown command
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("topdown")
                .executes(context -> {
                    toggleTopDown();
                    return 1;
                }));
        });

        // Handle keybinding
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleTopDownKey.wasPressed()) {
                toggleTopDown();
            }
        });

        DungeonsPerspectiveMod.LOGGER.info("Dungeons Perspective client initialized! Press F6 or use /topdown to toggle.");
    }

    public static void toggleTopDown() {
        topDownEnabled = !topDownEnabled;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            String status = topDownEnabled ? "enabled" : "disabled";
            client.player.sendMessage(Text.literal("Top-down perspective " + status), true);
        }
    }

    public static boolean isTopDownEnabled() {
        return topDownEnabled;
    }

    public static void setTopDownEnabled(boolean enabled) {
        topDownEnabled = enabled;
    }
}
