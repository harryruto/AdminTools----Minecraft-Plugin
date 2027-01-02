package fr.harryruto.admintools;

import org.bukkit.plugin.java.JavaPlugin;

import fr.harryruto.admintools.commands.AdminToolsInfosCommand;
import fr.harryruto.admintools.commands.AnnounceCommand;
import fr.harryruto.admintools.commands.FreezePlayerCommand;
import fr.harryruto.admintools.commands.ReportCommand;
import fr.harryruto.admintools.commands.TempBanCommand;
import fr.harryruto.admintools.commands.UnfreezePlayerCommand;
import fr.harryruto.admintools.events.PlayerConnectionEvent;
import fr.harryruto.admintools.events.PlayerUnconnectEvent;



public class Main extends JavaPlugin{
	
	public static Main instance;
	
	public static Main getInstance() {
		return instance;
	}

	@Override
	public void onEnable() {
		instance = this;

		getServer().getPluginManager().registerEvents(new PlayerConnectionEvent(), this);
		getServer().getPluginManager().registerEvents(new PlayerUnconnectEvent(), this);
		getCommand("tempban").setExecutor(new TempBanCommand());
		getCommand("freeze").setExecutor(new FreezePlayerCommand());
		getCommand("unfreeze").setExecutor(new UnfreezePlayerCommand());
		getCommand("adtinfos").setExecutor(new AdminToolsInfosCommand());
		getCommand("announce").setExecutor((new AnnounceCommand()));
		getCommand("report").setExecutor(new ReportCommand());
		System.out.println("[AdminTools -- DEBUG] Le plugin est lancé");
	}
	
	public void onDisable() {
		System.out.println("[AdminTools -- DEBUG] Le plugin est éteint");
	}
}