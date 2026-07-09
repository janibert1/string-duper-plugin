package nl.jdries.stringduper;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.TripwireHook;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class StringDuper extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("StringDuper enabled — tripwire hook dupe active");
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (event.getPlayer().getGameMode() == GameMode.CREATIVE) return;

        Block block = event.getBlock();
        if (block.getType() != Material.TRIPWIRE_HOOK) return;

        TripwireHook hookData = (TripwireHook) block.getBlockData();
        // attached = true means both hooks are placed and connected with string
        if (!hookData.isAttached()) return;

        // Drop one bonus string — the dupe yield
        block.getWorld().dropItemNaturally(block.getLocation().add(0.5, 0.5, 0.5),
                new ItemStack(Material.STRING, 1));
    }
}
