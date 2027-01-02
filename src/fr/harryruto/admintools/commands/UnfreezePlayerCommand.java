package fr.harryruto.admintools.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class UnfreezePlayerCommand implements CommandExecutor {
	
	
	 @Override
	 public boolean onCommand(CommandSender admin, Command command, String arg, String args[]) {
		 
		 if (args.length < 1) {
				admin.sendMessage("§cUtilisation : /unfreeze <joueur>");
	            return true;
			}
		 
		 Player player = Bukkit.getPlayer(args[0]);
		 
		 player.setWalkSpeed(0.2f);
		 player.setFlySpeed(0.1f);
		 
		 return true;
	 }
}
