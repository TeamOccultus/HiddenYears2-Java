package net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class KingRubyStealExperienceGoal extends Goal {
    private final KingRuby kingRuby;
    private final CoolingTimer timer;
    public KingRubyStealExperienceGoal(KingRuby kingRuby, CoolingTimer timer){
        this.kingRuby = kingRuby;
        this.timer=timer;
    }
    @Override
    public void start(){
        Player player = (Player)kingRuby.getTarget();
        timer.reset();
        kingRuby.setHealth(player.getHealth()+player.totalExperience/5);
        player.totalExperience=0;
        player.sendSystemMessage(Component.translatable("message.hiddenyears:boss.king_of_ruby.steal_exp"));
    }

    @Override
    public boolean canUse() {
        return timer.use() && kingRuby.getTarget() instanceof Player;
    }
}
