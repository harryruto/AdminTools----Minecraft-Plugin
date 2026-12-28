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
    	if (args[1] == null) {
    		admin.sendMessage("§cUtilisation : /tempban {joueur} {durée en ms (1s = 1000ms)} {raison}");
    	} else if (args[2] == null) {
    		admin.sendMessage("§cUtilisation : /tempban {joueur} {durée en ms (1s = 1000ms)} {raison}");
    	} else {
        long banDuration = Long.parseLong(args[1]);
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
        System.out.println("§4[AdminTools -- LOGS] §6Le joueur §c"+ player + " §6a été banni");
        admin.sendMessage("§4[AdminTools -- LOGS] §6Le joueur §c"+ player + " §6a été banni");
    		}
        return true;
    }
}
