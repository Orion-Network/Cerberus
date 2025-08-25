package fr.dandelion.commands;

import fr.dandelion.manager.PlayerManager;
import fr.dandelion.player.SanctionPlayer;
import fr.dandelion.sanctions.Sanction;
import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.arguments.ArgumentWord;

public class SanctionCommand extends Command {
    public SanctionCommand() {
        super("sanction");

        setDefaultExecutor((sender, context) -> {
            sender.sendMessage("Use /ban, /mute or /unban commands.");
        });

        ArgumentWord targetArg = new ArgumentWord("target");
        addSyntax((sender, context) -> {
            String playerName = context.get(targetArg);

            SanctionPlayer sanctionPlayer = PlayerManager.getPlayerSanction(playerName);
            for(Sanction s : sanctionPlayer.getSanctions()) {
                sender.sendMessage(s.displayString());
            }
        }, targetArg);
    }
}
