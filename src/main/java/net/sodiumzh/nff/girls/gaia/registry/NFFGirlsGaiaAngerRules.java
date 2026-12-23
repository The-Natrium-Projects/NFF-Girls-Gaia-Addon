package net.sodiumzh.nff.girls.gaia.registry;

import net.sodiumzh.nff.girls.gaia.NFFGirlsGaia;
import net.sodiumzh.nfu.entity.anger.MobAngerReason;
import net.sodiumzh.nfu.entity.anger.MobAngerRules;
import net.sodiumzh.nfu.registry.NFURegistries;
import net.sodiumzh.nfu.registry.NFURegistry;
import net.sodiumzh.nfu.registry.NFURegistryEntryCollection;

public class NFFGirlsGaiaAngerRules {

    public static NFURegistryEntryCollection<MobAngerRules> REG = NFURegistryEntryCollection.create(NFURegistries.MOB_ANGER_RULES, NFFGirlsGaia.MOD_ID);

    public static NFURegistry.Accessor<MobAngerRules> ILLEGAL_ATTACK = REG.register("illegal_attack", () -> new MobAngerRules()
        .forReason(NFFGirlsGaiaAngerReasons.ILLEGAL_ATTACK.get()));

}
