package me.darkphantom1337.businesssolid.api;

import java.util.List;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemAPI {

	public static ItemStack getStack(Material material, String displayname, List<String> lore, Boolean setdur,
			short durability) {
		ItemStack stack = new ItemStack(material,1);
		ItemMeta meta = stack.getItemMeta();
		meta.setDisplayName(displayname);
		meta.setLore(lore);
		if (setdur)
			stack.setDurability(durability);
		stack.setItemMeta(meta);
		return stack;
	}
}
