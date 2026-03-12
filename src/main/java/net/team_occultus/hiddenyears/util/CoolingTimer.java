package net.team_occultus.hiddenyears.util;

public class CoolingTimer {
    private long startTime=0;
    public void reset(){
        this.startTime=System.nanoTime();
    }
    private final long time;
    public enum Type{
        TICK,NANA
    }
    public boolean use(){
        System.out.println(time-(System.nanoTime() - startTime));
        return time-(System.nanoTime() - startTime)<=0;
    }
    public CoolingTimer(long time,Type type){
        switch (type){
            case NANA -> this.time = time;
            case TICK -> this.time = time*1000000L;
            default -> this.time=time;
        }
    }
    public CoolingTimer(long time){
        this.time = time*1000000L;
    }


    public long nanaTime(){
        long t =System.nanoTime()-this.time - startTime;
        if(t>0){
            return t;
        }else{
            return 0;
        }
    }
    public int tickTime(){
        return (int)(this.nanaTime()/1000000L);
    }
}
