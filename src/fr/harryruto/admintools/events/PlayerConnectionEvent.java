package fr.harryruto.admintools.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerConnectionEvent implements Listener {

    @EventHandler
    public void playerConnection(PlayerJoinEvent event) {

        Player player = event.getPlayer();
        String prefix = "";

        
        if (player.hasPermission("admintools.server.admin")) {
            prefix = "§8[§4Admin§8] §r";
            player.setPlayerListOrder(4);
        } else if (player.hasPermission("admintools.server.dev")) {
            prefix = "§8[§cDéveloppeur§8] §r";
            player.setPlayerListOrder(5);

        } else if (player.hasPermission("admintools.server.supermoderator")) {
            prefix = "§8[§1Super-Modérateur§8] §r";
            player.setPlayerListOrder(3);

        } else if (player.hasPermission("admintools.server.moderator")) {
            prefix = "§8[§9Modérateur§8] §r";
            player.setPlayerListOrder(2);

        } else if (player.hasPermission("admintools.server.guide")) {
            prefix = "§8[§aGuide§8] §r";
            player.setPlayerListOrder(1);
        }

        player.setDisplayName(prefix + player.getName());
        player.setPlayerListName(player.getDisplayName());

        player.sendMessage("§7-----------------------------------------------------");
        player.sendMessage("§b§lBienvenue sur le serveur" + prefix + "§c§l" + player.getName() + "§b§l !");
        player.sendMessage("§7-----------------------------------------------------");

        event.setJoinMessage("§8[§2+§8] §6Bienvenue à " + prefix + "§c" + player.getName() + "§6 sur le serveur !");
    }
}
