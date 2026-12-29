package io.github.kirisamepure.seapickle.mixin.iris;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.kirisamepure.seapickle.SeaPickleMod;
import io.github.kirisamepure.seapickle.iris.SeaPickleShaderIds;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.irisshaders.iris.shaderpack.materialmap.BlockMaterialMapping;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BlockMaterialMapping.class, remap = false)
public abstract class BlockMaterialMappingMixin {
	@ModifyReturnValue(method = "createBlockStateIdMap", at = @At("RETURN"))
	private static Object2IntMap<BlockState> seapickle$removeGlow(Object2IntMap<BlockState> ids) {
		if (!SeaPickleMod.isGlowEnabled()) {
			SeaPickleShaderIds.removeGlow(ids);
		}

		return ids;
	}
}
