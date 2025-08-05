package red.vortx.textcolorplugin;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public final class TextColorPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        ItemStack componentStack = new ItemStack(Material.STONE_BRICKS);
        componentStack.setData(DataComponentTypes.CUSTOM_NAME,
                Component.text("This is an", ColorPalette.FUCHSIA_200)
                        .decoration(TextDecoration.ITALIC, false)
                        .append(Component.text(" owen ", ColorPalette.FUCHSIA_100))
                        .append(Component.text("stone", ColorPalette.FUCHSIA_200))
        );

        ItemStack legacyStack = new ItemStack(Material.CRACKED_STONE_BRICKS);
        ItemMeta meta = legacyStack.getItemMeta();
        meta.setDisplayName("" + ChatColor.RESET + ColorPalette.FUCHSIA_200 + "This is an" + ColorPalette.FUCHSIA_100 + " owen " + ColorPalette.FUCHSIA_200 + "stone");
        legacyStack.setItemMeta(meta);

        player.getInventory().clear();
        player.give(componentStack, legacyStack);

    }

    @Override
    public void onDisable() {
    }

}
