package net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardian;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class KingRubySpawnGuardian extends Goal {
    private final KingRuby kingRuby;
    private final CoolingTimer timer;

    public KingRubySpawnGuardian(KingRuby kingRuby, CoolingTimer timer) {
        this.kingRuby = kingRuby;
        this.timer = timer;
    }

    private static final int[] offest1 = new int[]{2, -2, 0, 0};
    private static final int[] offest2 = new int[]{0, 0, 2, -2};

    @Override
    public void start() {
        if (this.kingRuby.getTarget() != null) {
            this.timer.reset();
            BlockPos pos = this.kingRuby.getOnPos();
            Level level = this.kingRuby.level();
            for (int i = 0; i < 4; ++i) {
                RubyGuardian guardian = new RubyGuardian(level);
                guardian.setPos(pos.offset(offest2[i], 1, offest1[i]).getCenter());
                level.addFreshEntity(guardian);
            }
        }
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }
}
