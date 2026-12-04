package ru.david.shadowhorror.event;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.david.shadowhorror.ShadowHorrorMod;
import ru.david.shadowhorror.entity.ShadowStalker;
import ru.david.shadowhorror.registry.ModEntities;

@Mod.EventBusSubscriber(modid = ShadowHorrorMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class WorldSpawnEvents {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
            return;
        }

        if (player.tickCount % 100 != 0) return;

        ServerLevel level = player.serverLevel();
        if (level.getDifficulty() == net.minecraft.world.Difficulty.PEACEFUL) return;

        long dayTime = level.getDayTime() % 24000L;
        if (dayTime < 13000L || dayTime >= 23000L) return;

        if (!level.getEntitiesOfClass(ShadowStalker.class, player.getBoundingBox().inflate(48.0D)).isEmpty()) {
            return;
        }

        if (level.random.nextInt(10) != 0) return;

        int dx = level.random.nextBoolean() ? 1 : -1;
        int dz = level.random.nextBoolean() ? 1 : -1;
        int distanceX = 10 + level.random.nextInt(9);
        int distanceZ = 10 + level.random.nextInt(9);
        BlockPos horizontal = player.blockPosition().offset(dx * distanceX, 0, dz * distanceZ);
        BlockPos spawnPos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, horizontal);

        if (level.getMaxLocalRawBrightness(spawnPos) > 7) return;
        if (!level.getBlockState(spawnPos).isAir()) return;
        if (!level.getBlockState(spawnPos.below()).isSolid()) return;

        ShadowStalker stalker = ModEntities.SHADOW_STALKER.get().create(level);
        if (stalker == null) return;

        stalker.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D,
                level.random.nextFloat() * 360.0F, 0.0F);
        stalker.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), MobSpawnType.NATURAL, null, null);
        level.addFreshEntity(stalker);
    }

    private WorldSpawnEvents() {}
}
