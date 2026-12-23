package net.sodiumzh.nff.girls.gaia.entity.gaia;

import gaia.entity.Matango;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.Level;
import net.sodiumzh.nff.girls.entity.INFFGirlsTamed;
import net.sodiumzh.nff.girls.inventory.NFFGirlsSixBaublesInventoryMenu;
import net.sodiumzh.nff.services.inventory.NFFTamedInventoryMenu;
import net.sodiumzh.nff.services.inventory.NFFTamedMobInventory;
import net.sodiumzh.nff.services.inventory.NFFTamedMobInventoryWithHandItems;
import org.jetbrains.annotations.Nullable;

public class GaiaMatangoEntity extends Matango implements INFFGirlsTamed {
    public GaiaMatangoEntity(EntityType<? extends GaiaMatangoEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public @Nullable NFFTamedMobInventory createAdditionalInventory() {
        return new NFFTamedMobInventoryWithHandItems(6);
    }

    @Override
    public @Nullable NFFTamedInventoryMenu makeMenu(int i, Inventory inventory, Container container) {
        return new NFFGirlsSixBaublesInventoryMenu(i, inventory, container, this);
    }
}
