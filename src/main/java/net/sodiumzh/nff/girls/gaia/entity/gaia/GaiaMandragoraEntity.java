package net.sodiumzh.nff.girls.gaia.entity.gaia;

import gaia.entity.Mandragora;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.LogicalSide;
import net.sodiumzh.nff.girls.entity.INFFGirlsTamed;
import net.sodiumzh.nff.girls.gaia.registry.NFFGirlsGaiaAiGoalGroups;
import net.sodiumzh.nff.girls.inventory.NFFGirlsFourBaublesInventoryMenu;
import net.sodiumzh.nff.girls.inventory.NFFGirlsSixBaublesInventoryMenu;
import net.sodiumzh.nff.girls.registry.NFFGirlsItems;
import net.sodiumzh.nff.services.entity.ai.NFFTamedMobAIState;
import net.sodiumzh.nff.services.inventory.NFFTamedInventoryMenu;
import net.sodiumzh.nff.services.inventory.NFFTamedMobInventory;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.function.Consumer;

public class GaiaMandragoraEntity extends Mandragora implements INFFGirlsTamed {
    public GaiaMandragoraEntity(EntityType<? extends GaiaMandragoraEntity> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 0;
        Arrays.fill(this.armorDropChances, 0);
        Arrays.fill(this.handDropChances, 0);
    }

    @Override
    public @Nullable NFFTamedMobInventory createAdditionalInventory() {
        return new NFFTamedMobInventory(6, this);
    }

    @Override
    public @Nullable NFFTamedInventoryMenu makeMenu(int i, Inventory inventory, Container container) {
        return new NFFGirlsSixBaublesInventoryMenu(i, inventory, container, this);
    }

    @Override
    protected void registerGoals() {
        NFFGirlsGaiaAiGoalGroups.COMMON_MELEE.addTo(this, 0);
    }


    /**
     * Disable this method to prevent nausea to players. Use doBeaconMonster() instead.
     */
    @Override
    protected void beaconMonster(int range, Consumer<LivingEntity> action) {
        return;
    }

    protected void doBeaconMonster(int range, Consumer<LivingEntity> action) {
        super.beaconMonster(range, action);
    }

    private int getDebuffRange() {
        return Math.min(2 + this.getXpLevel() / 10, 16);
    }

    public void aiStep() {
        super.aiStep();
        this.setIsScreaming(this.getTarget() != null);
        if (this.isScreaming()) {
            this.doBeaconMonster(getDebuffRange(), (living) -> {
                if (living instanceof Mob mob && this.isTamedAlliedTo(mob.getTarget())) {
                    int xpLevel = this.getXpLevel();
                    living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 99, 0, true, true));
                    if (xpLevel >= 10)
                        living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 99, 0, true, true));
                    if (xpLevel >= 30)
                        living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 99, 0, true, true));
                    if (xpLevel >= 50)
                        living.addEffect(new MobEffectInstance(MobEffects.WITHER, 99, 0, true, true));
                }
            });
        }
    }

    @Override
    public boolean shouldBypassCommonInteractions() {
        Player player = this.getOwnerInDimension();
        if (player == null) return false;
        if (player.isShiftKeyDown() && this.getAIState().equals(NFFTamedMobAIState.WAIT)
            && player.getMainHandItem().is(Items.BONE_MEAL) && player.getOffhandItem().is(NFFGirlsItems.COMMANDING_WAND.get())) {
            return true;    // Bypass common interaction here, so that the interaction can reach Mandragora#mobInteraction and bone-meal the mob
        }
        return INFFGirlsTamed.super.shouldBypassCommonInteractions();
    }

    @Override
    public InteractionResult commonInteractions(Player player, InteractionHand hand, LogicalSide side) {
        InteractionResult res = INFFGirlsTamed.super.commonInteractions(player, hand, side);
        // Block client interaction here, so that client interaction will not reach Mandragora#mobInteract and emit unexpected particles
        if (side.equals(LogicalSide.CLIENT) && player.getItemInHand(hand).is(Items.BONE_MEAL)) return InteractionResult.SUCCESS;
        return res;
    }
}
