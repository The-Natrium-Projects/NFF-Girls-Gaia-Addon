package net.sodiumzh.nff.girls.gaia.entity.tamingprocess;

import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.ForgeRegistries;
import net.sodiumzh.nff.services.entity.taming.NFFTamableComponent;
import net.sodiumzh.nff.services.entity.taming.TamingProcessItemGivingProgress;
import net.sodiumzh.nfu.object.ServerOnly;
import net.sodiumzh.nfu.util.NFUTagStatics;

import java.util.HashSet;
import java.util.Set;

public class GaiaMatangoFriendingProcess extends TamingProcessItemGivingProgress {

    private static final ServerOnly<Set<Block>> ALL_MUSHROOM_BLOCKS = new ServerOnly<>(new HashSet<>());
    private static final TagKey<Item> TAG_MUSHROOM = NFUTagStatics.createItemTag("forge", "mushrooms");

    private static void loadMushroomBlockSet() {
        ALL_MUSHROOM_BLOCKS.get().clear();
        ForgeRegistries.ITEMS.getValues().stream()
            .filter(item -> item instanceof BlockItem bi && item.getDefaultInstance().is(TAG_MUSHROOM))
            .map(item -> ((BlockItem) item).getBlock())
            .filter(block -> block != Blocks.AIR)
            .forEach(block -> ALL_MUSHROOM_BLOCKS.get().add(block));
    }

    @Override
    public boolean additionalConditions(Player player, Mob mob) {
        if (ALL_MUSHROOM_BLOCKS.get().isEmpty())
            loadMushroomBlockSet();
        long scoreBlock = player.level().getBlockStates(mob.getBoundingBox().inflate(8d))
            .filter(bs -> ALL_MUSHROOM_BLOCKS.get().contains(bs.getBlock()))
            .count();
        int scoreEntity = player.level().getEntitiesOfClass(MushroomCow.class, mob.getBoundingBox().inflate(8d)).size() * 4;
        return scoreBlock + scoreEntity >= 32L;
    }

    @Override
    public void tamableInit(NFFTamableComponent nffTamableComponent) {

    }
}
