package me.darkphantom1337.businesssolid.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;

public class Info_GUI {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Info_GUI(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	public static Inventory info_gui = Bukkit.createInventory(null, 9, plugin.info);

	public static void open(Player p, String bsname) {
		String disname = BusinessDataFile.getDataFile().getString("Business." + bsname + ".DisplayName");
		String owner = BusinessDataFile.getDataFile().getString("Business." + bsname + ".Owner");
		Boolean upgrade = BusinessDataFile.getDataFile().getBoolean("Business." + bsname + ".Upgrade");
		Integer maxbank = BusinessDataFile.getDataFile().getInt("Business." + bsname + ".MaxBank");
		Integer profit = BusinessDataFile.getDataFile().getInt("Business." + bsname + ".Profit");
		Integer curbank = BusinessDataFile.getDataFile().getInt("Business." + bsname + ".CurrentBank");
		ItemStack bank = new ItemStack(Material.GOLD_BLOCK, 1), book = new ItemStack(Material.BOOK, 1),
				other = new ItemStack(Material.GOLD_INGOT, 1);
		ItemMeta bmeta = bank.getItemMeta(), bometa = book.getItemMeta(), ometa = other.getItemMeta();
		bmeta.setDisplayName("§e§lБанк " + "§f(§6" + Hologram.getFixedPrice(curbank) + "§f/§2" + Hologram.getFixedPrice(maxbank) + "§f)");
		bmeta.setLore(
				Arrays.asList(new String[] { " ", "§7Хранится: §6" + Hologram.getFixedPrice(curbank) + " §a$", "§7Максимум: §6" + Hologram.getFixedPrice(maxbank) + " §a$",
						"§7Свободно: §6" + Hologram.getFixedPrice((maxbank - curbank)) + " §a$", "§7Нажмите §6ЛКМ/ПКМ §7чтобы вывести деньги" }));
		bometa.setDisplayName("§e§lИнформация о бизнесе");
		bometa.setLore(Arrays.asList(new String[] { "", "§7Название: " + disname, "§7ID: §6" + bsname,
				"§7Владелец: §6" + owner, "§7Макс.Банк: §6" + Hologram.getFixedPrice(maxbank) + " §a$", "§7Доход в час: §6" + Hologram.getFixedPrice(profit) + " §a$",
				"§7Улучшения: " + (upgrade != null ? "§aДоступны" : "§cНе доступны") }));
		ometa.setDisplayName("§2§lУлучшения§f/§c§lПродажа");
		ometa.setLore(Arrays.asList(new String[] { "", "§7В данном меню вы можете купить апгейды",
				"§7или продать бизнес", "§7Нажмите §eЛКМ §7чтобы открыть меню" }));
		bank.setItemMeta(bmeta);
		book.setItemMeta(bometa);
		other.setItemMeta(ometa);
		info_gui.setItem(2, bank);
		info_gui.setItem(4, book);
		info_gui.setItem(6, other);
		p.openInventory(info_gui);
	}

	public static String getTitle() {
		return info_gui.getTitle();
	}

	public static Inventory getInventory() {
		return info_gui;
	}
}
