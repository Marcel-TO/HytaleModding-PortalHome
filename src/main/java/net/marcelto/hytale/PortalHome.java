package net.marcelto.hytale;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import javax.annotation.Nonnull;
import net.marcelto.hytale.components.PocketPortalDataComponent;
import net.marcelto.hytale.interactions.SaveLocationInteraction;
import net.marcelto.hytale.interactions.TeleportBackGoblinInteraction;
import net.marcelto.hytale.interactions.TeleportInteraction;
import net.marcelto.hytale.interactions.TeleportToGoblinInteraction;
import net.marcelto.hytale.systems.HudGoblinPortalSystem;
import net.marcelto.hytale.systems.HudPocketPortalSystem;
import net.marcelto.hytale.systems.PlayerJoinSystem;

public class PortalHome extends JavaPlugin {

  public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

  private static PortalHome instance;

  public PortalHome(@Nonnull JavaPluginInit init) {
    super(init);
    instance = this;
    LOGGER.atInfo().log("Initializing PortalHome...");
  }

  @Nonnull
  public static PortalHome get() {
    return instance;
  }

  @Override
  protected void setup() {
    // Components
    LOGGER.atInfo().log("Registering Components...");
    var pocketPortalComponent =
        this.getEntityStoreRegistry()
            .registerComponent(
                PocketPortalDataComponent.class,
                "PocketPortalDataComponent",
                PocketPortalDataComponent.CODEC);
    PocketPortalDataComponent.setComponentType(pocketPortalComponent);

    // Interactions
    LOGGER.atInfo().log("Registering PortalHome Interaction...");
    this.getCodecRegistry(Interaction.CODEC)
        .register(
            "PocketPortal_SaveLocation",
            SaveLocationInteraction.class,
            SaveLocationInteraction.CODEC);
    this.getCodecRegistry(Interaction.CODEC)
        .register(
            "PocketPortal_TeleportInteraction",
            TeleportInteraction.class,
            TeleportInteraction.CODEC);
    this.getCodecRegistry(Interaction.CODEC)
        .register(
            "GoblinPortal_TeleportInteraction",
            TeleportToGoblinInteraction.class,
            TeleportToGoblinInteraction.CODEC);
    this.getCodecRegistry(Interaction.CODEC)
        .register(
            "GoblinPortal_TeleportBackInteraction",
            TeleportBackGoblinInteraction.class,
            TeleportBackGoblinInteraction.CODEC);

    // Systems
    this.getEntityStoreRegistry().registerSystem(new HudPocketPortalSystem());
    this.getEntityStoreRegistry().registerSystem(new HudGoblinPortalSystem());
    this.getEntityStoreRegistry().registerSystem(new PlayerJoinSystem());
  }
}
