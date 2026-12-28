package com.phong.blazerodcleaner;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

/**
 * Client-side mod that drops only Blaze Rod stacks from the player's main inventory.
 */
public final class BlazeRodCleanerClient implements ClientModInitializer {
    // PlayerInventory indices 0-35 are the 27 storage slots plus the 9 hotbar slots.
    private static final int MAIN_INVENTORY_START = 0;
    private static final int MAIN_INVENTORY_END_EXCLUSIVE = 36;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(MinecraftClient client) {
        if (client.player == null || client.world == null || client.interactionManager == null) {
            return;
        }

        PlayerEntity player = client.player;
        Inventory playerInventory = player.getInventory();
        ScreenHandler currentHandler = player.currentScreenHandler;

        // Drop one matching stack per tick. This avoids sending a burst of slot packets
        // and lets the normal Minecraft screen-handler logic update inventory state.
        for (int handlerSlotId = 0; handlerSlotId < currentHandler.slots.size(); handlerSlotId++) {
            Slot slot = currentHandler.getSlot(handlerSlotId);

            // Ignore chests, furnaces, crafting slots, armor, offhand, and every other inventory.
            if (slot.inventory != playerInventory) {
                continue;
            }

            int inventoryIndex = slot.getIndex();
            if (inventoryIndex < MAIN_INVENTORY_START || inventoryIndex >= MAIN_INVENTORY_END_EXCLUSIVE) {
                continue;
            }

            if (!slot.hasStack() || !slot.getStack().isOf(Items.BLAZE_ROD)) {
                continue;
            }

            if (!slot.isEnabled() || !slot.canTakeItems(player)) {
                continue;
            }

            // SlotActionType.THROW with button 1 is the vanilla "Drop Stack" action
            // (the same result as Ctrl + Q over that inventory slot).
            client.interactionManager.clickSlot(
                    currentHandler.syncId,
                    handlerSlotId,
                    1,
                    SlotActionType.THROW,
                    player
            );

            // Re-scan next tick after the client/server inventory update.
            return;
        }
    }
}
