package net.team_occultus.hiddenyears.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.Tags;
import net.team_occultus.hiddenyears.item.tools.CrowbarItem;
import net.team_occultus.hiddenyears.item.tools.SawItem;
import net.team_occultus.hiddenyears.recipe.crowbar.CrowBarRecipe;
import net.team_occultus.hiddenyears.recipe.saw.SawRecipe;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(Block.class)
public abstract class BlockMixin {
    @Unique
    private static final Random randomCrowBar =new Random();
    @Unique
    private static final Random randomSaw =new Random();
    @Inject(method = "playerWillDestroy",at={@At("RETURN")})
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player,CallbackInfo info) {
        if(player.getMainHandItem().getItem() instanceof CrowbarItem&& randomCrowBar.nextInt(100)%10<7&&state.is(Tags.Blocks.STORAGE_BLOCKS)){
            for (CrowBarRecipe recipe:level.getRecipeManager().getAllRecipesFor(HYRecipeType.CrowBarRecipeTYPE.get())) {
                if(state.is(recipe.block)) {
                    level.addFreshEntity(new ItemEntity(level,pos.getX(),pos.getY(),pos.getZ()
                            ,new ItemStack(recipe.output.getItem(),randomCrowBar.nextInt(recipe.min,recipe.max))));
                    break;
                }
            }
        } else if (player.getMainHandItem().getItem() instanceof SawItem&& randomCrowBar.nextInt(100)%5<4&&state.is(BlockTags.LOGS)) {
            for (SawRecipe recipe:level.getRecipeManager().getAllRecipesFor(HYRecipeType.SawRecipeType.get())) {
                if(state.is(recipe.block)) {
                    level.addFreshEntity(new ItemEntity(level,pos.getX(),pos.getY(),pos.getZ()
                            ,new ItemStack(recipe.output.getItem(),randomSaw.nextInt(recipe.min,recipe.max))));
                    break;
                }
            }
        }
    }
}
