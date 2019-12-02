package me.darkphantom1337.businesssolid.gui_handlers;

import java.util.List;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.businesssolid.Main;
import me.darkphantom1337.businesssolid.api.BusinessAPI;
import me.darkphantom1337.businesssolid.files.UpgradeFile;
import me.darkphantom1337.businesssolid.gui.Upgrade_GUI;

public class UpgradeGuiHandler {

	private static Main plugin;

	@SuppressWarnings("static-access")
	public UpgradeGuiHandler(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings({ "static-access", "deprecation" })
	public static void processAction(Player p, ItemStack item, Integer slot) {
		Inventory clinv = Upgrade_GUI.bsdef;
		if (item != null && item.getItemMeta() != null) {
			String uid = clinv.getItem(slot).getItemMeta().getLore().get(5).replaceAll("§7UID: §a", "");
			String id = clinv.getItem(slot).getItemMeta().getLore().get(4).replaceAll("§7ID: §a", "");
			Integer price = UpgradeFile.getUpgradesFile().getInt("Upgrade." + uid + ".Price");
			if (!BusinessAPI.getUpgrades(id).contains(uid)) {
				if (plugin.econ.getBalance(p.getName()) >= price) {
					plugin.econ.withdrawPlayer(p.getName(), price);
					BusinessAPI.setDoxod(id, BusinessAPI.getDoxod(id)
							+ UpgradeFile.getUpgradesFile().getInt("Upgrade." + uid + ".Profit+"));
					BusinessAPI.setMaxBank(id, BusinessAPI.getMaxBank(id)
							+ UpgradeFile.getUpgradesFile().getInt("Upgrade." + uid + ".Safe+"));
					List<String> up = BusinessAPI.getUpgrades(id);
					up.add(uid);
					BusinessAPI.setUpgrades(id, up);
					p.closeInventory();
					p.sendMessage("§e[BUSINESS] §aВы купили улучшение: "
							+ UpgradeFile.getUpgradesFile().getString("Upgrade." + uid + ".Display")
							+ "\nТеперь ваш доход в час увеличен на: "
							+ UpgradeFile.getUpgradesFile().getInt("Upgrade." + uid + ".Profit+")
							+ "\nТеперь размер вашего банка увеличен на: "
							+ UpgradeFile.getUpgradesFile().getInt("Upgrade." + uid + ".Safe+"));
				} else {
					p.sendMessage("§e[BUSINESS] §cУ вас не хватает денег на счету!!!!");
				}
			} else {
				p.sendMessage("§e[BUSINESS] §cДанное улучшение уже куплено.");
			}
		}
	}

}
