package me.darkphantom1337.businesssolid;

import org.bukkit.scheduler.BukkitRunnable;

import me.darkphantom1337.businesssolid.api.BusinessAPI;

@SuppressWarnings({ "static-access" })
public class BusinessCore {

	private static Main plugin;

	public BusinessCore(Main plugin) {
		this.plugin = plugin;
	}

	public static BukkitRunnable business_core;

	public static void startBusinessCore() {
		business_core = new BukkitRunnable() {

			@Override
			public void run() {
				for (String s : BusinessAPI.getEnabled()) {
					if (BusinessAPI.getMaxBank(s) >= (BusinessAPI.getCurrentBank(s) + BusinessAPI.getDoxod(s))) {
						Integer summa = BusinessAPI.getCurrentBank(s) + BusinessAPI.getDoxod(s);
						BusinessAPI.setCurrentBank(s, summa);
					} else {
						Integer ri = BusinessAPI.getMaxBank(s) - BusinessAPI.getCurrentBank(s);
						BusinessAPI.setCurrentBank(s, (BusinessAPI.getCurrentBank(s) + ri));
					}
				}
			}
		};
		business_core.runTaskTimerAsynchronously(plugin, 20 * 1800, 20 * 3600);
	}
}
