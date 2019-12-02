package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;

public class SetPriceCmdHandler {

	public static Boolean args3(Player p, String bsname, Integer price) {
		BusinessAPI.setPrice(bsname, price);
		p.sendMessage("§aВы успешно установили цену для бизнеса " + bsname);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
