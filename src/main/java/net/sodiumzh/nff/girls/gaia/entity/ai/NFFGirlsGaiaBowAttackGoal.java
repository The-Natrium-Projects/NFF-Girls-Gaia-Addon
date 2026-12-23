package net.sodiumzh.nff.girls.gaia.entity.ai;

import net.minecraft.world.item.BowItem;
import net.sodiumzh.nff.girls.entity.ai.goal.NFFGirlsBowAttackGoal;
import net.sodiumzh.nff.services.entity.ai.goal.preset.NFFRangedBowAttackGoal;
import net.sodiumzh.nff.services.entity.taming.INFFTamed;
import net.sodiumzh.nff.services.inventory.NFFTamedMobInventory;

public class NFFGirlsGaiaBowAttackGoal extends NFFRangedBowAttackGoal {

    public NFFGirlsGaiaBowAttackGoal(INFFTamed pMob, double pSpeedModifier, int pAttackIntervalMin, float pAttackRadius) {
        super(pMob, pSpeedModifier, pAttackIntervalMin, pAttackRadius);
        allowAllStatesExceptWait();
    }

    public boolean checkCanUse() {
        if (mob.getAdditionalInventory().orElseThrow().getItem(0).isEmpty())
            return false;
        else if (mob.getAdditionalInventory().orElseThrow().getItem(6).isEmpty())
            return false;
        else if (!(mob.getAdditionalInventory().orElseThrow().getItem(0).getItem() instanceof BowItem))
            return false;
        else
            return super.checkCanUse();
    }
}
