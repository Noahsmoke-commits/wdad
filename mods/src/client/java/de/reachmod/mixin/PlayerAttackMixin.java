package de.reachmod.mixin;

import de.reachmod.config.ReachConfig;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientPlayerInteractionManager.class)
public class PlayerAttackMixin {

    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        ReachConfig config = ReachConfig.getInstance();

        ItemStack held = player.getMainHandStack();
        String itemId = held.isEmpty()
                ? "minecraft:air"
                : Registries.ITEM.getId(held.getItem()).toString();

        float reach = config.getReachForItemId(itemId);

        // Quadratische Distanz von Spielerauge zur nächsten Seite der Ziel-Hitbox
        Vec3d eye = player.getEyePos();
        double distSq = target.getBoundingBox().squaredMagnitude(eye);

        if (distSq > (double)(reach * reach)) {
            ci.cancel(); // Zu weit → Angriff blockieren
        }
    }
}
