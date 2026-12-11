package com.redstoned.client_maps.mixin.client;

import com.redstoned.client_maps.ClientMapsDebugEntry;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenEntries.class)
public class DebugEntriesMixin {
    @Inject(at = @At("RETURN"), method = "bootstrap")
    private static void addClientMapsEntry(WritableRegistry<DebugScreenEntry> registry, CallbackInfo ci) {
        Registry.register(registry, ClientMapsDebugEntry.ENTRY_ID, new ClientMapsDebugEntry());
    }
}
