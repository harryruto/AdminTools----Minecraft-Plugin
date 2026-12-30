package fr.harryruto.admintools.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerConnectionEvent implements Listener {

    @EventHandler
    public void playerConnection(PlayerJoinEvent event) {

        Player player = event.getPlayer();
        String prefix = "§8[§7Joueur§8] §r";

        
        if (player.hasPermission("admintools.server.admin")) {
            prefix = "§8[§4Admin§8] §r";
            player.setPlayerListOrder(5);
        } else if (player.hasPermission("admintools.server.dev")) {
            prefix = "§8[§cDéveloppeur§8] §r";
            player.setPlayerListOrder(4);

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
        player.sendMessage("§b§lBienvenue sur le serveur §c§l" + player.getName() + "§b§l !");
        player.sendMessage("");
        player.sendMessage("§7» §bGrade : " + prefix);
        player.sendMessage("§7» §bPseudo : §7" + player.getName());
        if (player.hasPermission("admintools.server.admin")) {
        	player.sendMessage("");
        	player.sendMessage("§8[§6Administration§8]");
        	player.sendMessage("");
            player.sendMessage("§2✔ §eBienvenue dans l'équipe d'administration §c" + player.getName());
            player.sendMessage("");
        	player.sendMessage("§7» §8[§6Info§8] §eN'oubliez pas de configurer les permissions dans votre plugin.");
        	player.sendMessage("");
        	player.sendMessage("§8[§6Documentation§8]");
        	player.sendMessage("");
        	player.sendMessage("§7» §8[§6Info§8] §ePour obtenir plus d'informations sur l'utilisation des commandes, allez sur §b§nhttps://github.com/harryruto/AdminTools----Minecraft-Plugin");
        }
        player.sendMessage("§7-----------------------------------------------------");

        event.setJoinMessage("§8[§2+§8] §6Bienvenue à §c" + player.getName() + "§6 sur le serveur !");
    }
}
