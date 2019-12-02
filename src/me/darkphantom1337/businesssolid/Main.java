package me.darkphantom1337.businesssolid;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.Bukkit;

import org.bukkit.plugin.java.JavaPlugin;

import me.darkphantom1337.businesssolid.api.APISetupVault;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import me.darkphantom1337.businesssolid.api.ItemAPI;
import me.darkphantom1337.businesssolid.commands.BusinessCMD;
import me.darkphantom1337.businesssolid.events.ClickEvent;
import me.darkphantom1337.businesssolid.events.CommEvent;
import me.darkphantom1337.businesssolid.events.JoinEvent;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;
import me.darkphantom1337.businesssolid.files.FileManager;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;
import me.darkphantom1337.businesssolid.files.UpgradeFile;
import me.darkphantom1337.businesssolid.gui.Buy_GUI;
import me.darkphantom1337.businesssolid.gui.Info_GUI;
import me.darkphantom1337.businesssolid.gui.Out_GUI;
import me.darkphantom1337.businesssolid.gui.Sell_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_GUI;
import me.darkphantom1337.businesssolid.gui.Upgrade_Sell_GUI;
import me.darkphantom1337.businesssolid.gui_handlers.BuyGuiHandler;
import me.darkphantom1337.businesssolid.gui_handlers.HoloClickHandler;
import me.darkphantom1337.businesssolid.gui_handlers.OutMoneyHandler;
import me.darkphantom1337.businesssolid.gui_handlers.SellGuiHandler;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.permission.Permission;

public class Main extends JavaPlugin {

	public static BusinessDataFile bsdata;
	public static UpgradeFile upgr;
	public static PlayerDataFile pldata;
	public static MsgDataFile msg;
	public static Permission perms = null;
	public static Economy econ = null;
	public static String buy = "", sell = "", info = "", out = "", upg = "", upsell = "";

	public Map<String, com.gmail.filoghost.holographicdisplays.api.Hologram> getHologram = new HashMap<String, com.gmail.filoghost.holographicdisplays.api.Hologram>();

	@SuppressWarnings("static-access")
	public static void updateNames() {
		buy = msg.get("Buy");
		sell = msg.get("Sell");
		info = msg.get("Info");
		out = msg.get("Out");
		upg = msg.get("Upgr");
		upsell = msg.get("UpgrSell");
	}

	public void onEnable() {
		new APISetupVault(this);
		APISetupVault.setup();
		new FileManager(this);
		FileManager.loadFiles();
		getCommand("bs").setExecutor(new BusinessCMD(this));
		new Hologram(this);
		Hologram.updateAllHologram();
		updateNames();
		new Buy_GUI(this);
		new Info_GUI(this);
		new Sell_GUI(this);
		new Out_GUI(this);
		new Upgrade_GUI(this);
		new Upgrade_Sell_GUI(this);
		new BuyGuiHandler(this);
		new SellGuiHandler(this);
		new OutMoneyHandler(this);
		new HoloClickHandler(this);

		new ItemAPI();
		new BusinessAPI(this);
		Bukkit.getPluginManager().registerEvents(new ClickEvent(this), this);
		Bukkit.getPluginManager().registerEvents(new CommEvent(this), this);
		Bukkit.getPluginManager().registerEvents(new JoinEvent(this), this);
		new BusinessCore(this);
		//new PasswordEx(this);
		//PasswordEx.startPEX();
		BusinessCore.startBusinessCore();
		send("\n\n\n&aПлагин &eBusinessSolid  &aуспешно включён!&e(v.1.0.0)\n         --> &eby DarkPhantom1337\n\n");
	}

	public void onDisable() {
		send("\n\n\n&cПлагин &eBusinessSolid  &cуспешно выключен!&e(v.1.0.0)\n         --> &eby DarkPhantom1337\n\n");
	}

	public static void send(String s) {
		Bukkit.getServer().getConsoleSender().sendMessage(s.replace("&", "§"));
	}

}
