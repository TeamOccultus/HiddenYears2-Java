package net.team_occultus.hiddenyears.job_system.job.basic.archer;

import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.job_system.job.basic.pastor.PastorTalent;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class ArcherSkill1 extends HYJobSkill {
    private final CoolingTimer timer;
    public ArcherSkill1(){
        this.timer=new CoolingTimer(200);
    }
    public void useSkill(ServerPlayer player,int level){
        timer.reset();
        this.use =true;
        player.setHealth(player.getHealth()+level*1.2f);
    }
    private boolean use=false;
    @Override
    public void tick(ServerPlayer player, int lv, HYJobTalent talent1){
        if(this.use){
            PastorTalent talent = (PastorTalent) talent1;
            talent.timer.reset();
            this.use=false;
        }
    }
    @Override
    public boolean canUse(){
        return timer.use();
    }
}
