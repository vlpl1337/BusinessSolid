package me.darkphantom1337.businesssolid.gui_handlers;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.gui.Info_GUI;
import me.darkphantom1337.businesssolid.gui.Out_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_Sell_GUI;

public class InfoGuiHandler {

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public InfoGuiHandler(Main plugin) {
		this.plugin = plugin;
	}

	public static void processAction(Player p,ItemStack item) {
		Inventory info_gui = Info_GUI.getInventory();
		if (item != null && item.getItemMeta() != null) {
			if (item != null && item.getItemMeta() != null) {
				String dispname = item.getItemMeta().getDisplayName();
				String bsname = info_gui.getItem(4).getItemMeta().getLore().get(2).replaceAll("§7ID: §6", "");
				if (dispname.contains("Банк"))
					Out_GUI.open(p, bsname);
				if (dispname.equals("§2§lУлучшения§f/§c§lПродажа")) {
					Upgrade_Sell_GUI.open(p, bsname);
				}
			}
		}
	}
	
	public static void infoActionForBank(Inventory info_gui, Player p) {
		
	}

}
