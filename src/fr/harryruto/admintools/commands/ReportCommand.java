package fr.harryruto.admintools.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ReportCommand implements CommandExecutor {
 
 @Override
 public boolean onCommand(CommandSender player, Command command, String arg, String args[]) {
	 
	 Player reporter = (Player) player;
	 Player target = Bukkit.getPlayer(args[0]);
	 
	Bukkit.broadcast("§4[Report] §c" + target.getName() + "§6 à été signalé pour " + args[1], "admintools.server.staff");
	reporter.sendMessage("§2 ✔ §7Votre signalement à été transmis au staff");
	
	return true;
  }
}
