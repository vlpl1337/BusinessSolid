package me.darkphantom1337.businesssolid.cmd_handlers;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.api.Hologram;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;

public class CreateCmdHandler {

	public static Boolean args2(Player p, String bsname) {
		if (BusinessAPI.isSet(bsname) == false) {
			BusinessAPI.create(bsname);
			p.sendMessage("§aВы создали бизнес " + bsname + ". Вам осталось заполнить информацию о нём:");
			TextComponent message = new TextComponent(
					"§7- /bs setdisplayname " + bsname + " <displayname> §f- установит отображаемое имя бизнеса");
			message.setClickEvent(
					new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bs setdisplayname " + bsname + " DisplayName"));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs setdisplayname").create()));
			p.spigot().sendMessage(message);
			message = new TextComponent("§7- /bs setdoxod " + bsname + " <doxod> §f- установит доход бизнеса");
			message.setClickEvent(
					new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bs setdoxod " + bsname + " doxod"));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs setdoxod").create()));
			p.spigot().sendMessage(message);
			message = new TextComponent("§7- /bs setmaxbank " + bsname + " <maxank> §f- установит банк бизнеса ");
			message.setClickEvent(
					new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bs setmaxbank " + bsname + " bank"));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs setmaxbank").create()));
			p.spigot().sendMessage(message);
			message = new TextComponent(
					"§7- /bs setupgrade " + bsname + " <value> §f- установит возможность апгрейда бизнеса");
			message.setClickEvent(
					new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bs setupgrade " + bsname + " true/false"));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs setupgrade").create()));
			p.spigot().sendMessage(message);
			message = new TextComponent("§7- /bs setprice " + bsname + " <price> §f- установит цену бизнеса");
			message.setClickEvent(
					new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bs setprice " + bsname + " price"));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs setprice").create()));
			p.spigot().sendMessage(message);
			message = new TextComponent("§7- /bs setholo " + bsname + " §f- установит голограмму на вашем месте");
			message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bs setholo " + bsname));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs setholo").create()));
			p.spigot().sendMessage(message);
			message = new TextComponent(
					"§7- /bs create " + bsname + " <dispname> <doxod> <bank> <upgrade> <price> §f- установит бизнес"
							+ " на вашем месте со всеми его характеристиками");
			message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,
					"/bs create " + bsname + " <dispname> <doxod> <bank> <upgrade> <price>"));
			message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
					new ComponentBuilder("§7Нажми чтобы подставить команду /bs create").create()));
			p.spigot().sendMessage(message);
			return true;
		} else {
			p.sendMessage("§e[Business] §cТакой бизнес уже существует!!!");
			return false;
		}
	}
	public static Boolean args7(Player p, String[] args) {
		String bsname = args[1], dispname = args[2].replaceAll("_", " ");
		Integer doxod = Integer.parseInt(args[3]), price = Integer.parseInt(args[6]),
				maxbank = Integer.parseInt(args[4]);
		Boolean value = Boolean.parseBoolean(args[5]);
		Location loc = p.getLocation();
		loc.setY(loc.getY() + 2);
		String holocord = loc.getWorld().getName() + ";" + loc.getX() + ";" + loc.getY() + ";" + loc.getZ();
		BusinessAPI.createALL(bsname, dispname, holocord, doxod, price, maxbank, value);
		Hologram.createHologram(bsname, loc);
		BusinessAPI.sendInfo(bsname, p);
		return true;
	}

}
