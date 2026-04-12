package net.team_occultus.hiddenyears.item.medicines;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.data_component.item.ComplexPotionData;
import net.team_occultus.hiddenyears.register.data_component_tag.HYComponentTagsItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ComplexPotionItem extends Item {
    public ComplexPotionItem(Properties properties) {
        super(properties);
    }
    public UseAnim getUseAnimation(ItemStack p_41452_) {
        return UseAnim.DRINK;
    }
    public static FoodProperties FOOD_PROPERTIES = new FoodProperties.Builder()
            .build();
    public void appendHoverText(@NotNull ItemStack item, @NotNull TooltipContext context , @NotNull List<Component> components, @NotNull TooltipFlag flag) {
        ComplexPotionData data= item.get(HYComponentTagsItem.COMPLEX_POTION_DATA);
        if(data!=null){
            components.add(Component.translatable("ui.complex_potion.effect"));
            PotionContents.addPotionTooltip(data.effects,component->components.add(component.copy().withColor(0xFFFFFF))
                    ,1.0f,context.tickRate());
        }
    }
    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity livingEntity){
        ComplexPotionData data= stack.get(HYComponentTagsItem.COMPLEX_POTION_DATA);
        if(data!=null){
            for (MobEffectInstance effectInstance : data.effects) {
                livingEntity.addEffect(effectInstance);
            }
        }
        if(livingEntity instanceof Player player&&!player.isCreative())return new ItemStack(Items.GLASS_BOTTLE);
        else return stack;
    }
    @Override
    public @NotNull ItemStack getDefaultInstance(){
        ItemStack item = new ItemStack(this);
        item.set(HYComponentTagsItem.COMPLEX_POTION_DATA.get(),new ComplexPotionData(List.of()));
        return item;
    }
}
