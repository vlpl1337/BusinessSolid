package me.darkphantom1337.businesssolid.files;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.businesssolid.Main;

public class UpgradeFile {

	/*
	 * Author: DarkPhantom1337 || Plugin -->> BusinessSolid
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public UpgradeFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;

	public void setupUpgradesFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "upgrades.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getUpgradesFile() {
		return filecfg;
	}

	public static void saveUpgradesFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadUpgradesFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getUpgradesFile().set("BusinessSolid", "File: upgrades.yml | Author: DarkPhantom1337");
		getUpgradesFile().set("Upgrades", Arrays.asList(new String[] {"Standart","Classic","High"}));
		getUpgradesFile().set("Upgrade.Standart.Display", "§eСтандартный");
		getUpgradesFile().set("Upgrade.Standart.Profit+", 400);
		getUpgradesFile().set("Upgrade.Standart.Safe+", 0);
		getUpgradesFile().set("Upgrade.Standart.Price", 500000);
		getUpgradesFile().set("Upgrade.Classic.Display", "§eКласический");
		getUpgradesFile().set("Upgrade.Classic.Profit+", 600);
		getUpgradesFile().set("Upgrade.Classic.Safe+", 10000);
		getUpgradesFile().set("Upgrade.Classic.Price", 1000000);
		getUpgradesFile().set("Upgrade.High.Display", "§eВысокий");
		getUpgradesFile().set("Upgrade.High.Profit+", 1000);
		getUpgradesFile().set("Upgrade.High.Safe+", 50000);
		getUpgradesFile().set("Upgrade.High.Price", 2000000);
		saveUpgradesFile();
	}

}
