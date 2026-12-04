package spearanimationfix.mixin;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import spearanimationfix.StabPose;

@Mixin(HumanoidModel.class)
abstract class ThirdPersonStabMixin {
    @Inject(method = "setupAttackAnimation", at = @At("HEAD"), cancellable = true, require = 1)
    private void spearAnimationFix$skipStaleAvatarStab(HumanoidRenderState state, CallbackInfo callback) {
        LivingEntity.SwingDescription swing = state.currentSwing;
        if (!(state instanceof AvatarRenderState) || swing == null) {
            return;
        }
        InteractionHand hand = swing.hand();
        HumanoidArm arm = hand.asArm(state.mainArm);
        if (StabPose.isStale(swing, hand, state.getUseItemStackForArm(arm))) {
            callback.cancel();
        }
    }
}
