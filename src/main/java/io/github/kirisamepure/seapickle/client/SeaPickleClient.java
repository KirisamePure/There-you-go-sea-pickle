package io.github.kirisamepure.seapickle.client;

import io.github.kirisamepure.seapickle.SeaPickleMod;
import io.github.kirisamepure.seapickle.SeaPickleRelighter;
import io.github.kirisamepure.seapickle.iris.IrisCompat;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public class SeaPickleClient implements ClientModInitializer {
	/** The client keeps a few chunks beyond the render distance. */
	private static final int EXTRA_CHUNKS = 4;

	@Override
	public void onInitializeClient() {
		SeaPickleMod.setGlowChangedCallback(() -> {
			Minecraft minecraft = Minecraft.getInstance();
			minecraft.execute(() -> {
				relightEverything(minecraft);

				if (FabricLoader.getInstance().isModLoaded("iris")) {
					IrisCompat.reloadShaders();
				}
			});
		});
	}

	private static void relightEverything(Minecraft minecraft) {
		IntegratedServer server = minecraft.getSingleplayerServer();

		if (server != null) {
			server.execute(() -> SeaPickleRelighter.relightLoadedChunks(server));
		}

		// The server only sends light updates for the edge of the view distance, so the client
		// has to recompute its own copy as well.
		ClientLevel level = minecraft.level;

		if (level == null || minecraft.player == null) {
			return;
		}

		ChunkPos center = minecraft.player.chunkPosition();
		int radius = minecraft.options.getEffectiveRenderDistance() + EXTRA_CHUNKS;

		for (int x = center.x - radius; x <= center.x + radius; x++) {
			for (int z = center.z - radius; z <= center.z + radius; z++) {
				LevelChunk chunk = level.getChunkSource().getChunk(x, z, ChunkStatus.FULL, false);

				if (chunk != null) {
					SeaPickleRelighter.relight(chunk, level.getLightEngine());
				}
			}
		}
	}
}
