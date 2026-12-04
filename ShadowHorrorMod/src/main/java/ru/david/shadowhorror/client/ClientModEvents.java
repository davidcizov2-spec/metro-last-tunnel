package ru.david.shadowhorror.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.registry.ModEntities;

@Mod.EventBusSubscriber(modid = ShadowHorrorMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SHADOW_STALKER.get(), ShadowStalkerRenderer::new);
    }

    private ClientModEvents() {}
}
