package ru.david.shadowhorror.event;

import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.entity.ShadowStalker;
import ru.david.shadowhorror.registry.ModEntities;

@Mod.EventBusSubscriber(modid = ShadowHorrorMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEventHandlers {
    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(
                ModEntities.SHADOW_STALKER.get(),
                SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE
        );
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SHADOW_STALKER.get(), ShadowStalker.createAttributes().build());
    }

    private ModEventHandlers() {}
}
