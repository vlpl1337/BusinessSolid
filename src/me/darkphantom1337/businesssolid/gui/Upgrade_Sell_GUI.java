package me.darkphantom1337.businesssolid.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;

public class Upgrade_Sell_GUI {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Upgrade_Sell_GUI(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	public static Inventory bsdef = Bukkit.createInventory(null, 9, plugin.upsell);

	public static void open(Player p, String bsname) {
		bsdef.setMaxStackSize(13371);
		Boolean upgrade = BusinessDataFile.getDataFile().getBoolean("Business." + bsname + ".Upgrade");
		ItemStack upgr = new ItemStack(Material.STAINED_GLASS_PANE, 1);
		ItemMeta upgrmeta = upgr.getItemMeta();
		upgrmeta.setDisplayName("§e§lУлучшения");
		upgrmeta.setLore(Arrays.asList(
				new String[] { "§7ID: §6" + bsname, "§7Статус: " + (upgrade != null ? "§aДоступны" : "§cНе доступны"),
						"§7Нажмите §eЛКМ/ПКМ§7 чтобы перейти в меню" }));
		upgr.setDurability((short) 5);
		upgr.setItemMeta(upgrmeta);
		ItemStack sell = new ItemStack(Material.STAINED_GLASS_PANE, 1);
		ItemMeta sellmeta = sell.getItemMeta();
		sellmeta.setDisplayName("§c§lПродать бизнес");
		sell.setDurability((short) 14);
		sell.setItemMeta(sellmeta);
		bsdef.setItem(2, upgr);
		bsdef.setItem(6, sell);
		p.openInventory(bsdef);
	}

	public static String getTitle() {
		return bsdef.getTitle();
	}

}
