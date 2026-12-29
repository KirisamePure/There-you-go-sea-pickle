package io.github.kirisamepure.seapickle.iris;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SeaPickleBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Shader packs draw the glow themselves, based on the ID they assign to a block in block.properties and
 * regardless of the light it emits. Dry sea pickles never glow, so submerged ones are given the dry ID.
 */
public final class SeaPickleShaderIds {
	private SeaPickleShaderIds() {
	}

	public static void removeGlow(Object2IntMap<BlockState> ids) {
		for (Block block : BuiltInRegistries.BLOCK) {
			if (!(block instanceof SeaPickleBlock)) {
				continue;
			}

			for (BlockState wet : block.getStateDefinition().getPossibleStates()) {
				if (!wet.getValue(SeaPickleBlock.WATERLOGGED) || !ids.containsKey(wet)) {
					continue;
				}

				BlockState dry = wet.setValue(SeaPickleBlock.WATERLOGGED, false);

				if (ids.containsKey(dry) && ids.getInt(dry) != ids.getInt(wet)) {
					ids.put(wet, ids.getInt(dry));
				} else {
					// The pack does not tell them apart: treat both as ordinary, unlisted blocks.
					ids.removeInt(wet);
					ids.removeInt(dry);
				}
			}
		}
	}
}
