package net.sodiumzh.nff.girls.gaia.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Inventory;
import net.sodiumzh.nff.girls.client.gui.screen.NFFGirlsGUIPreset0;
import net.sodiumzh.nff.services.entity.taming.INFFTamed;
import net.sodiumzh.nff.services.inventory.NFFTamedInventoryMenu;

public class NFFGirlsGaiaHandItemsThreeBaublesGUI extends NFFGirlsGUIPreset0
{

	public NFFGirlsGaiaHandItemsThreeBaublesGUI(NFFTamedInventoryMenu menu, Inventory playerInventory, INFFTamed mob)
	{
		super(menu, playerInventory, mob);
	}

	@Override
	protected void renderBg(GuiGraphics graphics, float pPartialTick, int pMouseX, int pMouseY) {			
		super.renderBg(graphics, pPartialTick, pMouseX, pMouseY);
		this.addMainScreen(graphics);
        this.addSlotBg(graphics, 0, rightRowPos().slotBelow(2).addY(12), 1, 1);
        this.addSlotBg(graphics, 1, rightRowPos().slotBelow(1).addY(20), 1, 0);
		this.addBaubleSlotBg(graphics, 2, leftRowPos().addY(4));
		this.addBaubleSlotBg(graphics, 3, leftRowPos().slotBelow(1).addY(8));
		this.addBaubleSlotBg(graphics, 4, leftRowPos().slotBelow(2).addY(12));
		this.addMobRenderBox(graphics, MobRenderBoxStyle.DARK);
		this.addInfoBox(graphics);
		this.addAttributeInfo(graphics, infoPos());
		this.renderMob(graphics);
	}

	@Override
	public int getMobRenderScale()
	{
		return 18;
	}
	
}
