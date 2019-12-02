package me.darkphantom1337.businesssolid.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.api.ItemAPI;

public class Buy_GUI {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Buy_GUI(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	public static Inventory buy_gui = Bukkit.createInventory(null, 9, plugin.buy);

	@SuppressWarnings({ "static-access", "deprecation" })
	public static void open(Player p, String bsname) {
		// ----------------------------------------------- [Данные]
		String disname = BusinessAPI.getDisplayName(bsname);
		Boolean upgrade = BusinessAPI.isUpgrade(bsname);
		Integer[] dmp = BusinessAPI.getIntMas(bsname);
		// ----------------------------------------------- [Информация о бизнесе]
		buy_gui.setItem(4,
				ItemAPI.getStack(Material.BOOK, "§eИнформация о бизнесе",
						Arrays.asList(new String[] { "", "§7Название: " + disname, "§7ID: §6" + bsname,
								"§7Размер банка: §6" + Hologram.getFixedPrice(dmp[1]) + " §a$", "§7Доход в час: §6" + Hologram.getFixedPrice(dmp[0]) + " §a$",
								"§7Улучшения: " + (upgrade != null ? "§6Доступны" : "§6Не доступны"),
								"§7Предыдущий владелец: §6" + getLO(bsname),
								"§7Цена: §6" + Hologram.getFixedPrice(dmp[2]) + " §a$ " + getDos(p, dmp[2]) }),
						false, (short) 0));
		// ----------------------------------------------- [Купить бизнес]
		buy_gui.setItem(2, ItemAPI.getStack(Material.STAINED_GLASS_PANE, "§a§lКупить бизнес",
				Arrays.asList(new String[] { "", "§c§lВнимание!", "§7У вас на балансе должно быть",
						"§7минимум §6" + dmp[2] + " §a$", "§7Ваш баланс: §6" + (int)plugin.econ.getBalance(p.getName()) + " §a$",
						"§7Покупку нельзя будеть отменить!" }),
				true, (short) 5));
		// ----------------------------------------------- [Отмена покупки]
		buy_gui.setItem(6, ItemAPI.getStack(Material.STAINED_GLASS_PANE, "§c§lОтмена покупки",
				Arrays.asList(new String[] { "", "§7Вы уверены ?","§7Данный бизнес может купить","§7кто-то другой"}), true, (short) 14));
		// -----------------------------------------------[Открыть buy_gui]
		p.openInventory(buy_gui);
	}

	@SuppressWarnings({ "deprecation", "static-access" })
	public static String getDos(Player p, Integer price) {
		return plugin.econ.getBalance(p.getName()) >= price ? "§a✔" : "§c✖";
	}

	public static String getLO(String bsname) {
		return BusinessAPI.getLastOwner(bsname).equals("LastOwnerNULL") ? "Нету" : BusinessAPI.getLastOwner(bsname);
	}
	

	public static String getTitle() {
		return buy_gui.getTitle();
	}
}