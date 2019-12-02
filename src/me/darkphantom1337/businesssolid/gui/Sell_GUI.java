package me.darkphantom1337.businesssolid.gui;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;

public class Sell_GUI {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Sell_GUI(Main plugin) {
		this.plugin = plugin;
	}

	public static ItemStack summa_stack = new ItemStack(Material.GOLD_BLOCK, 1);
	public static ItemMeta summa_meta = summa_stack.getItemMeta();

	public static List<String> summ = Arrays.asList(new String[] { "§a+50", "§a+100", "§a+300", "§a+500", "§a+1000",
			"§a+3000", "§a+5000", "§a+10000", "§a+30000" });
	@SuppressWarnings("static-access")
	public static Inventory bsdef = Bukkit.createInventory(null, 54, plugin.sell);

	public static void open(Player p, String bsname) {
		String disname = BusinessDataFile.getDataFile().getString("Business." + bsname + ".DisplayName");
		String owner = BusinessDataFile.getDataFile().getString("Business." + bsname + ".Owner");
		Boolean upgrade = BusinessDataFile.getDataFile().getBoolean("Business." + bsname + ".Upgrade");
		Integer maxbank = BusinessDataFile.getDataFile().getInt("Business." + bsname + ".MaxBank");
		Integer profit = BusinessDataFile.getDataFile().getInt("Business." + bsname + ".Profit");
		Integer curbank = BusinessDataFile.getDataFile().getInt("Business." + bsname + ".CurrentBank");
		ItemStack upgr = new ItemStack(Material.STAINED_GLASS_PANE, 1);
		ItemStack book = new ItemStack(Material.BOOK, 1);
		ItemStack sell = new ItemStack(Material.STAINED_GLASS_PANE, 1);
		ItemMeta bometa = book.getItemMeta();
		ItemMeta upgrmeta = upgr.getItemMeta();
		ItemMeta sellmeta = sell.getItemMeta();
		int slot = 9;
		for (String s : summ) {
			upgrmeta.setDisplayName(s + " $ §7к цене продажи");
			upgrmeta.setLore(
					Arrays.asList(new String[] { "", "§7Прибавит к цене продажи " + s.replace("+", "") + " §a$" }));
			upgr.setItemMeta(upgrmeta);
			upgr.setDurability((short) 1);
			bsdef.setItem(slot, upgr);
			slot++;
		}
		bometa.setDisplayName("§eИнформация о бизнесе");
		bometa.setLore(Arrays.asList(new String[] { "", "§7Название: " + disname, "§7ID: §6" + bsname,
				"§7Владелец: §6" + owner, "§7Макс.Банк: §6" + Hologram.getFixedPrice(maxbank) + " §a$",
				"§7Текущий банк: §e" + Hologram.getFixedPrice(curbank) + " §a$",
				"§7Доход в час: §6" + Hologram.getFixedPrice(profit) + " §a$",
				"§7Улучшения: " + (upgrade != null ? "§aДоступны" : "§cНе доступны") }));
		book.setItemMeta(bometa);
		upgrmeta.setDisplayName("§aПродать бизнес");
		upgrmeta.setLore(Arrays
				.asList(new String[] { "§7Внимание отменить продажу будет нельзя!", "§7Все улучшения пропадут!" }));
		upgr.setDurability((short) 5);
		upgr.setItemMeta(upgrmeta);
		sellmeta.setDisplayName("§cОтмена продажи");
		sellmeta.setLore(Arrays.asList(new String[] { "§7Может это и к лучшему :-)" }));
		sell.setDurability((short) 14);
		book.setItemMeta(bometa);
		summa_meta.setDisplayName("§eЦена продажи безнеса: §a" + 0);
		summa_meta.setLore(Arrays.asList(new String[] { "§7Бизнес будет выставен на продажу за §a" + 0 + " §a$",
				"§7Нажмите §eЛКМ/ПКМ §7чтобы сбросить сумму к 0" }));
		summa_stack.setItemMeta(summa_meta);
		book.setItemMeta(bometa);
		upgr.setItemMeta(upgrmeta);
		sell.setItemMeta(sellmeta);
		bsdef.setItem(38, upgr);
		bsdef.setItem(22, summa_stack);
		bsdef.setItem(40, book);
		bsdef.setItem(42, sell);
		p.openInventory(bsdef);
	}

	public static String getTitle() {
		return bsdef.getTitle();
	}

}
