package dev.minecraftmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Files;
import java.nio.file.Path;

public final class SetupMod implements ModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("MinecraftLiveUpdater");
    private int ticks;

    @Override
    public void onInitialize() {
        Path marker = FabricLoader.getInstance().getGameDir()
            .resolve("kubejs").resolve(".live-update-ready");

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            // Only the local integrated server may consume update requests.
            if (!server.isSingleplayer() || ++ticks % 40 != 0) return;
            try {
                // The Windows updater creates this marker after all files have downloaded.
                if (!Files.deleteIfExists(marker)) return;

                // Run the same command that was successfully tested manually.
                LOGGER.info("Live update received; executing /reload");
                int result = server.getCommandManager().executeWithPrefix(
                    server.getCommandSource().withLevel(4), "reload");
                LOGGER.info("Reload command returned {}", result);
            } catch (Exception e) {
                LOGGER.error("Live reload request failed", e);
            }
        });
        LOGGER.info("Live update bridge ready");
    }
}
