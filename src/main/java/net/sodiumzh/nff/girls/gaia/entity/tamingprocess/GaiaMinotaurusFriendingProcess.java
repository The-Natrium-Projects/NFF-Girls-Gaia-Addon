package net.sodiumzh.nff.girls.gaia.entity.tamingprocess;

import gaia.registry.GaiaRegistry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sodiumzh.nff.girls.NFFGirls;
import net.sodiumzh.nff.girls.gaia.NFFGirlsGaia;
import net.sodiumzh.nff.girls.gaia.registry.NFFGirlsGaiaAngerReasons;
import net.sodiumzh.nff.girls.gaia.registry.NFFGirlsGaiaAngerRules;
import net.sodiumzh.nff.services.entity.taming.NFFTamableComponent;
import net.sodiumzh.nff.services.entity.taming.NFFTamingProcess;
import net.sodiumzh.nfu.entity.anger.MobAngerHandlerComponent;
import net.sodiumzh.nfu.entity.anger.MobAngerRules;
import net.sodiumzh.nfu.entity.component.EntityComponentAPI;
import net.sodiumzh.nfu.entity.taming.TamingInteractionResult;
import net.sodiumzh.nfu.network.NFUDataSerializers;
import net.sodiumzh.nfu.util.NFUEntityStatics;
import net.sodiumzh.nfu.util.NFUParticleStatics;

import javax.annotation.Nullable;
import java.util.UUID;

/**
 * Logic: Player should hold a
 */
public class GaiaMinotaurusFriendingProcess extends NFFTamingProcess {

    protected static final String KEY_ONGOING_PLAYER = "ongoingPlayer";
    protected static final String KEY_PROGRESS = "progress";
    protected final int requiredAttackTimes;

    public GaiaMinotaurusFriendingProcess(int requiredAttackTimes) {
        super();
        this.setAngerRules(NFFGirlsGaiaAngerRules.ILLEGAL_ATTACK.get());
        this.setInterruptionRules(NFFGirlsGaiaAngerRules.ILLEGAL_ATTACK.get());
        this.requiredAttackTimes = requiredAttackTimes;
    }

    @Override
    public void tamableInit(NFFTamableComponent c) {
        // Oni holds the metal club on offhand instead of main hand in original gaia, swap it here
        if (c.getEntity().getMainHandItem().isEmpty() && !c.getEntity().getOffhandItem().isEmpty()) {
            c.getEntity().setItemInHand(InteractionHand.MAIN_HAND, c.getEntity().getOffhandItem());
            c.getEntity().setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
        }
    }

    @Override
    public TamingInteractionResult handleInteract(Player player, Mob mob, InteractionHand interactionHand) {
        return TamingInteractionResult.unhandled(mob);
    }



    private static final UUID ATTACK_TIMEOUT_TIMER_ID = UUID.fromString("a77e3414-4b60-4a51-8c2a-0661bdf606cd");

    @Override
    public void serverTick(Mob mob) {
        int progress = this.getProgress(mob);
        // Update strength effect each 0.5s
        if (mob.tickCount % 10 == 0 && progress > 0) {
            mob.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 19, (this.getProgress(mob) - 1) / 2));
        }
        // When player is absent or too far away, interrupt. Check each 0.5s.
        // First 0.5s is skipped to avoid interruption on saving&loading
        if (mob.tickCount > 10 && mob.tickCount % 10 == 0) {
            Player ongoing = this.getOngoingPlayer(mob);
            if (ongoing == null || ongoing.distanceToSqr(mob) > 32d * 32d)
                this.interruptAll(mob, false);
        }
        this.getTamable(mob).setAlwaysHostileTo(this.getOngoingPlayer(mob));
        if (!this.isInAnyProcess(mob)) {
            EntityComponentAPI.getDefaultTimer(mob).removeActionTimer(ATTACK_TIMEOUT_TIMER_ID);
        }
    }

    @Nullable
    public Player getOngoingPlayer(Mob mob) {
        return this.getTamable(mob).getDataComponent()
            .getVariable(KEY_ONGOING_PLAYER, UUID.class)
            .map(uuid -> mob.level().getPlayerByUUID(uuid))
            .orElse(null);
    }

    public void setOngoingPlayer(Mob mob, Player player) {
        this.getTamable(mob).getDataComponent().putPermanentVariable(KEY_ONGOING_PLAYER, player.getUUID(), NFUDataSerializers.UUID.get());
    }

    @Override
    public void interrupt(Player player, Mob mob, boolean isQuiet) {
        if (this.isInProcess(player, mob)) {
            var dataComponent =  this.getTamable(mob).getDataComponent();
            dataComponent.putPermanentVariable(KEY_ONGOING_PLAYER, null, NFUDataSerializers.UUID.get());
            dataComponent.putPermanentVariable(KEY_PROGRESS, 0, NFUDataSerializers.INT.get());
            EntityComponentAPI.getDefaultTimer(mob).removeActionTimer(ATTACK_TIMEOUT_TIMER_ID);
            if (!isQuiet)
                NFUParticleStatics.sendAngryParticlesToEntityDefault(mob);
        }
    }

    @Override
    public boolean interruptAll(Mob mob, boolean isQuiet) {
        var dataComponent =  this.getTamable(mob).getDataComponent();
        boolean res = isInAnyProcess(mob);
        dataComponent.putPermanentVariable(KEY_ONGOING_PLAYER, null, NFUDataSerializers.UUID.get());
        dataComponent.putPermanentVariable(KEY_PROGRESS, 0, NFUDataSerializers.INT.get());
        EntityComponentAPI.getDefaultTimer(mob).removeActionTimer(ATTACK_TIMEOUT_TIMER_ID);
        if (res && !isQuiet)
            NFUParticleStatics.sendAngryParticlesToEntityDefault(mob);
        return res;
    }

    @Override
    public boolean isInProcess(Player player, Mob mob) {
        return player.getUUID().equals(this.getTamable(mob).getDataComponent().getVariable(KEY_ONGOING_PLAYER, UUID.class).orElseGet(() -> new UUID(0L, 0L)))
            && this.getTamable(mob).getDataComponent().getVariable(KEY_PROGRESS, Integer.class).orElse(0) > 0;
    }

    @Override
    public boolean isInAnyProcess(Mob mob) {
        var dataComponent =  this.getTamable(mob).getDataComponent();
        return dataComponent.getVariable(KEY_ONGOING_PLAYER, UUID.class).filter(id -> !id.equals(new UUID(0L, 0L))).isPresent()
            && dataComponent.getVariable(KEY_PROGRESS, Integer.class).filter(i -> i > 0).isPresent();
    }

    public int getProgress(Mob mob) {
        return this.isInAnyProcess(mob) ? this.getTamable(mob).getDataComponent().getVariable(KEY_PROGRESS, Integer.class).orElse(0) : 0;
    }

    public void setProgress(Mob mob, int value) {
        this.getTamable(mob).getDataComponent().putPermanentVariable(KEY_PROGRESS, value, NFUDataSerializers.INT.get());
    }

    public void onProgressChange(Mob mob, int progress) {
        mob.removeEffect(MobEffects.DAMAGE_BOOST);
        if (progress > 0) {
            mob.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 19, (progress - 1) / 2));
            // If not attacked for 15s, reduce progress
            EntityComponentAPI.getDefaultTimer(mob).addDelayedAction(ATTACK_TIMEOUT_TIMER_ID, () ->
                    this.setProgress(mob, this.getProgress(mob) - 1),
                15 * 20, 1, true, false);
        }
    }

    @Mod.EventBusSubscriber(modid = NFFGirlsGaia.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class EventListeners {

        @SubscribeEvent
        public static void onHurt(LivingHurtEvent event) {
            // player attack mob
            if (event.getEntity() instanceof Mob mob
                && event.getSource().getEntity() instanceof Player player
                && event.getAmount() >= 0.1f
                && NFFTamableComponent.getOptional(mob).map(NFFTamableComponent::getTamingProcess).orElse(null) instanceof GaiaMinotaurusFriendingProcess process
                && (process.isInProcess(player, mob) || !process.isInAnyProcess(mob)))
            {
                // Melee attack
                // Legal attack, progress increase
                if (player.getItemInHand(InteractionHand.MAIN_HAND).is(GaiaRegistry.METAL_CLUB.get())
                    && event.getSource().is(DamageTypes.PLAYER_ATTACK))
                {
                    if (NFFTamableComponent.getOptional(mob).orElseThrow().getAngerHandler().isAngryAt(player)) {
                        NFUParticleStatics.sendAngryParticlesToEntityDefault(mob);
                    }
                    else {
                        event.setAmount(0.1f);
                        process.setOngoingPlayer(mob, player);
                        process.setProgress(mob, process.getProgress(mob) + 1);
                        process.onProgressChange(mob, process.getProgress(mob));
                        NFUParticleStatics.sendGlintParticlesToEntityDefault(mob);
                        if (process.getProgress(mob) >= process.requiredAttackTimes)
                            process.doTaming(player, mob);
                        else {
                            Vec3 v = player.position().subtract(mob.position());
                            Vec3 knockbackDir = new Vec3(v.x(), 0d, v.z()).normalize();
                            NFUEntityStatics.knockbackOnServer(mob, 3, knockbackDir.x(), knockbackDir.z());
                        }
                    }
                }
                else if (process.isInProcess(player, mob)) {
                    // Illegal attack (indirect, magic)
                    if (event.getSource().isIndirect() || event.getSource().is(DamageTypes.MAGIC)) {
                        process.interrupt(player, mob, false);
                        MobAngerHandlerComponent.setAngryAtForMob(mob, player, NFFGirlsGaiaAngerReasons.ILLEGAL_ATTACK.get());
                    }

                    // Other invalid attack, just cancel the damage
                    else {
                        event.setAmount(0.1f);
                    }
                }
            }
            // Mob attack player, decrease
            if (event.getEntity() instanceof Player player
                && event.getSource().getEntity() instanceof Mob mob
                && NFFTamableComponent.getOptional(mob).map(NFFTamableComponent::getTamingProcess).orElse(null) instanceof GaiaMinotaurusFriendingProcess process
                && (process.isInProcess(player, mob)))
            {
                process.setProgress(mob, process.getProgress(mob) - 1);
                NFUParticleStatics.sendSmokeParticlesToEntityDefault(mob);
                if (process.getProgress(mob) <= 0) process.interruptAll(mob, true);
                process.onProgressChange(mob, process.getProgress(mob));
                // Set knockback
                Vec3 v = mob.position().subtract(player.position());
                Vec3 knockbackDir = new Vec3(v.x(), 0d, v.z()).normalize();
                NFUEntityStatics.knockbackOnServer(player, 3, knockbackDir.x(), knockbackDir.z());
                // Add effect
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 10 * 20));
            }
        }

    }
}
