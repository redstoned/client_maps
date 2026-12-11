package com.redstoned.client_maps;

import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

// thx immediately fast!!
public class ClientMapsDebugEntry implements DebugScreenEntry {
    public static final Identifier ENTRY_ID = Identifier.fromNamespaceAndPath("client_maps", "loads");
    public static final DebugGroup group = DebugGroup.Builder.titled("Client Maps " + ClientMaps.VERSION).build();

    @Override
    public void display(DebugScreenDisplayer displayer, @Nullable Level serverOrClientLevel, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
        displayer.addFactToGroup(group, "World-Disabled", (fact) -> fact.value(ClientMaps.disabled ? "Yes" : "No"));
        displayer.addFactToGroup(group, "Pending", (fact) -> fact.value(ClientMaps.pending.size()));
        displayer.addFactToGroup(group, "Blocked", (fact) -> fact.value(ClientMaps.never_load.size()));
        displayer.addFactToGroup(group, "Cached", (fact) -> fact.value(ClientMaps.cache.size()));
    }

    @Override
    public boolean isAllowed(boolean reducedDebugInfo) {
        return true;
    }
}
