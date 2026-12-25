package net.sodiumzh.nff.girls.gaia.registry;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.sodiumzh.nff.girls.entity.hmag.HmagSkeletonGirlEntity;
import net.sodiumzh.nff.girls.gaia.NFFGirlsGaia;
import net.sodiumzh.nff.girls.gaia.entity.gaia.*;
import net.sodiumzh.nff.girls.registry.NFFGirlsBaubles;
import net.sodiumzh.nfu.item.bauble.RegisterBaubleEquippableMobsEvent;

@EventBusSubscriber(modid = NFFGirlsGaia.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class NFFGirlsGaiaBaubles
{
    @SubscribeEvent
    public static void baubleEquippableRegistration(RegisterBaubleEquippableMobsEvent event)
    {
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_DRYAD.get(), GaiaDryadEntity.class, 0, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_SPRIGGAN.get(), GaiaSprigganEntity.class, 0, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_DULLAHAN.get(), GaiaDullahanEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_HARPY.get(), GaiaHarpyEntity.class, 0, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_BANSHEE.get(), GaiaBansheeEntity.class, 0, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_SUCCUBUS.get(), GaiaSuccubusEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_MUMMY.get(), GaiaMummyEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_BEE.get(), GaiaBeeEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_VALKYRIE.get(), GaiaValkyrieEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_YUKI_ONNA.get(), GaiaYukiOnnaEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_CECAELIA.get(), GaiaCecaeliaEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_MERMAID.get(), GaiaMermaidEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_WERECAT.get(), GaiaWerecatEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_WITCH.get(), GaiaWitchEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_SHAMAN.get(), GaiaShamanEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_ENDER_DRAGON_GIRL.get(), GaiaEnderDragonGirlEntity.class, 0, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_SIREN.get(), GaiaSirenEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_ANT_WORKER.get(), GaiaAntWorkerEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_ARACHNE.get(), GaiaArachneEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_SLUDGE_GIRL.get(), GaiaSludgeGirlEntity.class, 0, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_MANDRAGORA.get(), GaiaMandragoraEntity.class, 0, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_CENTAUR.get(), GaiaCentaurEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_SATYRESS.get(), GaiaSatyressEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_ONI.get(), GaiaOniEntity.class, 2, 6);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_MINOTAURUS.get(), GaiaMinotaurusEntity.class, 2, 5);
        NFFGirlsBaubles.registerWithContinuousSlotSequence(event, NFFGirlsGaiaEntityTypes.GAIA_MATANGO.get(), GaiaMatangoEntity.class, 2, 6);
    }
}
