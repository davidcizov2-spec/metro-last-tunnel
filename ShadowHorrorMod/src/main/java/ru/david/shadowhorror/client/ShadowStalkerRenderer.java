package ru.david.shadowhorror.client;

import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.entity.ShadowStalker;

public class ShadowStalkerRenderer extends HumanoidMobRenderer<ShadowStalker, ZombieModel<ShadowStalker>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(ShadowHorrorMod.MOD_ID, "textures/entity/shadow_stalker.png");

    public ShadowStalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new ZombieModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(ShadowStalker entity) {
        return TEXTURE;
    }
}
