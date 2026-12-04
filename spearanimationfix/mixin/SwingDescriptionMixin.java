package spearanimationfix.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import spearanimationfix.StabOrigin;

@Mixin(LivingEntity.SwingDescription.class)
abstract class SwingDescriptionMixin implements StabOrigin {
    @Unique
    private Item spearAnimationFix$item;

    @Override
    public Item spearAnimationFix$getItem() {
        return spearAnimationFix$item;
    }

    @Override
    public void spearAnimationFix$setItem(Item item) {
        spearAnimationFix$item = item;
    }
}
