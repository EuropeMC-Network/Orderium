package me.karven.orderium.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.List;

/**
 * Registered in Bukkit's services manager while Orderium is enabled
 */
public interface OrderiumApi {
    /**
     * @param player the player who wants to deliver
     * @param items the items to deliver, shulker box contents count if shulker delivering is enabled
     * @return the active orders of other players that take some of the items, highest money per item first
     */
    List<Order> getOrders(Player player, Collection<ItemStack> items);
}
