package ru.david.shadowhorror.client;

import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.entity.ShadowStalker;

@Mod.EventBusSubscriber(modid = ShadowHorrorMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class ClientHorrorEvents {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof net.minecraft.client.player.LocalPlayer player)) {
            return;
        }
        if (player.tickCount % 20 != 0) return;

        long time = player.level().getDayTime() % 24000L;
        boolean night = time >= 13000L && time < 23000L;
        if (!night) return;

        boolean nearby = !player.level().getEntitiesOfClass(
                ShadowStalker.class, player.getBoundingBox().inflate(22.0D)
        ).isEmpty();

        if (nearby && player.tickCount % 100 == 0) {
            player.playSound(SoundEvents.AMBIENT_CAVE.value(), 0.75F, 0.65F);
        }
    }

    private ClientHorrorEvents() {}
}
