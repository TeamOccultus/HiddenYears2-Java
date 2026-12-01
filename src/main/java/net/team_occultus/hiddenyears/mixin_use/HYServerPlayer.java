package net.team_occultus.hiddenyears.mixin_use;

import net.team_occultus.hiddenyears.mixin_use.job.HYJobOcc;

public interface HYServerPlayer extends HYJobOcc {
    void setCoin(int count);

    void addCoin(int count);

    void reduceCoin(int count);

    void sendCoinCountMessage();

    int getCoin();
}
