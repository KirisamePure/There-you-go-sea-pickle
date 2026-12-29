package io.github.kirisamepure.seapickle.iris;

import java.io.IOException;

import net.irisshaders.iris.Iris;
import net.irisshaders.iris.api.v0.IrisApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Only touch this class when Iris is installed. */
public final class IrisCompat {
	private static final Logger LOGGER = LoggerFactory.getLogger("there-you-go-sea-pickle");

	private IrisCompat() {
	}

	/** Reloads the active shader pack so that its block and item IDs are built again. */
	public static void reloadShaders() {
		if (!IrisApi.getInstance().isShaderPackInUse()) {
			return;
		}

		try {
			Iris.reload();
		} catch (IOException e) {
			LOGGER.error("Could not reload the shader pack after changing the sea pickle setting", e);
		}
	}
}
