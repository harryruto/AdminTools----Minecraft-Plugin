package fr.harryruto.admintools.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class AnnounceCommand implements CommandExecutor {
	
	@Override
	public boolean onCommand(CommandSender admin, Command command, String arg, String args[]) {
		StringBuilder message = new StringBuilder();
		
		for (int i = 0; i < args.length; i++) {
		if (i > 0) {
			message.append(" ");
		}
			message.append(args[i]);
		}
		Bukkit.broadcastMessage("§c[Annonce] §6" + message);
		return true;
	}
}
