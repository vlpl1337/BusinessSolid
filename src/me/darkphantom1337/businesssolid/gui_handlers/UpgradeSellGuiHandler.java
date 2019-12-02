package me.darkphantom1337.businesssolid.gui_handlers;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.gui.Sell_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_Sell_GUI;

public class UpgradeSellGuiHandler {

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public UpgradeSellGuiHandler(Main plugin) {
		this.plugin = plugin;
	}

	public static void processAction(Player p,ItemStack item) {
		Inventory upg_sell_gui = Upgrade_Sell_GUI.bsdef;
		if (item != null && item.getItemMeta() != null) {
			if (item != null && item.getItemMeta() != null) {
				String dispname = item.getItemMeta().getDisplayName();
				String bsname = upg_sell_gui.getItem(2).getItemMeta().getLore().get(0).replaceAll("§7ID: §6", "");
				if (dispname.equals("§e§lУлучшения")) {
					if (BusinessAPI.isUpgrade(bsname)) {
						Upgrade_GUI.openUpgr(p, bsname);
					} else {
						p.closeInventory();
						p.sendMessage("§e[BUSINESS]§c В вашем бизнесе запрещены улучшения!");
					}
				}
				if (dispname.equals("§c§lПродать бизнес")) {
					Sell_GUI.open(p, bsname);
				}
			}
		}
	}

}
