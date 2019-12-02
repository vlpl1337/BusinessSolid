package me.darkphantom1337.businesssolid.files;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.businesssolid.Main;

public class BusinessDataFile {

	/*
	 * Author: DarkPhantom1337 || Plugin -->> BusinessSolid
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public BusinessDataFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;
	public static List<String> list = Arrays.asList(new String[] {"§2Бизнес: §a%name%","§2Владелец: §a%owner%","§2Цена: §f%price% §a$",
		"§2Купить§f/§cПродать","§eДля §2покупки§f/§cпродажи §6ПКМ §eпо голограмме"});

	public void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "business-data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getDataFile() {
		return filecfg;
	}

	public static void saveDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getDataFile().set("BusinessSolid", "File: business-data.yml | Author: DarkPhantom1337");
		getDataFile().set("Business.HoloModel", list);
		getDataFile().set("Business.HoloLoc", new ArrayList<String>());
		getDataFile().set("Business.Enabled", new ArrayList<String>());
		getDataFile().set("Business.AllBs", new ArrayList<String>());
		getDataFile().set("Business.test.DisplayName", "§eМагаз");
		getDataFile().set("Business.test.Owner", "DarkPhantom1337");
		getDataFile().set("Business.test.Profit", 500);
		getDataFile().set("Business.test.Price", 50000);
		getDataFile().set("Business.test.MaxBank", 100000);
		getDataFile().set("Business.test.CurrentBank", 0);
		getDataFile().set("Business.test.HoloCord", "0;75;0");
		getDataFile().set("Business.test.Upgrade", true);
		getDataFile().set("Business.test.Enable", false);
		saveDataFile();
	}
	
	
	public static String getBsName(String bs) {
		return getDataFile().getString("Business."+bs+".DisplayName");
	}
	
	public static String getOwner(String bs) {
		return getDataFile().getString("Business."+bs+".Owner");
	}
	
	public static Integer getProfit(String bs) {
		return getDataFile().getInt("Business."+bs+".Profit");
	}
	
	public static Integer getPrice(String bs) {
		return getDataFile().getInt("Business."+bs+".Price");
	}
	
	public static Integer getMaxBank(String bs) {
		return getDataFile().getInt("Business."+bs+".MaxBank");
	}
	
	public static Integer getCurrentBank(String bs) {
		return getDataFile().getInt("Business."+bs+".CurrentBank");
	}
	
	public static String getHoloCord(String bs) {
		return getDataFile().getString("Business."+bs+".HoloCord");
	}
	
	public static Boolean getUpgrade(String bs) {
		return getDataFile().getBoolean("Business."+bs+".Upgrade");
	}

}
