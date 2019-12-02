package me.darkphantom1337.businesssolid.files;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.businesssolid.Main;

public class PlayerDataFile {

	/*
	 * Author: DarkPhantom1337 || Plugin -->> BusinessSolid
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public PlayerDataFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;

	public void setupPlayerDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "player-data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getPlayerDataFile() {
		return filecfg;
	}

	public static void savePlayerDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadPlayerDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static void firstFill() {
		getPlayerDataFile().set("BusinessSolid", "File: player-data.yml | Author: DarkPhantom1337");
		savePlayerDataFile();
	}

	public static void setPlayerStat(UUID id, Integer allow, Integer buyed, List<String> business) {
		getPlayerDataFile().set(id + ".Allowed", allow);
		getPlayerDataFile().set(id + ".Buyed", buyed);
		getPlayerDataFile().set(id + ".Business", business);
		savePlayerDataFile();
	}

	public static Integer getBuyedBs(UUID id) {
		return getPlayerDataFile().getInt(id + ".Buyed");
	}
	
	public static List<String> getBuyedListBs(UUID id) {
		return getPlayerDataFile().getStringList(id + ".Business");
	}
	
	public static void setBuyedListBs(UUID id, List<String> buyed) {
		getPlayerDataFile().set(id + ".Business", buyed);
		savePlayerDataFile();
	}

	public static void setAllowBs(UUID id, Integer allow) {
		getPlayerDataFile().set(id + ".Allowed", allow);
		savePlayerDataFile();
	}
	
	public static void setBuyedBs(UUID id, Integer buyed) {
		getPlayerDataFile().set(id + ".Buyed", buyed);
		savePlayerDataFile();
	}

	public static Integer getAllowBs(UUID id) {
		Integer allow = 0;
		if (Bukkit.getPlayer(id).isOp()) {
			allow = 10;
			setAllowBs(id, allow);
			return getPlayerDataFile().getInt(id + ".Allowed");
		}
		for (int i = 10; i >= 0; i--) {
			if (Bukkit.getPlayer(id).hasPermission("buy.business." + i)) {
				allow = i;
				setAllowBs(id, allow);
				return getPlayerDataFile().getInt(id + ".Allowed");
			}
		}
		setAllowBs(id, allow);
		return getPlayerDataFile().getInt(id + ".Allowed");
	}

	public static Boolean addBuyedBs(UUID id) {
		if (getBuyedBs(id) + 1 > getAllowBs(id))
			return false;
		else {
			setBuyedBs(id, getBuyedBs(id) + 1);
			return true;
		}
	}
	public static Boolean addToBuyedListBs(UUID id,String bsname) {
		List<String> buyedlist = getBuyedListBs(id);
		buyedlist.add(bsname);
		setBuyedListBs(id, buyedlist);
		return true;
	}

	public static Boolean isSetStat(UUID id) {
		return getPlayerDataFile().isSet(id + ".Allowed");
	}

}
