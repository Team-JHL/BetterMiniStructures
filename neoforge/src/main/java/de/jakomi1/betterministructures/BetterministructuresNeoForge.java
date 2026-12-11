package de.jakomi1.betterministructures;

import de.jakomi1.betterministructures.init.BetterministructuresModBlocks;
import de.jakomi1.betterministructures.init.BetterministructuresModItems;
import dev.faststats.ErrorTracker;
import dev.faststats.Metrics;
import dev.faststats.neoforge.NeoForgeContext;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(BetterministructuresMod.MODID)
public class BetterministructuresNeoForge {
    public static final ErrorTracker ERROR_TRACKER = ErrorTracker.contextAware();
    private final NeoForgeContext context = new NeoForgeContext.Factory(BetterministructuresMod.MODID, "dd4d97c00d36f69ea83ba543d3c6e8e6")
            .errorTrackerService(ERROR_TRACKER)
            .metrics(Metrics.Factory::create)
            .create();

    public BetterministructuresNeoForge(IEventBus modEventBus) {
        BetterministructuresModBlocks.REGISTRY.register(modEventBus);
        BetterministructuresModItems.REGISTRY.register(modEventBus);
    }
}
