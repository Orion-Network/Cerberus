package fr.dandelion.commands;

import fr.dandelion.manager.PlayerManager;
import fr.dandelion.player.SanctionPlayer;
import fr.dandelion.sanctions.Sanction;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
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
                Component component = Component.text(s.displayString())
                        .clickEvent(ClickEvent.suggestCommand("/pardon " + playerName + " " + s.getSanctionId()))
                        .hoverEvent(HoverEvent.showText(Component.text("Click to pardon this sanction")))
                        ;
                sender.sendMessage(component);
            }
        }, targetArg);
    }
}
