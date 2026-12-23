package net.sodiumzh.nff.girls.gaia.registry;

import net.sodiumzh.nff.girls.gaia.NFFGirlsGaia;
import net.sodiumzh.nfu.entity.anger.MobAngerReason;
import net.sodiumzh.nfu.registry.NFURegistries;
import net.sodiumzh.nfu.registry.NFURegistry;
import net.sodiumzh.nfu.registry.NFURegistryEntryCollection;

public class NFFGirlsGaiaAngerReasons {

    public static NFURegistryEntryCollection<MobAngerReason> REG = NFURegistryEntryCollection.create(NFURegistries.MOB_ANGER_REASONS, NFFGirlsGaia.MOD_ID);

    public static NFURegistry.Accessor<MobAngerReason> ILLEGAL_ATTACK = REG.register("illegal_attack", MobAngerReason::new);

}
