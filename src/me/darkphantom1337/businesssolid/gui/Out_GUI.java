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
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.api.ItemAPI;

public class Out_GUI {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Out_GUI(Main plugin) {
		this.plugin = plugin;
	}

	public static ItemStack summa_stack = new ItemStack(Material.GOLD_BLOCK, 1);
	public static ItemMeta summa_meta = summa_stack.getItemMeta();

	public static List<String> summ = Arrays.asList(new String[] { "§a+50", "§a+100", "§a+300", "§a+500", "§a+1000",
			"§a+3000", "§a+5000", "§a+10000", "§a+30000" });
	@SuppressWarnings("static-access")
	public static Inventory out_gui = Bukkit.createInventory(null, 54, plugin.out);

	public static void open(Player p, String bsname) {
		String disname = BusinessAPI.getDisplayName(bsname), owner = BusinessAPI.getOwner(bsname);
		Boolean upgrade = BusinessAPI.isUpgrade(bsname);
		Integer maxbank = BusinessAPI.getMaxBank(bsname), profit = BusinessAPI.getDoxod(bsname),
				curbank = BusinessAPI.getCurrentBank(bsname), slot = 9;
		for (String s : summ) {
			out_gui.setItem(slot,
					ItemAPI.getStack(Material.STAINED_GLASS_PANE, s + " $ §7к сумме вывода",
							Arrays.asList(
									new String[] { "", "§7Прибавит к сумме вывода " + s.replace("+", "") + " §a$" }),
							true, (short) 1));
			slot++;
		}
		out_gui.setItem(22,
				ItemAPI.getStack(Material.GOLD_BLOCK, "§eСумма вывода: §e" + 0 + " §a$", Arrays.asList(new String[] {
						"§7Вы выведете с бизнеса §e" + 0 + " §a$", "§7Нажмите §eЛКМ/ПКМ §7чтобы сбросить сумму к 0" }),
						false, (short) 0));
		out_gui.setItem(38, ItemAPI.getStack(Material.STAINED_GLASS_PANE, "§aВывести деньги",
				Arrays.asList(new String[] { "§7Внимание отменить вывод будет нельзя!" }), true, (short) 5));
		out_gui.setItem(40, ItemAPI.getStack(Material.BOOK, "§eИнформация о бизнесе",
				Arrays.asList(new String[] { "", "§7Название: " + disname, "§7ID: §6" + bsname,
						"§7Владелец: §6" + owner, "§7Макс.Банк: §6" + Hologram.getFixedPrice(maxbank) + " §a$",
						"§7Текущий банк: §e" + Hologram.getFixedPrice(curbank) + " §a$",
						"§7Доход в час: §6" + Hologram.getFixedPrice(profit) + " §a$",
						"§7Улучшения: " + (upgrade != null ? "§aДоступны" : "§cНе доступны") }),
				false, (short) 0));
		out_gui.setItem(42, ItemAPI.getStack(Material.STAINED_GLASS_PANE, "§cОтмена вывода",
				Arrays.asList(new String[] { "§7Может это и к лучшему :-)" }), true, (short) 14));
		p.openInventory(out_gui);
	}

	public static String getTitle() {
		return out_gui.getTitle();
	}

	public static Inventory getInventory() {
		return out_gui;
	}

}
