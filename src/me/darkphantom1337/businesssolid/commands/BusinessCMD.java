package me.darkphantom1337.businesssolid.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.cmd_handlers.CreateCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.InfoCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.SetDisNameCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.SetDoxodCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.SetHoloCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.SetMaxBankCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.SetPriceCmdHandler;
import me.darkphantom1337.businesssolid.cmd_handlers.SetUpgradeCmdHandler;
import me.darkphantom1337.businesssolid.files.BusinessDataFile;
import me.darkphantom1337.businesssolid.files.MsgDataFile;
import me.darkphantom1337.businesssolid.files.PlayerDataFile;
import me.darkphantom1337.businesssolid.files.UpgradeFile;

public class BusinessCMD implements CommandExecutor {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public BusinessCMD(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (sender instanceof Player == false) {
			sender.sendMessage("§cКоманды может выполнять только игрок!");
			return false;
		}
		Integer size = args.length;
		Player p = (Player) sender;
		if (args.length == 1)
			if (args[0].equalsIgnoreCase("info"))
				return InfoCmdHandler.args1(p);
		if (size == 2) {
			if (args[0].equalsIgnoreCase("info"))
				return InfoCmdHandler.args2(p, args[1]);
			if (args[0].equalsIgnoreCase("create") && p.hasPermission("bs.admin"))
				return CreateCmdHandler.args2(p, args[1]);
			if (args[0].equalsIgnoreCase("setholo") && p.hasPermission("bs.admin"))
				return SetHoloCmdHandler.args2(p, args[1]);
			if (args[0].equals("reload") && p.hasPermission("bs.admin")) {
				BusinessDataFile.reloadDataFile();
				MsgDataFile.reloadMsgFile();
				PlayerDataFile.reloadPlayerDataFile();
				UpgradeFile.reloadUpgradesFile();
				plugin.updateNames();
				p.sendMessage("§e[BUSINESS] §aВсе файлы были перезагружены!");
				return true;
			}
		}
		if (size == 3) {
			if (args[0].equalsIgnoreCase("setdisplayname") && p.hasPermission("bs.admin"))
				return SetDisNameCmdHandler.args3(p, args[1], args[2]);
			if (args[0].equalsIgnoreCase("setdoxod") && p.hasPermission("bs.admin"))
				return SetDoxodCmdHandler.args3(p, args[1], Integer.parseInt(args[2]));
			if (args[0].equalsIgnoreCase("setmaxbank") && p.hasPermission("bs.admin"))
				return SetMaxBankCmdHandler.args3(p, args[1], Integer.parseInt(args[2]));
			if (args[0].equalsIgnoreCase("setprice") && p.hasPermission("bs.admin"))
				return SetPriceCmdHandler.args3(p, args[1], Integer.parseInt(args[2]));
			if (args[0].equalsIgnoreCase("setupgrade") && p.hasPermission("bs.admin"))
				return SetUpgradeCmdHandler.args3(p, args[1], Boolean.parseBoolean(args[2]));
		}
		if (args.length == 7) {
			if (args[0].equalsIgnoreCase("create") && p.hasPermission("bs.admin"))
				return CreateCmdHandler.args7(p, args);
		}
		p.sendMessage("§cТакой команды не существует!");
		return false;
	}

}
