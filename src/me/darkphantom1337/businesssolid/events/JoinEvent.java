package me.darkphantom1337.businesssolid.events;

import java.util.ArrayList;
import java.util.UUID;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;

public class JoinEvent implements Listener {

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public JoinEvent(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onJoinPlayer(PlayerJoinEvent e)
			throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
		UUID id = e.getPlayer().getUniqueId();
		if (!PlayerDataFile.isSetStat(id)) {
			PlayerDataFile.setPlayerStat(id, PlayerDataFile.getAllowBs(id), 0, new ArrayList<String>());
		}
	}

}
