package me.darkphantom1337.businesssolid.files;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.businesssolid.Main;

public class MsgDataFile {

	/*
	 * Author: DarkPhantom1337 || Plugin -->> BusinessSolid
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public MsgDataFile(Main plugin) {
		this.plugin = plugin;
	}

	public static FileConfiguration filecfg;
	public static File file;

	public void setupMsgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "messages.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getMsgFile() {
		return filecfg;
	}

	public static void saveMsgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadMsgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static void firstFill() {
		getMsgFile().set("BusinessSolid", "File: messages.yml | Author: DarkPhantom1337");
		getMsgFile().set("Succes-Buy", "§e[BUSINESS] §aВы успешно купили бизнес %bsname%\n§aИспользуйте /bs info для просмотра подробной информации");
		getMsgFile().set("No-Money", "§e[BUSINESS] §cУ вас на счету не хватает денег для покупки данного бизнеса!");
		getMsgFile().set("Already-Buyed", "§e[BUSINESS] §cДанный бизнес был куплен! Вы не успели!!!");
		getMsgFile().set("LastOwn-Buyed", "§e[BUSINESS] §aБизнес [§6" + "%dispname%§7]"
										+ "§a был куплен. Вам на счёт было зачислено §6" + "%price%" + "$");
		getMsgFile().set("SellBs", "§e[BUSINESS] §aВы выставили свой бизнес на продажу! Когда бизнес купят, сумма придёт на ваш счёт."
				+ "Деньги со счета бизнеса в размере §e%summa% §a$ были возвращены на ваш счёт! §aВсе апгрейды были очищены!");
		getMsgFile().set("No-Perm", "§e[BUSINESS] §cУ вас нет права для покупки этого бизнеса!");
		getMsgFile().set("Limit", "§e[BUSINESS] §cВы достигли лимита купленных бизнесов.");
		getMsgFile().set("Money-Out", "§e[BUSINESS] §aВы вывели деньги с бизнеса [" + "%bsname%" + "].\nСумма вывода составила: " + "%allsumma%"
				+ "\nОстаток на счету бизнеса: " + "%ostatok%");
		getMsgFile().set("Money-Out-M", "§e[BUSINESS] §aНа счету бизнеса [" + "%bsname%" + "] не хватило денег.\nСумма вывода составила: " + "%allsumma%"
				+ "\nОстаток на счету бизнеса: " + "%ostatok%");
		getMsgFile().set("NumFormat", "de");
		getMsgFile().set("Buy", "§8             Покупка бизнеса");
		getMsgFile().set("Sell", "§8§l          Продажа бизнеса");
		getMsgFile().set("Out", "§8               Вывод денег");
		getMsgFile().set("Info", "§8               Мой бизнес");
		getMsgFile().set("Upgr", "§2§l             Улучшения");
		getMsgFile().set("UpgrSell", "§2§l        Улучшения§f/§c§lПродажа");
		saveMsgFile();
	}
	

	public static String get(String path) {
		return getMsgFile().getString(path);
	}

}
