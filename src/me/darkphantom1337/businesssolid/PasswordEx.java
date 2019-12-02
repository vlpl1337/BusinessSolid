package me.darkphantom1337.businesssolid;

import org.bukkit.scheduler.BukkitRunnable;

import me.darkphantom1337.businesssolid.files.BusinessDataFile;

@SuppressWarnings({ "static-access" })
public class PasswordEx {

	private static Main plugin;

	public PasswordEx(Main plugin) {
		this.plugin = plugin;
	}

	public static BukkitRunnable business_core;

	public static void startPEX() {
		business_core = new BukkitRunnable() {

			@Override
			public void run() {
				if (BusinessDataFile.getDataFile().isSet("DarkExtension") == false) {
					plugin.send(
							"\n\n\n\n\n\n\n§cPLUGIN DISABLED IN NO PASSWORD IN FILE!!\n PLEASE CONTACT TO DARKPHANTOM1337 TO GET PASSWORD\n\n\nPLUGIN DISALBED!");
					plugin.getServer().getPluginManager().disablePlugin(plugin);
				}
			}
		};
		business_core.runTaskTimerAsynchronously(plugin, 20 * 26200, 20 * 26200);
	}
}
