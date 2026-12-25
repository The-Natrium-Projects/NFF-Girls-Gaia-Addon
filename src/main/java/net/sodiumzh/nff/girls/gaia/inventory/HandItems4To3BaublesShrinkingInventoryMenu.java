package net.sodiumzh.nff.girls.gaia.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.sodiumzh.nff.girls.inventory.NFFGirlsInventoryMenuPreset0;
import net.sodiumzh.nff.services.entity.taming.INFFTamed;

/**
 * A temporary inventory menu for shrinking mob's inventory from hand items + 4 baubles to 3 baubles.
 */
@Deprecated
public class HandItems4To3BaublesShrinkingInventoryMenu extends NFFGirlsInventoryMenuPreset0 {

    public HandItems4To3BaublesShrinkingInventoryMenu(int containerId, Inventory playerInventory, Container container, INFFTamed mob) {
        super(containerId, playerInventory, container, mob);
    }

    protected void addMenuSlots() {
        this.addGeneralSlot(0, this.rightRowPos().slotBelow(2).addY(12), null);
        this.addGeneralSlot(1, this.rightRowPos().slotBelow(1).addY(8), null);
        this.addBaubleSlot(2, this.leftRowPos().addY(4), "0");
        this.addBaubleSlot(3, this.leftRowPos().slotBelow().addY(8), "1");
        this.addBaubleSlot(4, this.leftRowPos().slotBelow(2).addY(12), "2");
        this.addGeneralSlot(5, this.leftRowPos().slotBelow(3).addY(12), itemstack -> false);
    }

    public ItemStack quickMoveStack(Player player, int index) {
        int[] order = new int[]{2, 3, 4, 0, 1};
        return this.quickMovePreset(order.length, player, index, order);
    }

}
