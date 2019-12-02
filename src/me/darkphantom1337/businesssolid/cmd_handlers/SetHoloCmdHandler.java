package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;

public class SetHoloCmdHandler {

	public static Boolean args2(Player p, String bsname) {
		Location loc = p.getLocation();
		loc.setY(loc.getY() + 2);
		String holocord = loc.getWorld().getName() + ";" + loc.getX() + ";" + loc.getY() + ";" + loc.getZ();
		BusinessAPI.createALL(bsname, BusinessAPI.getDisplayName(bsname), holocord, BusinessAPI.getDoxod(bsname),
				BusinessAPI.getPrice(bsname), BusinessAPI.getMaxBank(bsname), BusinessAPI.isUpgrade(bsname));
		Hologram.createHologram(bsname, loc);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
