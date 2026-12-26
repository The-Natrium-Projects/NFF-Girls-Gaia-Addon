package net.sodiumzh.nff.girls.gaia.registry;
import net.minecraft.resources.ResourceLocation;
import net.sodiumzh.nff.girls.data.NFFGirlsDataReaders;
import net.sodiumzh.nff.girls.gaia.NFFGirlsGaia;
import net.sodiumzh.nff.girls.registry.NFFGirlsHealingItems;
import net.sodiumzh.nfu.entity.MobApplicableItemTable;
import net.sodiumzh.nfu.registry.NFURegistry;
import net.sodiumzh.nfu.registry.NFURegistryEntryCollection;


public class NFFGirlsGaiaHealingItems {

    public static NFURegistryEntryCollection<MobApplicableItemTable> COLLECTION =
        NFURegistryEntryCollection.create(NFFGirlsHealingItems.REGISTRY, NFFGirlsGaia.MOD_ID);

    public static NFURegistry.Accessor<MobApplicableItemTable> AQUATIC =
        COLLECTION.register("aquatic", () -> MobApplicableItemTable.builder()
            .readData(new ResourceLocation(NFFGirlsGaia.MOD_ID, "healing/aquatic.json"), NFFGirlsDataReaders::readMobApplicableItemTable)
            .build());

    public static NFURegistry.Accessor<MobApplicableItemTable> ARTHROPOD =
        COLLECTION.register("arthropod", () -> MobApplicableItemTable.builder()
            .readData(new ResourceLocation(NFFGirlsGaia.MOD_ID, "healing/arthropod.json"), NFFGirlsDataReaders::readMobApplicableItemTable)
            .build());

    public static NFURegistry.Accessor<MobApplicableItemTable> MUSHROOM =
        COLLECTION.register("mushroom", () -> MobApplicableItemTable.builder()
            .readData(new ResourceLocation(NFFGirlsGaia.MOD_ID, "healing/mushroom.json"), NFFGirlsDataReaders::readMobApplicableItemTable)
            .build());
}
