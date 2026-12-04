package ru.david.shadowhorror.registry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.entity.ShadowStalker;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ShadowHorrorMod.MOD_ID);

    public static final RegistryObject<EntityType<ShadowStalker>> SHADOW_STALKER = ENTITY_TYPES.register(
            "shadow_stalker",
            () -> EntityType.Builder.<ShadowStalker>of(ShadowStalker::new, MobCategory.MONSTER)
                    .sized(0.65F, 1.95F)
                    .clientTrackingRange(10)
                    .build("shadowhorror:shadow_stalker")
    );

    private ModEntities() {}
}
