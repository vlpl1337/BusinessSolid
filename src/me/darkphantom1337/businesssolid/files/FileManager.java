package me.darkphantom1337.businesssolid.files;

import me.darkphantom1337.businesssolid.Main;

public class FileManager {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public FileManager(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	public static void loadFiles() {
		plugin.bsdata = new BusinessDataFile(plugin);
		plugin.upgr = new UpgradeFile(plugin);
		plugin.pldata = new PlayerDataFile(plugin);
		plugin.msg = new MsgDataFile(plugin);
		plugin.bsdata.setupDataFile();
		plugin.upgr.setupUpgradesFile();
		plugin.pldata.setupPlayerDataFile();
		plugin.msg.setupMsgFile();
		if (plugin.upgr.getUpgradesFile().isSet("BusinessSolid"))
			plugin.upgr.saveUpgradesFile();
		else
			plugin.upgr.firstFill();
		if (plugin.bsdata.getDataFile().isSet("BusinessSolid"))
			plugin.bsdata.saveDataFile();
		else
			plugin.bsdata.firstFill();
		if (plugin.pldata.getPlayerDataFile().isSet("BusinessSolid"))
			plugin.pldata.savePlayerDataFile();
		else
			plugin.pldata.firstFill();
		if (plugin.msg.getMsgFile().isSet("BusinessSolid"))
			plugin.msg.saveMsgFile();
		else
			plugin.msg.firstFill();
	}

}
