package fr.harryruto.admintools.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FreezePlayerCommand implements CommandExecutor {
	 
	@Override
	 public boolean onCommand(CommandSender admin, Command command, String arg, String args[]) {
		
		if (args.length < 1) {
			admin.sendMessage("§cUtilisation : /freeze <joueur>");
            return true;
		}
		 Player player = Bukkit.getPlayer(args[0]);
		 
		 player.setWalkSpeed(0);
		 player.setFlySpeed(0);
		 player.sendMessage("§c Vous avez été immobilisé par un modérateur, si vous vous déconnectez, vous serz banni");
		 
		 return true;
	 }
}
