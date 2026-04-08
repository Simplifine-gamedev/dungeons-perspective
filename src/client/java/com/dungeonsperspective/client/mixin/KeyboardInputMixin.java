package com.dungeonsperspective.client.mixin;

import com.dungeonsperspective.client.DungeonsPerspectiveClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(boolean slowDown, float slowDownFactor, CallbackInfo ci) {
        if (DungeonsPerspectiveClient.isTopDownEnabled()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                // In top-down view, make WASD move relative to screen (north/south/east/west)
                // Override the player's yaw for movement purposes
                KeyboardInput input = (KeyboardInput)(Object)this;

                float forward = input.movementForward;
                float sideways = input.movementSideways;

                if (forward != 0 || sideways != 0) {
                    // Calculate the movement angle relative to the world
                    // W = North (-Z), S = South (+Z), A = West (-X), D = East (+X)
                    float targetYaw = (float) MathHelper.atan2(-sideways, forward) * (180.0f / (float) Math.PI);

                    // Set player yaw to match intended direction
                    client.player.setYaw(targetYaw);
                    client.player.setBodyYaw(targetYaw);
                    client.player.setHeadYaw(targetYaw);

                    // Normalize movement to just forward
                    float magnitude = MathHelper.sqrt(forward * forward + sideways * sideways);
                    input.movementForward = magnitude;
                    input.movementSideways = 0;
                }
            }
        }
    }
}
