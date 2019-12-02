package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;

public class SetMaxBankCmdHandler {

	public static Boolean args3(Player p, String bsname, Integer maxbank) {
		BusinessAPI.setMaxBank(bsname, maxbank);
		p.sendMessage("§aВы успешно установили размер банка для бизнеса " + bsname);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
