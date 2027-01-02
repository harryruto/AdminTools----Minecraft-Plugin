
package fr.harryruto.admintools.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class AdminToolsInfosCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender player, Command command, String arg, String args[]) {
    	player.sendMessage("§8---------------- §6§lInfos du plugin§8 ----------------");
        player.sendMessage("§6Nom : §7Admin Tools");
        player.sendMessage("§6Version : §71.5");
        player.sendMessage("§6Auteur : §7Harryruto");
        player.sendMessage("§dCode source :");
        player.sendMessage("§b§nhttps://github.com/harryruto/AdminTools----Minecraft-Plugin");
        player.sendMessage("§8-----------------------------------------------------");
        return true;
    }
}
