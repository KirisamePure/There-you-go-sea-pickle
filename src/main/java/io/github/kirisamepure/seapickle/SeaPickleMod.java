package io.github.kirisamepure.seapickle;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.minecraft.world.InteractionResult;

public class SeaPickleMod implements ModInitializer {
	public static final String MOD_ID = "there-you-go-sea-pickle";

	/** Copy of the config value, read from the render, server and light threads. */
	private static volatile boolean glow = false;
	private static volatile Runnable onGlowChanged = () -> { };

	@Override
	public void onInitialize() {
		ConfigHolder<SeaPickleConfig> holder = AutoConfig.register(SeaPickleConfig.class, GsonConfigSerializer::new);
		glow = holder.getConfig().seaPickleGlow;
		holder.registerSaveListener((h, config) -> {
			if (glow != config.seaPickleGlow) {
				glow = config.seaPickleGlow;
				onGlowChanged.run();
			}
			return InteractionResult.SUCCESS;
		});
	}

	public static boolean isGlowEnabled() {
		return glow;
	}

	public static void setGlowChangedCallback(Runnable callback) {
		onGlowChanged = callback;
	}
}
