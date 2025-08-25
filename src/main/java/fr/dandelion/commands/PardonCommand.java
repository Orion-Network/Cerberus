package fr.dandelion.commands;

import fr.dandelion.manager.PlayerManager;
import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.arguments.ArgumentWord;
import net.minestom.server.command.builder.arguments.minecraft.ArgumentEntity;

public class PardonCommand extends Command {
    public PardonCommand() {
        super("pardon");
        setDefaultExecutor((sender, context) -> {
            sender.sendMessage("Pardon command executed.");
        });

        ArgumentWord targetArg = new ArgumentWord("target");
        ArgumentWord uuidArg = new ArgumentWord("uuidArg");
        addSyntax((sender, context) -> {
            String playerName = context.get(targetArg);
            String uuid = context.get(uuidArg);

            if(PlayerManager.getPlayerSanction(playerName).hasSanction(uuid)) {
                PlayerManager.getPlayerSanction(playerName).removeSanction(uuid);
                sender.sendMessage("Sanction with UUID: " + uuid + " has been removed from player " + playerName);
            } else {
                sender.sendMessage("No sanction found with UUID: " + uuid + " for player " + playerName);
            }
        }, targetArg, uuidArg);
    }
}
