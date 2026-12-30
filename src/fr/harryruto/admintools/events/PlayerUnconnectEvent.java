package fr.harryruto.admintools.events;

import java.util.Date;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;


public class PlayerUnconnectEvent implements Listener {
	
	@EventHandler
	public void playerUnconnect(PlayerQuitEvent event) {
		Player player = event.getPlayer();
		event.setQuitMessage("§8[§4-§8] §6On espère revoir rapidement §c" + player.getName() + "§6 sur le serveur !");
		
		if (player.getWalkSpeed() == 0) {
			 long banDuration = 604800000;
	         Date banTimestamp = new Date(System.currentTimeMillis() + banDuration);
			 player.ban("§c" + "Déconnexion lors d'un freeze", banTimestamp, "Admin Tools", false);
		}
	}
}
