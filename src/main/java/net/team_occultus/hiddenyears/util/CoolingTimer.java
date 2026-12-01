package net.team_occultus.hiddenyears.util;

public class CoolingTimer {
    private long startTime;

    public void reset() {
        this.startTime = System.nanoTime();
    }

    private final long time;

    public enum Type {
        TICK, NANA
    }

    public boolean use() {
        return this.time - (System.nanoTime() - this.startTime) <= 0;
    }

    public CoolingTimer(long time, Type type, long initTime) {
        switch (type) {
            case NANA -> this.time = time;
            case TICK -> this.time = time * 50000000L;
            default -> this.time = time;
        }
        this.startTime = System.nanoTime() - time + initTime;
    }

    public CoolingTimer(long time, long initTime) {
        this(time, Type.TICK, initTime);
    }

    public CoolingTimer(long time) {
        this(time, Type.TICK, 0);
    }

    public long nanaTime() {
        long t = System.nanoTime() - this.time - this.startTime;
        if (t > 0) {
            return t;
        } else {
            return 0;
        }
    }

    public int tickTime() {
        return (int) (this.nanaTime() / 1000000L);
    }
}
