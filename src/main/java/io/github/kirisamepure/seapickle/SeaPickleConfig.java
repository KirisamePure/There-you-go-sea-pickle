package io.github.kirisamepure.seapickle;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = SeaPickleMod.MOD_ID)
public class SeaPickleConfig implements ConfigData {
	/** Whether sea pickles emit light as in vanilla. */
	@ConfigEntry.Gui.Tooltip
	public boolean seaPickleGlow = false;
}
