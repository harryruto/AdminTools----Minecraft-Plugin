package fr.harryruto.admintools.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;


public class PlayerUnconnectEvent implements Listener {
	
	@EventHandler
	public void playerUnconnect(PlayerQuitEvent event) {
		Player player = event.getPlayer();
		event.setQuitMessage("§8[§4-§8] §6On espère revoir rapidement §c" + player.getDisplayName() + "§6 sur le serveur !");
	}
}
