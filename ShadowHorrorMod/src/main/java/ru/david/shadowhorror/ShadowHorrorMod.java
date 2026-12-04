package ru.david.shadowhorror;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ru.david.shadowhorror.registry.ModEntities;

@Mod(ShadowHorrorMod.MOD_ID)
public class ShadowHorrorMod {
    public static final String MOD_ID = "shadowhorror";

    public ShadowHorrorMod() {
        ModEntities.ENTITY_TYPES.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
}
