package net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class KingRubyStealExperienceGoal extends Goal {
    private final KingRuby kingRuby;
    private final CoolingTimer timer;

    public KingRubyStealExperienceGoal(KingRuby kingRuby, CoolingTimer timer) {
        this.kingRuby = kingRuby;
        this.timer = timer;
    }

    @Override
    public void start() {
        Player player = (Player) this.kingRuby.getTarget();
        if (player instanceof ServerPlayer player1) {
            this.timer.reset();
            this.kingRuby.setHealth(this.kingRuby.getHealth() + (int) ((player.experienceProgress + player.experienceLevel) * 7 / 5));
            player1.setExperienceLevels(0);
            player1.setExperiencePoints(0);
            player1.sendSystemMessage(Component.translatable("message.hiddenyears.boss.king_of_ruby.steal_exp"));
        }
    }

    @Override
    public boolean canUse() {
        return this.timer.use() && this.kingRuby.getTarget() instanceof Player;
    }
}
