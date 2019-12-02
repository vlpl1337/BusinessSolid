package me.darkphantom1337.businesssolid.api;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;

public class BusinessAPI {

	@SuppressWarnings("unused")
	private Main plugin;

	public BusinessAPI(Main plugin) {
		this.plugin = plugin;
	}

	/**
	 * Author: DarkPhantom1337
	 */

	private static String noinstall = "Not-Installed";

	public static void create(String bsname) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".DisplayName", noinstall);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Owner", "§aНа продаже");
		BusinessDataFile.getDataFile().set("Business." + bsname + ".LastOwner", "LastOwnerNULL");
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Profit", 0);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Price", 0);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".MaxBank", 0);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".CurrentBank", 0);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".HoloCord", noinstall);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Upgrade", false);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Upgrades", new ArrayList<String>());
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Enable", false);
		BusinessDataFile.saveDataFile();
	}

	public static void createALL(String bsname, String displayname, String holocord, Integer doxod, Integer price,
			Integer maxbank, Boolean upgrade) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".DisplayName", displayname.replaceAll("&", "§"));
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Owner", "§aНа продаже");
		BusinessDataFile.getDataFile().set("Business." + bsname + ".LastOwner", "LastOwnerNULL");
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Profit", doxod);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Price", price);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".MaxBank", maxbank);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".HoloCord", holocord);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Upgrade", upgrade);
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Upgrades", new ArrayList<String>());
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Enable", true);
		List<String> s = getHoloLoc();
		s.add(holocord);
		setHoloLoc(s);
		List<String> s1 = getAllBs();
		s1.add(bsname);
		setAllBs(s1);
		BusinessDataFile.saveDataFile();
	}

	public static void setDisplayName(String bsname, String displayname) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".DisplayName", displayname);
		BusinessDataFile.saveDataFile();
	}

	public static void setOwner(String bsname, String owner) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Owner", owner);
		BusinessDataFile.saveDataFile();
	}

	public static void setDoxod(String bsname, Integer doxod) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Profit", doxod);
		BusinessDataFile.saveDataFile();
	}

	public static void setPrice(String bsname, Integer price) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Price", price);
		BusinessDataFile.saveDataFile();
	}

	public static void setMaxBank(String bsname, Integer maxbank) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".MaxBank", maxbank);
		BusinessDataFile.saveDataFile();
	}

	public static void setCurrentBank(String bsname, Integer currentbank) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".CurrentBank", currentbank);
		BusinessDataFile.saveDataFile();
	}

	public static void setHoloCord(String bsname, String holocord) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".HoloCord", holocord);
		BusinessDataFile.saveDataFile();
	}

	public static void setUpgrade(String bsname, Boolean value) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Upgrade", value);
		BusinessDataFile.saveDataFile();
	}

	public static void setUpgrades(String bsname, List<String> list) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Upgrades", list);
		BusinessDataFile.saveDataFile();
	}

	public static void setEnabled(List<String> list) {
		BusinessDataFile.getDataFile().set("Business." + ".Enabled", list);
		BusinessDataFile.saveDataFile();
	}

	public static void setAllBs(List<String> list) {
		BusinessDataFile.getDataFile().set("Business." + ".AllBs", list);
		BusinessDataFile.saveDataFile();
	}

	public static void setHoloLoc(List<String> list) {
		BusinessDataFile.getDataFile().set("Business.HoloLoc", list);
		BusinessDataFile.saveDataFile();
	}

	public static void setEnable(String bsname, Boolean value) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".Enable", value);
		BusinessDataFile.saveDataFile();
	}

	public static String getDisplayName(String bsname) {
		return BusinessDataFile.getDataFile().getString("Business." + bsname + ".DisplayName");
	}

	public static String getOwner(String bsname) {
		return BusinessDataFile.getDataFile().getString("Business." + bsname + ".Owner");
	}

	public static Integer getDoxod(String bsname) {
		return BusinessDataFile.getDataFile().getInt("Business." + bsname + ".Profit");
	}

	public static Integer getPrice(String bsname) {
		return BusinessDataFile.getDataFile().getInt("Business." + bsname + ".Price");
	}

	public static Integer getMaxBank(String bsname) {
		return BusinessDataFile.getDataFile().getInt("Business." + bsname + ".MaxBank");
	}

	public static Integer getCurrentBank(String bsname) {
		return BusinessDataFile.getDataFile().getInt("Business." + bsname + ".CurrentBank");
	}

	public static String getHoloCord(String bsname) {
		return BusinessDataFile.getDataFile().getString("Business." + bsname + ".HoloCord");
	}
	
	public static String getLastOwner(String bsname) {
		return BusinessDataFile.getDataFile().getString("Business." + bsname + ".LastOwner");
	}
	
	public static void setLastOwner(String bsname, String lastowner) {
		BusinessDataFile.getDataFile().set("Business." + bsname + ".LastOwner",lastowner);
		BusinessDataFile.saveDataFile();
	}

	public static Boolean isUpgrade(String bsname) {
		return BusinessDataFile.getDataFile().getBoolean("Business." + bsname + ".Upgrade");
	}

	public static List<String> getUpgrades(String bsname) {
		return BusinessDataFile.getDataFile().getStringList("Business." + bsname + ".Upgrades");
	}

	public static List<String> getHoloLoc() {
		return BusinessDataFile.getDataFile().getStringList("Business.HoloLoc");
	}

	public static List<String> getEnabled() {
		return BusinessDataFile.getDataFile().getStringList("Business." + ".Enabled");
	}

	public static List<String> getAllBs() {
		return BusinessDataFile.getDataFile().getStringList("Business." + ".AllBs");
	}

	public static Boolean isEnable(String bsname) {
		return BusinessDataFile.getDataFile().getBoolean("Business." + bsname + ".Enable");
	}
	public static Boolean isSet(String bsname) {
		return BusinessDataFile.getDataFile().isSet("Business." + bsname + ".Enable");
	}

	public static Integer[] getIntMas(String bsname) {
		return new Integer[] { getDoxod(bsname), getMaxBank(bsname), getPrice(bsname) };
	}

	public static void sendInfo(String bsname, Player p) {
		p.sendMessage("\n§e---------------{Характеристики бизнеса " + bsname + "}---------------"
				+ "\n§aОтображаемое имя: §7" + getDisplayName(bsname) + "\n§aДоход: §7" + getDoxod(bsname)
				+ "\n§aМакс.Банк: §7" + getMaxBank(bsname) + "\n§aВозможность апгрейда: §7" + isUpgrade(bsname)
				+ "\n§aЦена: §7" + getPrice(bsname) + "\n§aВключён: §7" + isEnable(bsname)
				+ "\n§e---------------Характеристики бизнеса " + bsname + "---------------");
	}
}
