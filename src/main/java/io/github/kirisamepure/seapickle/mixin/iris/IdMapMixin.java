package io.github.kirisamepure.seapickle.mixin.iris;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.kirisamepure.seapickle.SeaPickleMod;
import it.unimi.dsi.fastutil.objects.Object2IntFunction;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.irisshaders.iris.shaderpack.IdMap;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/** Stops shader packs from adding light around players holding a sea pickle. */
@Mixin(value = IdMap.class, remap = false)
public abstract class IdMapMixin {
	@Unique
	private static final NamespacedId SEA_PICKLE = new NamespacedId("minecraft", "sea_pickle");

	@ModifyReturnValue(method = "getItemIdMap", at = @At("RETURN"))
	private Object2IntFunction<NamespacedId> seapickle$removeItemGlow(Object2IntFunction<NamespacedId> ids) {
		if (SeaPickleMod.isGlowEnabled() || !(ids instanceof Object2IntMap<NamespacedId> map) || !map.containsKey(SEA_PICKLE)) {
			return ids;
		}

		Object2IntMap<NamespacedId> copy = new Object2IntOpenHashMap<>(map);
		copy.defaultReturnValue(map.defaultReturnValue());
		copy.removeInt(SEA_PICKLE);
		return copy;
	}
}
