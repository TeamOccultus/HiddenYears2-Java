package net.team_occultus.hiddenyears.job_system.job.basic.pastor;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class PastorSkill1 extends HYJobSkill {
    private final CoolingTimer timer;

    public PastorSkill1() {
        this.timer = new CoolingTimer(120);
    }

    private boolean use = false;
    private int tick = 0;

    @Override
    public void useSkill(ServerPlayer player, int lv) {
        this.timer.reset();
        this.tick = 0;
        this.use = true;
    }

    @Override
    public void tick(ServerPlayer player, int lv, HYJobTalent talent) {
        if (this.use) {
            ++this.tick;
            if (this.tick % 8 == 0) {
                ItemStack arrowItem = new ItemStack(Items.ARROW);
                ServerLevel level = player.serverLevel();
                Arrow arrow = new Arrow(level, player.getX(), player.getY() + 0.5, player.getZ(), arrowItem.copy(), arrowItem.copy());
                arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0f, 5f, 0f);
                level.addFreshEntity(arrow);
                if (this.tick == 24) {
                    this.use = false;
                }
            }
        }
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }
}
