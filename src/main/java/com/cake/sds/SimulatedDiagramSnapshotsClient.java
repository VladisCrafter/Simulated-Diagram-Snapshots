package com.cake.sds;

import net.createmod.catnip.config.ui.BaseConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import java.util.function.Supplier;

@Mod(value = SimulatedDiagramSnapshots.MODID, dist = Dist.CLIENT)
public class SimulatedDiagramSnapshotsClient {

    public SimulatedDiagramSnapshotsClient(IEventBus modEventBus) {
        modEventBus.addListener(SimulatedDiagramSnapshotsClient::onLoadComplete);
    }

    public static void onLoadComplete(FMLLoadCompleteEvent event) {
        ModContainer container = ModList.get()
                .getModContainerById(SimulatedDiagramSnapshots.MODID)
                .orElseThrow(() -> new IllegalStateException("Simulated Diagram Snapshots mod container missing on LoadComplete"));
        Supplier<IConfigScreenFactory> configScreen = () ->
                (mc, previousScreen) -> new BaseConfigScreen(previousScreen, SimulatedDiagramSnapshots.MODID);
        container.registerExtensionPoint(IConfigScreenFactory.class, configScreen);
    }

}
