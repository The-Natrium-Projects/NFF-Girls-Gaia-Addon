package net.sodiumzh.nff.girls.gaia.client.renderer;

import gaia.client.renderer.WerecatRenderer;
import gaia.client.renderer.layer.WerecatEyesLayer;
import gaia.entity.Werecat;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.sodiumzh.nff.girls.gaia.NFFGirlsGaia;
import net.sodiumzh.nff.girls.gaia.entity.gaia.GaiaWerecatEntity;

import java.util.Locale;

public class NFFGirlsGaiaWerecatRenderer extends WerecatRenderer {

    private static final ResourceLocation MYGO_TEXTURE_LOCATION = new ResourceLocation(NFFGirlsGaia.MOD_ID, "textures/entity/gaia_werecat_rana.png");

    public NFFGirlsGaiaWerecatRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.layers.removeIf(l -> l instanceof WerecatEyesLayer);
    }

    public ResourceLocation getTextureLocation(Werecat mob) {
        if (mob instanceof GaiaWerecatEntity tamed
            && mob.hasCustomName()
            && (mob.getCustomName().getString().toLowerCase(Locale.ENGLISH).equals("rana")
            || mob.getCustomName().getString().toLowerCase(Locale.ENGLISH).equals("raana")
            || mob.getCustomName().getString().toLowerCase(Locale.ENGLISH).equals("ra-na")
        ))
        {
            return MYGO_TEXTURE_LOCATION;
        }
        return super.getTextureLocation(mob);
    }
}
