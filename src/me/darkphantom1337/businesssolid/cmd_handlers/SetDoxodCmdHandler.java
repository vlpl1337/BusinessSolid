package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;

public class SetDoxodCmdHandler {

	public static Boolean args3(Player p, String bsname, Integer doxod) {
		BusinessAPI.setDoxod(bsname, doxod);
		p.sendMessage("§aВы успешно установили доход для бизнеса " + bsname);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
