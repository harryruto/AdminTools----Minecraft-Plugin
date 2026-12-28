package fr.harryruto.admintools;

import org.bukkit.plugin.java.JavaPlugin;

import fr.harryruto.admintools.commands.TempBanCommand;
import fr.harryruto.admintools.events.PlayerConnectionEvent;
import fr.harryruto.admintools.events.PlayerUnconnectEvent;


public class Main extends JavaPlugin{

	@Override
	public void onEnable() {
		getServer().getPluginManager().registerEvents(new PlayerConnectionEvent(), this);
		getServer().getPluginManager().registerEvents(new PlayerUnconnectEvent(), this);
		System.out.println("[AdminTools -- DEBUG] Le plugin est lancé");
		
		getCommand("tempban").setExecutor(new TempBanCommand());
	}
	
	public void onDisable() {
		System.out.println("[AdminTools -- DEBUG] Le plugin est éteint");
	}
}
