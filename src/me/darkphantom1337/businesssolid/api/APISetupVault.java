package me.darkphantom1337.businesssolid.api;

import org.bukkit.plugin.RegisteredServiceProvider;

import me.darkphantom1337.businesssolid.Main;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.permission.Permission;

public class APISetupVault {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public APISetupVault(Main plugin) {
		this.plugin = plugin;
	}

	public static void setup() {
		try {
			setupPermissions();
			setupEconomy();
		} catch (Exception e) {
			plugin.getLogger().severe(" Не удалось выполнить подключение к VAULT!");
		}
	}

	@SuppressWarnings("static-access")
	private static boolean setupPermissions() {
		RegisteredServiceProvider<Permission> rsp = plugin.getServer().getServicesManager()
				.getRegistration(Permission.class);
		plugin.perms = rsp.getProvider();
		return plugin.perms != null;
	}

	@SuppressWarnings("static-access")
	private static boolean setupEconomy() {
		if (plugin.getServer().getPluginManager().getPlugin("Vault") == null) {
			return false;
		}
		RegisteredServiceProvider<Economy> rsp = plugin.getServer().getServicesManager().getRegistration(Economy.class);
		if (rsp == null) {
			return false;
		}
		plugin.econ = rsp.getProvider();
		return plugin.econ != null;
	}

}
