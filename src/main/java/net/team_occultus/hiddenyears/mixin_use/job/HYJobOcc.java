package net.team_occultus.hiddenyears.mixin_use.job;

import net.team_occultus.hiddenyears.job_system.HYJob;
import net.team_occultus.hiddenyears.job_system.HYJobType;

public interface HYJobOcc {
    void setJobType(HYJobType type, boolean message);

    HYJob getJob();

    void useSkill(int index);
}
