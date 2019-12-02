package me.darkphantom1337.businesssolid.gui_handlers;

import java.util.UUID;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;
import me.darkphantom1337.businesssolid.gui.Buy_GUI;
import me.darkphantom1337.businesssolid.gui.Info_GUI;

public class HoloClickHandler {

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public HoloClickHandler(Main plugin) {
		this.plugin = plugin;
	}

	public static void ClickAction(Player p, String bsname) {
		UUID id = p.getUniqueId();
		if (BusinessAPI.getOwner(bsname).equals(p.getName())) {
			Info_GUI.open(p, bsname);
		} else {
			if (BusinessAPI.getOwner(bsname).equals("§aНа продаже")) {
				Integer allow = PlayerDataFile.getAllowBs(id);
				Integer buyed = PlayerDataFile.getBuyedBs(id);
				if (allow == 0) {
					p.sendMessage(MsgDataFile.get("No-Perm"));
					return;
				} else {
					if (allow == buyed || buyed > allow) {
						p.sendMessage(MsgDataFile.get("Limit"));
						return;
					} else {
						Buy_GUI.open(p, bsname);
						return;
					}
				}
			}
		}

	}
}
