package io.github.kirisamepure.seapickle;

import io.github.kirisamepure.seapickle.mixin.ChunkMapAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.SeaPickleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.lighting.LevelLightEngine;

/**
 * Block light is stored in chunks, so changing what a sea pickle emits does not affect light that was
 * already computed. This asks the light engine to re-evaluate every sea pickle in a chunk.
 */
public final class SeaPickleRelighter {
	private SeaPickleRelighter() {
	}

	public static void relight(ChunkAccess chunk, LevelLightEngine lightEngine) {
		LevelChunkSection[] sections = chunk.getSections();

		for (int i = 0; i < sections.length; i++) {
			LevelChunkSection section = sections[i];

			// Palette check: skips almost every section without visiting its blocks.
			if (section.hasOnlyAir() || !section.maybeHas(SeaPickleRelighter::isSeaPickle)) {
				continue;
			}

			BlockPos origin = SectionPos.of(chunk.getPos(), chunk.getSectionYFromSectionIndex(i)).origin();

			for (int y = 0; y < 16; y++) {
				for (int z = 0; z < 16; z++) {
					for (int x = 0; x < 16; x++) {
						if (isSeaPickle(section.getBlockState(x, y, z))) {
							lightEngine.checkBlock(origin.offset(x, y, z));
						}
					}
				}
			}
		}
	}

	/** Must be called on the server thread. */
	public static void relightLoadedChunks(MinecraftServer server) {
		for (ServerLevel level : server.getAllLevels()) {
			for (ChunkHolder holder : ((ChunkMapAccessor) level.getChunkSource().chunkMap).seapickle$getVisibleChunkMap().values()) {
				ChunkAccess chunk = holder.getChunkIfPresent(ChunkStatus.FULL);

				if (chunk != null) {
					relight(chunk, level.getLightEngine());
				}
			}
		}
	}

	private static boolean isSeaPickle(BlockState state) {
		return state.getBlock() instanceof SeaPickleBlock;
	}
}
