package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;

public class SetUpgradeCmdHandler {

	public static Boolean args3(Player p, String bsname, Boolean value) {
		BusinessAPI.setUpgrade(bsname, value);
		p.sendMessage("§aВы успешно установили вомзможность апргейда для бизнеса " + bsname);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
