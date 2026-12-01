package net.team_occultus.hiddenyears.item;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Java counterpart of Bedrock {@code hiddenyears:effective_food} / {@code hiddenyears:hidden_effect_food}:
 * applies a set of mob effects, removes a set of mob effects, and optionally returns a glass bottle.
 */
public class EffectFoodItem extends Item {
    private final List<MobEffectInstance> applied;
    private final List<Holder<MobEffect>> removed;
    private final boolean returnsBottle;

    public EffectFoodItem(Properties properties, FoodProperties food, List<MobEffectInstance> applied, List<Holder<MobEffect>> removed, boolean returnsBottle) {
        super(properties.food(food));
        this.applied = applied;
        this.removed = removed;
        this.returnsBottle = returnsBottle;
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity living) {
        ItemStack result = super.finishUsingItem(stack, level, living);
        if (!level.isClientSide) {
            for (Holder<MobEffect> effect : this.removed) {
                living.removeEffect(effect);
            }
            for (MobEffectInstance effect : this.applied) {
                living.addEffect(new MobEffectInstance(effect));
            }
        }
        if (this.returnsBottle) {
            if (living instanceof Player player && player.isCreative()) {
                return stack;
            }
            return new ItemStack(Items.GLASS_BOTTLE);
        }
        return result;
    }
}
