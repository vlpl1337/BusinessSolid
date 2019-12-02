package me.darkphantom1337.businesssolid.gui_handlers;

import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;
import me.darkphantom1337.businesssolid.gui.Buy_GUI;

public class BuyGuiHandler {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public BuyGuiHandler(Main plugin) {
		this.plugin = plugin;
	}

	public static MsgDataFile msg;

	public static void processAction(Player p, ItemStack item) {
		Inventory clinv = Buy_GUI.buy_gui;
		if (item != null && item.getItemMeta() != null) {
			if (item != null && item.getItemMeta() != null) {
				if (item.getItemMeta().getDisplayName().equals("§a§lКупить бизнес"))
					buyActionForBuy(p, clinv);
				if (item.getItemMeta().getDisplayName().equals("§c§lОтмена покупки"))
					p.closeInventory();
			}
		}
	}

	@SuppressWarnings({ "static-access", "deprecation" })
	public static void buyActionForBuy(Player p, Inventory buy) {
		String bsname = buy.getItem(4).getItemMeta().getLore().get(2).replaceAll("§7ID: §6", "");
		Integer price = BusinessAPI.getPrice(bsname);
		if (BusinessAPI.getOwner(bsname).equals("§aНа продаже")) {
			if (!BusinessAPI.getLastOwner(bsname).equals(p.getName())) {
				if (plugin.econ.getBalance(p.getName()) >= price) {
					if (PlayerDataFile.addBuyedBs(p.getUniqueId())) {
						plugin.econ.withdrawPlayer(p.getName(), price);
						BusinessAPI.setOwner(bsname, p.getName());
						PlayerDataFile.addToBuyedListBs(p.getUniqueId(), bsname);
						List<String> enabl = BusinessAPI.getEnabled();
						enabl.add(bsname);
						BusinessAPI.setEnabled(enabl);
						String[] l = BusinessAPI.getHoloCord(bsname).split(";");
						Location loc = new Location(Bukkit.getWorld(l[0]), Double.parseDouble(l[1]),
								Double.parseDouble(l[2]), Double.parseDouble(l[3]));
						plugin.getHologram.get(bsname).delete();
						plugin.getHologram.remove(bsname);
						if (!BusinessAPI.getLastOwner(bsname).equals("LastOwnerNULL")) {
							plugin.econ.depositPlayer(BusinessAPI.getLastOwner(bsname), price);
							Bukkit.getPlayer(BusinessAPI.getLastOwner(bsname))
									.sendMessage(msg.get("LastOwn-Buyed")
											.replaceAll("%dispname%", BusinessAPI.getDisplayName(bsname))
											.replaceAll("%price%", "" + price).replaceAll("%summa%", "" + price));
						}
						Hologram.createHologram(bsname, loc);
						p.closeInventory();
						p.sendMessage(msg.get("Succes-Buy").replaceAll("%bsname%", bsname));
					}
				} else {
					p.sendMessage(msg.get("No-Money"));
					p.closeInventory();
				}
			} else {
				p.closeInventory();
				p.sendMessage("§e[BUSINESS] §cВы не можете выкупить бизнес который выставили на продажу.");
			}
		} else {
			p.closeInventory();
			p.sendMessage(msg.get("Already-Buyed"));
		}
	}

}
