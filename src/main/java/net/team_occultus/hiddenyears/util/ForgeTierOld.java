package net.team_occultus.hiddenyears.util;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

/**
 * Helper class to define a custom tier
 */
@SuppressWarnings("ClassCanBeRecord")
public final class ForgeTierOld implements Tier
{
    private final int level;
    private final int uses;
    private final float speed;
    private final float attackDamageBonus;
    private final int enchantmentValue;
    @NotNull
    private final TagKey<Block> tag;
    @NotNull
    private final Supplier<Ingredient> repairIngredient;

    public ForgeTierOld(int level, int uses, float speed, float attackDamageBonus, int enchantmentValue,
                     @NotNull TagKey<Block> tag, @NotNull Supplier<Ingredient> repairIngredient)
    {
        this.level = level;
        this.uses = uses;
        this.speed = speed;
        this.attackDamageBonus = attackDamageBonus;
        this.enchantmentValue = enchantmentValue;
        this.tag = tag;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getUses()
    {
        return this.uses;
    }

    @Override
    public float getSpeed()
    {
        return this.speed;
    }

    @Override
    public float getAttackDamageBonus()
    {
        return this.attackDamageBonus;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        switch (this.level){
            case 0:
                return BlockTags.INCORRECT_FOR_WOODEN_TOOL;
            case 1:
                return BlockTags.INCORRECT_FOR_STONE_TOOL;
            case 2:
                return BlockTags.INCORRECT_FOR_IRON_TOOL;
            case 3:
                return BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
            case 4:
                return BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
            default:
                return BlockTags.INCORRECT_FOR_GOLD_TOOL;
        }
    }

    public int getLevel()
    {
        return this.level;
    }

    @Override
    public int getEnchantmentValue()
    {
        return this.enchantmentValue;
    }

    @NotNull
    public TagKey<Block> getTag()
    {
        return this.tag;
    }

    @NotNull
    @Override
    public Ingredient getRepairIngredient()
    {
        return this.repairIngredient.get();
    }

    @Override
    public String toString()
    {
        return "ForgeTier[" +
                "level=" + level + ", " +
                "uses=" + uses + ", " +
                "speed=" + speed + ", " +
                "attackDamageBonus=" + attackDamageBonus + ", " +
                "enchantmentValue=" + enchantmentValue + ", " +
                "tag=" + tag + ", " +
                "repairIngredient=" + repairIngredient + ']';
    }
}
