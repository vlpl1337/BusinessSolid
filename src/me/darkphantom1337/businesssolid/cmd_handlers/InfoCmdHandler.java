package me.darkphantom1337.businesssolid.cmd_handlers;

import java.util.List;
import java.util.UUID;

import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;
import me.darkphantom1337.businesssolid.gui.Info_GUI;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;

public class InfoCmdHandler {

	public static Boolean args1(Player p) {
		UUID id = p.getUniqueId();
		Integer buyed = PlayerDataFile.getBuyedBs(id);
		List<String> bs = PlayerDataFile.getBuyedListBs(id);
		if (buyed == 0) {
			p.sendMessage("§e[Business] §cУ вас нет купленных бизнесов!!!");
			return false;
		}
		if (buyed == 1) {
			String bsname = bs.get(0);
			Info_GUI.open(p, bsname);
			p.sendMessage("§e[Business] §aВы открыли информацию о бизнесе: " + BusinessAPI.getDisplayName(bsname));
			return true;
		}
		if (buyed >= 2) {
			p.sendMessage("§e[Business] §aВыберите бизнес (ЛКМ по нему):");
			for (String s : bs) {
				TextComponent message = new TextComponent(
						"§7--->> §aИмя: " + BusinessAPI.getDisplayName(s) + " §aID: §6" + s);
				message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/bs info " + s));
				message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
						new ComponentBuilder("§7Нажми чтобы открыть информацию про этот бизнес").create()));
				p.spigot().sendMessage(message);
			}
			return true;
		}
		return true;
	}
	
	public static Boolean args2(Player p, String bsname) {
		if (BusinessAPI.isSet(bsname)) {
			if (BusinessAPI.getOwner(bsname).equals(p.getName())) {
				Info_GUI.open(p, bsname);
				p.sendMessage("§e[Business] §aВы открыли информацию о бизнесе: "
						+ BusinessAPI.getDisplayName(bsname));
				return true;
			} else {
				p.sendMessage("§e[Business] §cВы не являетесь владельцем этого бизнеса!");
				return false;
			}
		} else {
			p.sendMessage("§e[Business] §cТакого бизнеса не существует!");
			return false;
		}
	}

}
