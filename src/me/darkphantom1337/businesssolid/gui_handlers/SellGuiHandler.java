package me.darkphantom1337.businesssolid.gui_handlers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;
import me.darkphantom1337.businesssolid.files.UpgradeFile;
import me.darkphantom1337.businesssolid.gui.Sell_GUI;

public class SellGuiHandler {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public SellGuiHandler(Main plugin) {
		this.plugin = plugin;
	}

	public static MsgDataFile msg;

	public static void processAction(Player p, ItemStack item) {
		Inventory clinv = Sell_GUI.bsdef;
		if (item != null && item.getItemMeta() != null) {
			if (item.getItemMeta().getDisplayName().contains("$"))
				sellactionForSumm(item, clinv);
			if (item.getItemMeta().getDisplayName().equals(clinv.getItem(22).getItemMeta().getDisplayName()))
				sellactionForReset(clinv);
			if (item.getItemMeta().getDisplayName().equals("§aПродать бизнес"))
				sellactionForSELL(p, clinv);
			if (item.getItemMeta().getDisplayName().equals("§cОтмена продажи"))
				p.closeInventory();
		}
	}

	public static void sellactionForSumm(ItemStack item, Inventory clinv) {
		ItemMeta imeta = item.getItemMeta();
		String name = imeta.getDisplayName();
		Integer summa = Integer.parseInt(name.replaceAll("§7", " ").replaceAll("[^0-9]", ""));
		Integer allsumma = Integer.parseInt(clinv.getItem(22).getItemMeta().getDisplayName().replaceAll("[^0-9]", ""));
		Sell_GUI.summa_meta.setDisplayName("§eЦена продажи безнеса: §a" + (allsumma + summa));
		Sell_GUI.summa_meta.setLore(
				Arrays.asList(new String[] { "§7Бизнес будет выставен на продажу за §a" + (allsumma + summa) + "§7$",
						"\n§7Нажмите §eЛКМ/ПКМ §7чтобы сбросить сумму к 0" }));
		Sell_GUI.summa_stack.setItemMeta(Sell_GUI.summa_meta);
		clinv.setItem(22, Sell_GUI.summa_stack);
	}

	public static void sellactionForReset(Inventory clinv) {
		Sell_GUI.summa_meta.setDisplayName("§eЦена продажи безнеса: §a" + 0);
		Sell_GUI.summa_meta.setLore(Arrays.asList(new String[] { "§7Бизнес будет выставен на продажу за §a" + 0 + "§7$",
				"\n§7Нажмите §eЛКМ/ПКМ §7чтобы сбросить сумму к 0" }));
		Sell_GUI.summa_stack.setItemMeta(Sell_GUI.summa_meta);
		clinv.setItem(22, Sell_GUI.summa_stack);
	}

	@SuppressWarnings({ "deprecation", "static-access" })
	public static void sellactionForSELL(Player p, Inventory clinv) {
		String bsname = clinv.getItem(40).getItemMeta().getLore().get(2).replaceAll("§7ID: §6", "");
		plugin.econ.withdrawPlayer(p.getName(), BusinessAPI.getCurrentBank(bsname));
		Integer lasrprice = BusinessAPI.getPrice(bsname);
		Integer comis = lasrprice / 10;
		Integer price = Integer
				.parseInt(Sell_GUI.bsdef.getItem(22).getItemMeta().getDisplayName().replaceAll("[^0-9]", ""));
		BusinessAPI.getOwner(bsname);
		if (price >= (lasrprice + comis)) {
			BusinessAPI.setPrice(bsname, price);
			BusinessAPI.setCurrentBank(bsname, 0);
			Integer dox = 0;
			Integer ban = 0;
			for (String s : BusinessAPI.getUpgrades(bsname)) {
				dox += UpgradeFile.getUpgradesFile().getInt("Upgrade." + s + ".Profit+");
				ban += UpgradeFile.getUpgradesFile().getInt("Upgrade." + s + ".Safe+");
			}
			BusinessAPI.setDoxod(bsname, (BusinessAPI.getDoxod(bsname) - dox));
			BusinessAPI.setMaxBank(bsname, (BusinessAPI.getMaxBank(bsname) - ban));
			BusinessAPI.setUpgrades(bsname, new ArrayList<String>());
			BusinessAPI.setOwner(bsname, "§aНа продаже");
			List<String> l1 = BusinessAPI.getEnabled();
			l1.remove(bsname);
			BusinessAPI.setEnabled(l1);
			List<String> l2 = BusinessAPI.getAllBs();
			l1.remove(bsname);
			BusinessAPI.setAllBs(l2);
			BusinessAPI.setLastOwner(bsname, p.getName());
			PlayerDataFile.setBuyedBs(p.getUniqueId(), (PlayerDataFile.getBuyedBs(p.getUniqueId()) - 1));
			List<String> l5 = PlayerDataFile.getBuyedListBs(p.getUniqueId());
			l5.remove(bsname);
			PlayerDataFile.setBuyedListBs(p.getUniqueId(), l5);
			String[] l = BusinessAPI.getHoloCord(bsname).split(";");
			Location loc = new Location(Bukkit.getWorld(l[0]), Double.parseDouble(l[1]), Double.parseDouble(l[2]),
					Double.parseDouble(l[3]));
			plugin.getHologram.get(bsname).delete();
			plugin.getHologram.remove(bsname);
			Hologram.createHologram(bsname, loc);
			p.closeInventory();
			p.sendMessage(msg.get("SellBs").replaceAll("%summa%", "" + Hologram.getFixedPrice(Integer
					.parseInt(Sell_GUI.bsdef.getItem(22).getItemMeta().getDisplayName().replaceAll("[^0-9]", "")))));
		} else {
			p.closeInventory();
			p.sendMessage("§e[BUSINESS] §aМинимальная сумма продажи §e" + Hologram.getFixedPrice((lasrprice+comis)) + " §a$. В эту сумму входит минимальная цена бизнеса в размере §e" + Hologram.getFixedPrice(lasrprice) + "§a $ и комиссия 10% в размере §e" + comis + "§a $");
		}
	}
}
