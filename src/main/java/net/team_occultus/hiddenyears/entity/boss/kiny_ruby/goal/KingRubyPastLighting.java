package net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class KingRubyPastLighting extends Goal {
    private final KingRuby kingRuby;
    private final CoolingTimer timer;
    public KingRubyPastLighting(KingRuby kingRuby, CoolingTimer timer){
        this.kingRuby = kingRuby;
        this.timer=timer;
    }

    @Override
    public void start(){
            LivingEntity entity = kingRuby.getTarget();
            if(entity!=null){
                timer.reset();
                Level level = kingRuby.level();
                entity.sendSystemMessage(Component.translatable("message.hiddenyears.boss.king_of_ruby.past_lightning"));
                LightningBolt lightningBolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
                lightningBolt.setPos(entity.position());
                level.addFreshEntity(lightningBolt);
            }

    }
    @Override
    public boolean canUse() {
        System.out.println(timer.use());
        return timer.use();
    }
}
