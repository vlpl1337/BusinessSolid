package me.darkphantom1337.businesssolid.gui_handlers;

import java.util.Arrays;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.gui.Info_GUI;
import me.darkphantom1337.businesssolid.gui.Out_GUI;

public class OutMoneyHandler {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public OutMoneyHandler(Main plugin) {
		this.plugin = plugin;
	}

	public static void processAction(Player p, ItemStack item) {
		Inventory clinv = Out_GUI.getInventory();
		if (item != null && item.getItemMeta() != null) {
			if (item.getItemMeta().getDisplayName().contains("$"))
				sellactionForSumm(item, clinv);
			if (item.getItemMeta().getDisplayName().equals(clinv.getItem(22).getItemMeta().getDisplayName()))
				sellactionForReset(clinv);
			if (item.getItemMeta().getDisplayName().equals("§aВывести деньги"))
				sellactionForSELL(p, clinv);
			if (item.getItemMeta().getDisplayName().equals("§cОтмена вывода"))
				Info_GUI.open(p, clinv.getItem(40).getItemMeta().getLore().get(2).replaceAll("§7ID: §6", ""));
		}
	}

	public static void sellactionForSumm(ItemStack item, Inventory clinv) {
		ItemMeta imeta = item.getItemMeta();
		String name = imeta.getDisplayName();
		Integer summa = Integer.parseInt(name.replaceAll("§7", " ").replaceAll("[^0-9]", ""));
		Integer allsumma = Integer.parseInt(clinv.getItem(22).getItemMeta().getDisplayName().replaceAll("[^0-9]", ""));
		Out_GUI.summa_meta.setDisplayName("§eСумма вывода: §a" + (allsumma + summa) + "$");
		Out_GUI.summa_meta.setLore(Arrays.asList(new String[] { "§7Сумма вывода §a" + (allsumma + summa) + "§7$",
				"§7Нажмите §eЛКМ/ПКМ §7чтобы сбросить сумму к 0" }));
		Out_GUI.summa_stack.setItemMeta(Out_GUI.summa_meta);
		clinv.setItem(22, Out_GUI.summa_stack);
	}

	public static void sellactionForReset(Inventory clinv) {
		Out_GUI.summa_meta.setDisplayName("§eСумма вывода: §a" + 0 + "$");
		Out_GUI.summa_meta.setLore(Arrays.asList(
				new String[] { "§7Сумма вывода §a" + 0 + "§7$", "§7Нажмите §eЛКМ/ПКМ §7чтобы сбросить сумму к 0" }));
		Out_GUI.summa_stack.setItemMeta(Out_GUI.summa_meta);
		clinv.setItem(22, Out_GUI.summa_stack);
	}

	@SuppressWarnings({ "deprecation", "static-access" })
	public static void sellactionForSELL(Player p, Inventory clinv) {
		String bsname = clinv.getItem(40).getItemMeta().getLore().get(2).replaceAll("§7ID: §6", "");
		Integer allsumma = Integer.parseInt(clinv.getItem(22).getItemMeta().getDisplayName().replaceAll("[^0-9]", ""));
		Integer cursumma = BusinessAPI.getCurrentBank(bsname);
		if (allsumma <= cursumma) {
			BusinessAPI.setCurrentBank(bsname, cursumma - allsumma);
			plugin.econ.depositPlayer(p.getName(), allsumma);
			p.sendMessage(MsgDataFile.get("Money-Out").replaceAll("%bsname%", bsname).replaceAll("%allsumma%", ""+allsumma)
					.replaceAll("%ostatok%", ""+(allsumma-cursumma)));
			p.closeInventory();
		} else {
			if (allsumma > cursumma) {
				BusinessAPI.setCurrentBank(bsname, 0);
				plugin.econ.depositPlayer(p.getName(), cursumma);
				p.sendMessage(MsgDataFile.get("Money-Out-M").replaceAll("%bsname%", bsname).replaceAll("%allsumma%", ""+allsumma)
						.replaceAll("%ostatok%", ""+(allsumma-cursumma)));
				p.closeInventory();
			}
		}
	}
}
