package dev.granitelib.fabric.menu;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

/**
 * Server-side 6×9 menu entry points. Read-only = {@code topClick == null}.
 */
public final class GraniteContainerMenus {

    private GraniteContainerMenus() {
    }

    /**
     * Opens a 6×9 menu with no top-slot click handling (items are display-only in the top grid).
     */
    public static void openReadOnly9x6(ServerPlayer player, Component title, Consumer<SimpleContainer> populate) {
        openClickable9x6(player, title, populate, null);
    }

    /**
     * Opens a 6×9 menu; {@code topClick} is invoked for interactions in the top 54 slots (items are
     * never moved by the handler).
     */
    public static void openClickable9x6(
            ServerPlayer player,
            Component title,
            Consumer<SimpleContainer> populate,
            @Nullable GraniteTopSlotClickHandler topClick) {
        GraniteDisplayContainer inv = new GraniteDisplayContainer(GraniteClickable9x6Handler.CONTAINER_SLOTS);
        populate.accept(inv);
        // Lock + clear happen inside GraniteClickable9x6Handler after it snapshots stacks onto display slots.
        player.openMenu(new SimpleMenuProvider(
                (syncId, playerInventory, playerEntity) ->
                        new GraniteClickable9x6Handler(syncId, playerInventory, inv, topClick),
                title));
    }

    /**
     * If the player already has a {@link GraniteClickable9x6Handler} open, refresh its display grid
     * instead of opening a new screen (preserves client slot hover on paging).
     *
     * @return true when the open menu was refreshed
     */
    public static boolean repopulateOpenClickable9x6(ServerPlayer player, Consumer<SimpleContainer> populate) {
        return repopulateOpenClickable9x6(player, null, populate, null);
    }

    /**
     * Same as {@link #repopulateOpenClickable9x6(ServerPlayer, Consumer)} but swaps the top click handler
     * when {@code topClick} is non-null (e.g. skills hub → level progression without a new screen).
     */
    public static boolean repopulateOpenClickable9x6(
            ServerPlayer player,
            Consumer<SimpleContainer> populate,
            @Nullable GraniteTopSlotClickHandler topClick) {
        return repopulateOpenClickable9x6(player, null, populate, topClick);
    }

    /**
     * Refreshes grid + optional handler; {@code title} updates the client chest header when non-null.
     */
    public static boolean repopulateOpenClickable9x6(
            ServerPlayer player,
            @Nullable Component title,
            Consumer<SimpleContainer> populate,
            @Nullable GraniteTopSlotClickHandler topClick) {
        if (player == null || populate == null) {
            return false;
        }
        if (player.containerMenu instanceof GraniteClickable9x6Handler handler) {
            handler.refreshDisplayAndHandler(populate, topClick);
            if (title != null) {
                handler.resendTitle(player, title);
            }
            return true;
        }
        return false;
    }
}
