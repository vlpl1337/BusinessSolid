package me.darkphantom1337.businesssolid.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import me.darkphantom1337.businesssolid.Main;

public class CommEvent implements Listener {

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public CommEvent(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void closeSendInExam(PlayerCommandPreprocessEvent e) {
		if (e.getPlayer().hasMetadata("Holo-Creating")) {
			if (!e.getMessage().contains("/holograms") || !e.getMessage().contains("/touch")) {
				e.setCancelled(true);
			}
		}
	}

}
