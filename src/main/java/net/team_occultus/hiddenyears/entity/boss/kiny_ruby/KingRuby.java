package net.team_occultus.hiddenyears.entity.boss.kiny_ruby;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal.KingRubyPastLighting;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal.KingRubySpawnGuardian;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.goal.KingRubyStealExperienceGoal;
import net.team_occultus.hiddenyears.mixin_use.boss_event.ServerBEBuilder;
import net.team_occultus.hiddenyears.register.entity.HYBossEntityTypes;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

@Mod.EventBusSubscriber(modid = HiddenYears.MODID,bus= Mod.EventBusSubscriber.Bus.FORGE,value= Dist.CLIENT)
public class KingRuby extends PathfinderMob implements GeoEntity{
    private final ServerBossEvent bossEvent;
    private CoolingTimer stealExperienceTimer;
    private CoolingTimer spawnGuardianTimer;
    private CoolingTimer pastLightingTimer;
    public KingRuby(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.xpReward = 500;
        this.setHealth(this.getMaxHealth());
        this.bossEvent= (ServerBossEvent) ServerBEBuilder.of(Component.translatable("entity.hiddenyears.king_of_ruby"))
                .setTexture(HealthBarEmpty,HealthBarFill)
                .setSizeUV(268,19, ServerBEBuilder.Type.EMPTY)
                .setSizeUV(268,19, ServerBEBuilder.Type.FILLED)
                .offestAuto()
                .build()
                .setDarkenScreen(true);
    }
    @Override
    protected void registerGoals(){
        this.stealExperienceTimer =new CoolingTimer(300,150);
        this.spawnGuardianTimer =new CoolingTimer(500,200);
        this.pastLightingTimer =new CoolingTimer(800,260);
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1,new KingRubyStealExperienceGoal(this,this.stealExperienceTimer));
        this.goalSelector.addGoal(1,new KingRubySpawnGuardian(this,this.spawnGuardianTimer));
        this.goalSelector.addGoal(1,new KingRubyPastLighting(this,this.pastLightingTimer));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.6D));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Mob.class, 8.0F));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }
    public KingRuby(Level level){
        this(HYBossEntityTypes.KingOfRubyType.get(),level);
    }
    @Override
    public void knockback(double p_147241_, double p_147242_, double p_147243_){

    }
    @Override
    public void aiStep(){
        super.aiStep();
        this.bossEvent.setProgress(this.getHealth()/this.getMaxHealth());
    }
    private boolean isAttack=false;
    public boolean doHurtTarget(Entity entity){
        boolean isHurt= super.doHurtTarget(entity);
        if(isHurt){
            this.isAttack = true;
        }
        return isHurt;
    }
    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }
    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }
    public static AttributeSupplier.Builder createAttributes(){
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 800.0D)
                .add(Attributes.ATTACK_DAMAGE, 5D)
                .add(Attributes.MOVEMENT_SPEED, 0.6D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D)
                ;

    }
    boolean isDance=false;
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar control) {
        control.add(new AnimationController<GeoAnimatable>(this, "control",1,state ->{
            if(this.isAttack){
                this.isAttack=false;
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation.king_of_ruby.attack"));
            }else if(this.isDance){
                this.isDance=false;
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation.king_of_ruby.dance"));
            } else if(state.isMoving()){
                return state.setAndContinue(RawAnimation.begin().thenLoop("animation.king_of_ruby.walk"));
            }
            return state.setAndContinue(RawAnimation.begin().thenLoop("animation.king_of_ruby.idle"));
        }));
    }
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 1.8F;
    }

    @Override
    public boolean canBeLeashed(Player player) {
        return false;
    }
    private static final ResourceLocation HealthBarEmpty= new ResourceLocation(HiddenYears.MODID,"textures/ui/ruby_bar_empty.png");
    private static final ResourceLocation HealthBarFill= new ResourceLocation(HiddenYears.MODID,"textures/ui/ruby_bar_filled.png");

}
