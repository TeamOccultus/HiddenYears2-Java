package net.team_occultus.hiddenyears.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import net.team_occultus.hiddenyears.item.CrowbarItem;
import net.team_occultus.hiddenyears.item.HammerItem;
import net.team_occultus.hiddenyears.item.SawItem;
import net.team_occultus.hiddenyears.recipe.CrowBarRecipe;
import net.team_occultus.hiddenyears.recipe.HammerRecipe;
import net.team_occultus.hiddenyears.recipe.SawRecipe;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(Block.class)
public abstract class BlockMixin {
    @Unique
    private static final Random randomCrowBar = new Random();
    @Unique
    private static final Random randomSaw = new Random();
    @Unique
    private static final Random randomHammer = new Random();

    @Unique
    private static void drop(Level level, BlockPos pos, ItemStack stack) {
        if (stack.isEmpty()) {
            return;
        }
        level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, stack));
    }

    @Inject(method = "playerWillDestroy", at = @At("RETURN"))
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player, CallbackInfoReturnable<BlockState> cir) {
        if (level.isClientSide()) {
            return;
        }
        ItemStack tool = player.getMainHandItem();
        switch (tool.getItem()) {
            case SawItem sawItem when state.is(BlockTags.LOGS) -> {
                for (RecipeHolder<SawRecipe> holder : level.getRecipeManager().getAllRecipesFor(HYRecipeTypes.SAW.get())) {
                    SawRecipe recipe = holder.value();
                    if (!state.is(recipe.block())) {
                        continue;
                    }
                    // Bedrock SawEvents: 85% sticks x2-5, 80% saw-dust output, 20% the log itself
                    if (randomSaw.nextFloat() < 0.85F) {
                        drop(level, pos, new ItemStack(Items.STICK, 2 + randomSaw.nextInt(4)));
                    }
                    if (randomSaw.nextFloat() < 0.8F) {
                        drop(level, pos, new ItemStack(recipe.output().getItem(), recipe.amount().nextInt(randomSaw)));
                    }
                    if (randomSaw.nextFloat() < 0.2F) {
                        drop(level, pos, new ItemStack(state.getBlock()));
                    }
                    break;
                }
            }
            case CrowbarItem crowbarItem when state.is(Tags.Blocks.STORAGE_BLOCKS) -> {
                for (RecipeHolder<CrowBarRecipe> holder : level.getRecipeManager().getAllRecipesFor(HYRecipeTypes.CROWBAR.get())) {
                    CrowBarRecipe recipe = holder.value();
                    if (!state.is(recipe.block())) {
                        continue;
                    }
                    // Bedrock CrowbarEvents: 70% nugget output
                    if (randomCrowBar.nextFloat() < 0.7F) {
                        drop(level, pos, new ItemStack(recipe.output().getItem(), recipe.amount().nextInt(randomCrowBar)));
                    }
                    break;
                }
            }
            case HammerItem hammerItem -> {
                // Bedrock ToolTypeComponent: mining with a hammer always debuffs the miner,
                // and hammer-recipe blocks additionally drop bonus material (85%).
                player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0, false, false));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0, false, false));
                ItemStack mined = state.getBlock().asItem().getDefaultInstance();
                for (RecipeHolder<HammerRecipe> holder : level.getRecipeManager().getAllRecipesFor(HYRecipeTypes.HAMMER.get())) {
                    HammerRecipe recipe = holder.value();
                    if (!recipe.ingredient().test(mined)) {
                        continue;
                    }
                    if (randomHammer.nextFloat() < 0.85F) {
                        drop(level, pos, new ItemStack(recipe.output().getItem(), recipe.amount().nextInt(randomHammer)));
                    }
                    break;
                }
            }
            default -> {
            }
        }
    }
}
