package net.sodiumzh.nff.girls.gaia.entity.gaia;

import gaia.entity.Bee;
import gaia.entity.goal.MobAttackGoal;
import gaia.registry.GaiaSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Container;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sodiumzh.nff.girls.entity.INFFGirlsTamed;
import net.sodiumzh.nff.girls.entity.ai.NFFGirlsAIUtils;
import net.sodiumzh.nff.girls.entity.ai.goal.NFFGirlsFlyingFollowOwnerGoal;
import net.sodiumzh.nff.girls.entity.ai.goal.NFFGirlsRangedAttackGoal;
import net.sodiumzh.nff.girls.entity.ai.goal.target.*;
import net.sodiumzh.nff.girls.gaia.entity.IBlocksGaiaDynamicGoals;
import net.sodiumzh.nff.girls.gaia.entity.INFFGirlsGaiaChargeAttackingMob;
import net.sodiumzh.nff.girls.gaia.entity.ai.NFFGirlsGaiaFlyingChargeAttackGoal;
import net.sodiumzh.nff.girls.gaia.registry.NFFGirlsGaiaProjectileProviders;
import net.sodiumzh.nff.girls.inventory.NFFGirlsHandItemsFourBaublesDefaultInventoryMenu;
import net.sodiumzh.nff.girls.inventory.NFFGirlsHandItemsTwoBaublesInventoryMenu;
import net.sodiumzh.nff.girls.sound.NFFGirlsSoundPresets;
import net.sodiumzh.nff.services.entity.ai.goal.preset.NFFFlyingLandGoal;
import net.sodiumzh.nff.services.entity.ai.goal.preset.NFFFlyingRandomMoveGoal;
import net.sodiumzh.nff.services.entity.ai.goal.preset.target.NFFHurtByTargetGoal;
import net.sodiumzh.nff.services.entity.taming.NFFTamingMapping;
import net.sodiumzh.nff.services.inventory.NFFTamedInventoryMenu;
import net.sodiumzh.nff.services.inventory.NFFTamedMobInventory;
import net.sodiumzh.nff.services.inventory.NFFTamedMobInventoryWithHandItems;
import net.sodiumzh.nfu.entity.NFUItemProjectileEntity;
import net.sodiumzh.nfu.util.NFUMathStatics;
import net.sodiumzh.nfu.util.NFUReflectionStatics;

import javax.annotation.Nonnull;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

public class GaiaBeeEntity extends Bee implements INFFGirlsTamed, IBlocksGaiaDynamicGoals, INFFGirlsGaiaChargeAttackingMob {

    protected static final EntityDataAccessor<Boolean> DATA_IS_CHARGING = SynchedEntityData.defineId(GaiaBeeEntity.class,
        EntityDataSerializers.BOOLEAN);

    private final int HONEY_COLLECTING_COOLDOWN = 5 * 60 * 20;
    //private int currentHoneyCollectingCooldown = HONEY_COLLECTING_COOLDOWN;
    /*private EntityDataAccessor<Integer> DATA_HONEY_LEVEL =
        SynchedEntityData.defineId(GaiaBeeEntity.class, EntityDataSerializers.INT);
*/
    public GaiaBeeEntity(EntityType<? extends GaiaBeeEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 0;
        Arrays.fill(this.armorDropChances, 0);
        Arrays.fill(this.handDropChances, 0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_IS_CHARGING, false);
        //entityData.define(DATA_HONEY_LEVEL, 0);
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        //compound.putInt("AttackPhase", this.getAttackPhase());
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        //this.setAttackPhase(compound.getInt("AttackPhase"));
    }
    /* AI */

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(3, new NFFGirlsRangedAttackGoal(this, 1.2d, 3 * 20, 15f)
            .setStartCondition(NFFGirlsAIUtils.predicateTargetFurtherThan(6d)));
        this.goalSelector.addGoal(4, new NFFGirlsGaiaFlyingChargeAttackGoal(this, 1.2d)
            .setStartCondition(NFFGirlsAIUtils.predicateTargetCloserThan(6d)));
        //this.goalSelector.addGoal(4, new NFFMeleeAttackGoal(this, 1d, false));
        this.goalSelector.addGoal(5, new NFFFlyingLandGoal(this, 1.5d).setHeightOffset(1d));
        this.goalSelector.addGoal(6, new NFFGirlsFlyingFollowOwnerGoal(this, 1.5d));
        this.goalSelector.addGoal(8, new NFFFlyingRandomMoveGoal(this, 1.0d).heightLimit(7));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
        this.goalSelector.addGoal(11, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NFFGirlsOwnerHurtByTargetGoal(this));
        targetSelector.addGoal(2, new NFFHurtByTargetGoal(this));
        targetSelector.addGoal(3, new NFFGirlsOwnerHurtTargetGoal(this));
        targetSelector.addGoal(5, new NFFGirlsNearestHostileToSelfTargetGoal(this));
        targetSelector.addGoal(6, new NFFGirlsNearestHostileToOwnerTargetGoal(this));
        targetSelector.addGoal(7, new NFFGirlsNearestPotentiallyHostileToSelfTargetGoal(this));
        targetSelector.addGoal(8, new NFFGirlsNearestPotentiallyHostileToOwnerTargetGoal(this));
        targetSelector.addGoal(9, new NFFGirlsAttackingStrategyTargetGoal(this));
    }

    /* Combat */
    public static final int ADD_POISON_LEVEL_DEFAULT = 1;
    public static final int ADD_POISON_TICKS_DEFAULT = 200;
    public int addPoisonLevel = 1;
    public int addPoisonTicks = 10 * 20;	// 10s, equal to hornet poisoning time in hard mode

    @Override
    public boolean doHurtTarget(Entity entity)
    {
        if (!super.doHurtTarget(entity))
            return false;
        // Remove old poison effect and add new one
        if (entity instanceof LivingEntity living)
        {
            MobEffectInstance instance = living.getActiveEffectsMap().get(MobEffects.POISON);
            // The expected duration of poison added in super class
            int superExpectedDuration =
                level().getDifficulty() == Difficulty.NORMAL ? 100 : (
                    level().getDifficulty() == Difficulty.HARD ? 200 : 0);
            // If the poison is no stronger than the super class given effect, remove it
            if (instance != null && instance.getAmplifier() <= 1 && instance.getDuration() <= superExpectedDuration)
            {
                living.getActiveEffectsMap().remove(MobEffects.POISON);
                instance = null;
            }
            // Add when don't have poison effect, or have lower level than this mob's adding level, or have the same level but with a shorter duration time
            if (instance == null
                || instance.getAmplifier() == addPoisonLevel && instance.getDuration() < addPoisonTicks
                || instance.getAmplifier() < addPoisonLevel)
            {
                // Add poison based on this mob's properties
                living.removeEffect(MobEffects.POISON);
                living.addEffect(new MobEffectInstance(MobEffects.POISON, addPoisonTicks, addPoisonLevel));
            }
        }
        return true;
    }

    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        if (target.isAlive()) {
            playSound(GaiaSounds.GAIA_SHOOT.get(), 1.0F, 1.0F / (getRandom().nextFloat() * 0.4F + 0.8F));
            NFUItemProjectileEntity prj = NFFGirlsGaiaProjectileProviders.POISON_PROJECTILE_FRIENDED.apply(this);
            prj.setPos(this.getEyePosition());
            prj.shootTo(NFUMathStatics.relToAbs(new Vec3(0d, 1d, 0d), target.getBoundingBox()), 1f, 2.0f);
            this.level().addFreshEntity(prj);
            this.setAnimationState(1);
            this.setAnimationPlay(true);
            this.setAnimationTimer(0);
        }

    }
/*
    @Override
    public int getCurrentHoneyCollectingCooldown() {
        return currentHoneyCollectingCooldown;
    }

    @Override
    public int getOverallHoneyCollectingCooldown() {
        return HONEY_COLLECTING_COOLDOWN;
    }

    public int getHoneyLevel() {
        return this.entityData.get(DATA_HONEY_LEVEL);
    }

    @Override
    public void setHoneyLevel(int val) {
        this.entityData.set(DATA_HONEY_LEVEL, val);
    }*/

    /* Inventory */

    @Override
    public NFFTamedMobInventory createAdditionalInventory() {
        return new NFFTamedMobInventoryWithHandItems(6, this);
    }

    @Override
    public NFFTamedInventoryMenu makeMenu(int containerId, Inventory playerInventory, Container container) {
        return new NFFGirlsHandItemsFourBaublesDefaultInventoryMenu(containerId, playerInventory, container, this);
    }

    /* Save and Load */

    @Override
    protected SoundEvent getAmbientSound()
    {
        return NFFGirlsSoundPresets.generalAmbient(super.getAmbientSound());
    }

    // ------------------ Misc ------------------ //
    @Override
    @Nonnull
    public Component getTypeName() {
        EntityType<?> typeBefore = NFFTamingMapping.getTypeBefore(this);
        return typeBefore != null ? typeBefore.getDescription() : super.getTypeName();
    }

    @Override
    public boolean shouldSitOnWaiting() {
        return false;
    }

    @Override
    public List<Class<? extends Goal>> getGoalsToRemove() {
        return List.of(RangedAttackGoal.class, MobAttackGoal.class);
    }

    // This may cause mob losing target
    @Override
    public void stopBeingAngry() {
    }

    @Override
    public boolean isCharging() {
        return this.getEntityData().get(DATA_IS_CHARGING);
    }

    @Override
    public void setIsCharging(boolean charging) {
        this.getEntityData().set(DATA_IS_CHARGING,  charging);
    }

    @Override
    public void playChargeAttackSound() {
    }

    private static final Field ANIMATION_PLAY = NFUReflectionStatics.findFieldIfDeclared(Bee.class, "animationPlay")
        .orElseThrow();
    private static final Field ANIMATION_TIMER = NFUReflectionStatics.findFieldIfDeclared(Bee.class, "animationTimer")
        .orElseThrow();

    protected void setAnimationPlay(boolean val) {
        NFUReflectionStatics.setValue(ANIMATION_PLAY, this, val);
    }

    protected void setAnimationTimer(int val) {
        NFUReflectionStatics.setValue(ANIMATION_TIMER, this, val);
    }
}
