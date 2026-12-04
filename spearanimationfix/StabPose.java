package spearanimationfix;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;

public final class StabPose {
    private StabPose() {
    }

    public static boolean isStale(LivingEntity.SwingDescription swing, InteractionHand hand, ItemStack stack) {
        if (swing == null || swing.hand() != hand || swing.animation().type() != SwingAnimationType.STAB) {
            return false;
        }
        Item origin = ((StabOrigin) (Object) swing).spearAnimationFix$getItem();
        return !canStab(stack) || (origin != null && origin != stack.getItem());
    }

    public static boolean canStab(ItemStack stack) {
        return !stack.isEmpty()
            && (stack.getAttackAnimation().type() == SwingAnimationType.STAB
                || stack.getInteractAnimation().type() == SwingAnimationType.STAB);
    }
}
