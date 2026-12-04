package ru.david.shadowhorror.event;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.registry.ModEntities;

@Mod.EventBusSubscriber(modid = ShadowHorrorMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class WorldSpawnEvents {
    @SubscribeEvent
    public static void onBiomeLoading(BiomeLoadingEvent event) {
        event.getSpawns().getSpawner(MobCategory.MONSTER).add(
                new MobSpawnSettings.SpawnerData(ModEntities.SHADOW_STALKER.get(), 3, 1, 1)
        );
    }

    private WorldSpawnEvents() {}
}
