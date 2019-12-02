package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;

public class SetDisNameCmdHandler {

	public static Boolean args3(Player p, String bsname, String dispname) {
		BusinessAPI.setDisplayName(bsname, dispname.replaceAll("&", "§").replaceAll("_", " "));
		p.sendMessage("§aВы успешно установили отображаемое имя для бизнеса " + bsname);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
