package net.sodiumzh.nff.girls.gaia.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.sodiumzh.nff.girls.inventory.NFFGirlsInventoryMenuPreset0;
import net.sodiumzh.nff.services.entity.taming.INFFTamed;

public class NFFGirlsGaiaFiveBaublesInventoryMenu extends NFFGirlsInventoryMenuPreset0 {
    public NFFGirlsGaiaFiveBaublesInventoryMenu(int containerId, Inventory playerInventory, Container container, INFFTamed mob) {
        super(containerId, playerInventory, container, mob);
    }

    protected void addMenuSlots() {
        this.addBaubleSlot(0, this.leftRowPos().addY(4), "0");
        this.addBaubleSlot(1, this.leftRowPos().slotBelow().addY(8), "1");
        this.addBaubleSlot(2, this.leftRowPos().slotBelow(2).addY(12), "2");
        this.addBaubleSlot(3, this.rightRowPos().slotBelow(1).addY(8), "3");
        this.addBaubleSlot(4, this.rightRowPos().slotBelow(2).addY(12), "4");
    }

    public ItemStack quickMoveStack(Player player, int index) {
        int[] order = new int[]{0, 1, 2, 3, 4};
        return this.quickMovePreset(order.length, player, index, order);
    }
}
