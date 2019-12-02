package me.darkphantom1337.businesssolid.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.files.UpgradeFile;

public class Upgrade_GUI {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Upgrade_GUI(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	public static Inventory bsdef = Bukkit.createInventory(null, 9, plugin.upg);

	public static void openUpgr(Player p, String bsname) {
		Integer counter = 1;
		for (String s : UpgradeFile.getUpgradesFile().getStringList("Upgrades")) {
			ItemStack book = new ItemStack(Material.STAINED_GLASS_PANE, 1);
			if (BusinessAPI.getUpgrades(bsname).contains(s)) {
				book.setDurability((short) 5);
			} else {
				book.setDurability((short) 15);
			}
			ItemMeta bometa = book.getItemMeta();
			bometa.setDisplayName(UpgradeFile.getUpgradesFile().getString("Upgrade." + s + ".Display"));
			bometa.setLore(Arrays.asList(new String[] { "",
					"§7Увеличивает доход в час на: §a"
							+ Hologram.getFixedPrice(UpgradeFile.getUpgradesFile().getInt("Upgrade." + s + ".Profit+")) + " $",
					"§7Увеличивает сейф на: §a" + Hologram.getFixedPrice(UpgradeFile.getUpgradesFile().getInt("Upgrade." + s + ".Safe+")) + " $",
					"§7Цена улучшения: §a" + Hologram.getFixedPrice(UpgradeFile.getUpgradesFile().getInt("Upgrade." + s + ".Price")) + " $",
					"§7ID: §a" + bsname, "§7UID: §a" + s, "§7Нажмите ПКМ для покупки" }));
			book.setItemMeta(bometa);
			bsdef.setItem(counter, book);
			counter++;
		}
		p.openInventory(bsdef);
	}

	public static String getTitle() {
		return bsdef.getTitle();
	}

}
