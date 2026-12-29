package io.github.kirisamepure.seapickle.mixin;

import io.github.kirisamepure.seapickle.SeaPickleRelighter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {
	@Shadow
	@Final
	Level level;

	/** Chunks saved under the other setting still contain the old light; fix them as they load. */
	@Inject(method = "setLoaded", at = @At("TAIL"))
	private void seapickle$relightOnLoad(boolean loaded, CallbackInfo ci) {
		if (loaded && this.level instanceof ServerLevel serverLevel) {
			SeaPickleRelighter.relight((LevelChunk) (Object) this, serverLevel.getLightEngine());
		}
	}
}
