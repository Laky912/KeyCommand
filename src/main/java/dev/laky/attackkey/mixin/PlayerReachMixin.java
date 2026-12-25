package dev.laky.attackkey.mixin;

import dev.laky.attackkey.AttackKey;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerReachMixin {
    @Inject(
        method = "getEntityInteractionRange",
        at = @At("RETURN"),
        cancellable = true
    )
    private void attackkey$increaseReach(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(Math.max(cir.getReturnValue(), AttackKey.ATTACK_REACH));
    }
}
