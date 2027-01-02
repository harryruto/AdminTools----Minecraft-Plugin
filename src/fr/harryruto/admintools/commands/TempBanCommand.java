package fr.harryruto.admintools.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import java.util.Date;
import java.text.SimpleDateFormat;

public class TempBanCommand implements CommandExecutor {
	
	@Override
    public boolean onCommand(CommandSender admin, Command command, String arg, String args[]) {
		
		if (args.length < 3) {
			admin.sendMessage("§cUtilisation : /temban <joueur> <durée> <raison>");
            return true;
		}
		
		long banDuration;

		if (args[1].contains("s")) {
		    banDuration = 1_000L * Long.parseLong(args[1].replace("s", ""));
		} else if (args[1].contains("m")) {
		    banDuration = 60_000L * Long.parseLong(args[1].replace("m", ""));
		} else if (args[1].contains("h")) {
		    banDuration = 3_600_000L * Long.parseLong(args[1].replace("h", ""));
		} else if (args[1].contains("d")) {
		    banDuration = 86_400_000L * Long.parseLong(args[1].replace("d", ""));
		} else if (args[1].contains("w")) {
		    banDuration = 604_800_000L * Long.parseLong(args[1].replace("w", ""));
		} else if (args[1].contains("y")) {
		    banDuration = 31_536_000_000L * Long.parseLong(args[1].replace("y", "")); // 365 jours
		} else {
		 banDuration = Long.parseLong(args[1]);
		}
        
        Date banTimestamp = new Date(System.currentTimeMillis() + banDuration);

        Player player = Bukkit.getPlayer(args[0]);

        String banEndDate = new SimpleDateFormat("dd/MM/yyyy à HH:mm:ss").format(banTimestamp);

        player.ban("§c" + args[2], banTimestamp, "Admin Tools", false);
        
        player.kickPlayer(
            "§c§lBANNISSEMENT\n\n" +
            "§7Vous avez été banni du serveur.\n\n" +
            "§fRaison : §c" + args[2] + "\n" +
            "§fFin du bannissement : §c" + banEndDate + "\n\n" +
            "§7Pour toute contestation, contactez le staff."
        );
        
    
        System.out.println("[Modération] Le joueur "+ player.getName() + " a été banni");
        admin.sendMessage("§e[Modération] §2✔ §6Le joueur §c"+ player.getName() + " §6a été banni jusqu'au §c" + banEndDate +" §6pour §c" + args[2]);
        Bukkit.broadcastMessage("§7» §4[BAN] §c" + player.getName() + " §6a essayé de passer à travers les mailles du filet mais à été banni pour §c"+ args[2]);
       
        	return true;
    }
}