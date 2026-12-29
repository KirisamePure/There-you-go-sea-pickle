package io.github.kirisamepure.seapickle.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.kirisamepure.seapickle.SeaPickleMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SeaPickleBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {
	@Shadow
	public abstract Block getBlock();

	@ModifyReturnValue(method = "getLightEmission", at = @At("RETURN"))
	private int seapickle$disableGlow(int emission) {
		return emission > 0 && !SeaPickleMod.isGlowEnabled() && this.getBlock() instanceof SeaPickleBlock ? 0 : emission;
	}
}
