package me.darkphantom1337.businesssolid.api;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.handler.TouchHandler;
import com.gmail.filoghost.holographicdisplays.api.line.TouchableLine;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.gui_handlers.HoloClickHandler;

public class Hologram {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public Hologram(Main plugin) {
		this.plugin = plugin;
	}

	public static void createHologram(String bsname, Location loc) {
		final com.gmail.filoghost.holographicdisplays.api.Hologram hologram = HologramsAPI.createHologram(plugin, loc);
		for (String s : BusinessDataFile.getDataFile().getStringList("Business.HoloModel")) {
			String line = s.replace("%name%", BusinessDataFile.getBsName(bsname))
					.replace("%owner%", BusinessDataFile.getOwner(bsname))
					.replace("%price%", "" + getFixedPrice(BusinessDataFile.getPrice(bsname)))
					.replace("%profit%", "" + BusinessDataFile.getProfit(bsname))
					.replace("%maxbank%", "" + BusinessDataFile.getMaxBank(bsname));
			TouchableLine linef = hologram.appendTextLine(line);
			linef.setTouchHandler(new TouchHandler() {
				@Override
				public void onTouch(Player player) {
					HoloClickHandler.ClickAction(player, bsname);
				}
			});

		}
		hologram.getVisibilityManager().setVisibleByDefault(true);
		if (!plugin.getHologram.containsKey(bsname)) {
			plugin.getHologram.put(bsname, hologram);
		}
	}

	public static String getFixedPrice(Integer price) {
		return NumberFormat.getInstance(new Locale(MsgDataFile.get("NumFormat"))).format(price);
	}

	public static void updateAllHologram() {
		List<String> bs = BusinessAPI.getAllBs();
		int counter = 0;
		for (String s : BusinessAPI.getHoloLoc()) {
			String[] l = s.split(";");
			Location loc = new Location(Bukkit.getWorld(l[0]), Double.parseDouble(l[1]), Double.parseDouble(l[2]),
					Double.parseDouble(l[3]));
			createHologram(bs.get(counter), loc);
			counter++;
		}
	}

}
