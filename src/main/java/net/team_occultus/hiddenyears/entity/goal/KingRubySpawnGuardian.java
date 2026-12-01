package net.team_occultus.hiddenyears.entity.goal;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.entity.KingRuby;
import net.team_occultus.hiddenyears.entity.RubyGuardian;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class KingRubySpawnGuardian extends Goal {
    private static final int[] OFFSET_1 = new int[]{2, -2, 0, 0}, OFFSET_2 = new int[]{0, 0, 2, -2};
    private final KingRuby kingRuby;
    private final CoolingTimer timer;

    public KingRubySpawnGuardian(KingRuby kingRuby, CoolingTimer timer) {
        this.kingRuby = kingRuby;
        this.timer = timer;
    }

    @Override
    public void start() {
        if (this.kingRuby.getTarget() != null) {
            this.timer.reset();
            BlockPos pos = this.kingRuby.getOnPos();
            Level level = this.kingRuby.level();
            for (int i = 0; i < 4; ++i) {
                RubyGuardian guardian = new RubyGuardian(level);
                guardian.setPos(pos.offset(OFFSET_2[i], 1, OFFSET_1[i]).getCenter());
                level.addFreshEntity(guardian);
            }
        }
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }
}
