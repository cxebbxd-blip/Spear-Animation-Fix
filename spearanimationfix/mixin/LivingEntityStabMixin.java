package spearanimationfix.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;
import net.minecraft.world.item.component.SwingAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import spearanimationfix.StabOrigin;
import spearanimationfix.StabPose;

@Mixin(LivingEntity.class)
abstract class LivingEntityStabMixin {
    @Inject(
        method = "swing(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;Z)Z",
        at = @At("RETURN")
    )
    private void spearAnimationFix$captureItem(
        InteractionHand hand, SwingAnimation animation, boolean broadcast, CallbackInfoReturnable<Boolean> result
    ) {
        if (!result.getReturnValueZ() || animation.type() != SwingAnimationType.STAB
            || !((Object) this instanceof Player player) || !player.level().isClientSide()) {
            return;
        }
        ItemStack stack = player.getItemInHand(hand);
        if (StabPose.canStab(stack)) {
            ((StabOrigin) (Object) player.getCurrentSwing()).spearAnimationFix$setItem(stack.getItem());
        }
    }
}
