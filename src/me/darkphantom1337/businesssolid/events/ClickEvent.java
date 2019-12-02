package me.darkphantom1337.businesssolid.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.gui.Buy_GUI;
import me.darkphantom1337.businesssolid.gui.Info_GUI;
import me.darkphantom1337.businesssolid.gui.Out_GUI;
import me.darkphantom1337.businesssolid.gui.Sell_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_Sell_GUI;
import me.darkphantom1337.businesssolid.gui_handlers.BuyGuiHandler;
import me.darkphantom1337.businesssolid.gui_handlers.InfoGuiHandler;
import me.darkphantom1337.businesssolid.gui_handlers.OutMoneyHandler;
import me.darkphantom1337.businesssolid.gui_handlers.SellGuiHandler;
import me.darkphantom1337.businesssolid.gui_handlers.UpgradeGuiHandler;
import me.darkphantom1337.businesssolid.gui_handlers.UpgradeSellGuiHandler;

public class ClickEvent implements Listener {

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public ClickEvent(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onMenuClick(InventoryClickEvent e) {
		Inventory inv = e.getClickedInventory();
		ItemStack item = e.getCurrentItem();
		Player p = (Player) e.getWhoClicked();
		if (inv != null) {
			String name = inv.getTitle();
			if (name.equals(Sell_GUI.getTitle())) {
				SellGuiHandler.processAction(p, item);
				e.setCancelled(true);
			}
			if (name.equals(Buy_GUI.getTitle())) {
				BuyGuiHandler.processAction(p, item);
				e.setCancelled(true);
			}
			if (name.equals(Info_GUI.getTitle())) {
				InfoGuiHandler.processAction(p, item);
				e.setCancelled(true);
			}
			if (name.equals(Out_GUI.getTitle())) {
				OutMoneyHandler.processAction(p, item);
				e.setCancelled(true);
			}
			if (name.equals(Upgrade_Sell_GUI.getTitle())) {
				UpgradeSellGuiHandler.processAction(p, item);
				e.setCancelled(true);
			}
			if (name.equals(Upgrade_GUI.getTitle())) {
				UpgradeGuiHandler.processAction(p, item, e.getSlot());
				e.setCancelled(true);
			}
		}
	}
}
