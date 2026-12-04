package spearanimationfix.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.effects.SpearAnimations;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import spearanimationfix.StabPose;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
abstract class FirstPersonStabMixin {
    @ModifyVariable(method = "submitArmWithItem", at = @At("HEAD"), index = 6, argsOnly = true, require = 1)
    private float spearAnimationFix$swingProgress(
        float progress, PlayerRenderState player, FirstPersonHandsAndItemsRenderState hands,
        float frameTime, float viewPitch, InteractionHand hand, float swingProgress, ItemStack renderedItem
    ) {
        return spearAnimationFix$isStale(player, hand, renderedItem) ? 0.0f : progress;
    }

    @Redirect(
        method = "submitArmWithItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/model/effects/SpearAnimations;firstPersonAttack"
                + "(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V"
        ),
        require = 1
    )
    private void spearAnimationFix$drawStabForRenderedItem(
        float progress, PoseStack pose, int armSign, HumanoidArm arm,
        PlayerRenderState player, FirstPersonHandsAndItemsRenderState hands,
        float frameTime, float viewPitch, InteractionHand hand, float swingProgress,
        ItemStack renderedItem, float equipProgress, PoseStack handPose, SubmitNodeCollector collector, int light
    ) {
        if (!spearAnimationFix$isStale(player, hand, renderedItem)) {
            SpearAnimations.firstPersonAttack(progress, pose, armSign, arm);
        }
    }

    @Unique
    private static boolean spearAnimationFix$isStale(PlayerRenderState player, InteractionHand hand, ItemStack item) {
        AvatarRenderState avatar = player.avatarRenderState;
        return avatar != null && StabPose.isStale(avatar.currentSwing, hand, item);
    }
}
