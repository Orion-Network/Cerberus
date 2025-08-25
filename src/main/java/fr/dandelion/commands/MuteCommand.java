package fr.dandelion.commands;

import fr.dandelion.manager.PlayerManager;
import fr.dandelion.sanctions.mute.PermanentMute;
import fr.dandelion.sanctions.mute.TimedMute;
import net.minestom.server.MinecraftServer;
import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.arguments.ArgumentStringArray;
import net.minestom.server.command.builder.arguments.ArgumentType;
import net.minestom.server.command.builder.arguments.minecraft.ArgumentEntity;
import net.minestom.server.command.builder.arguments.number.ArgumentLong;
import net.minestom.server.entity.Player;

public class MuteCommand extends Command {
    public MuteCommand() {
        super("mute");
        setDefaultExecutor((sender, context) -> {
            sender.sendMessage("Mute command executed.");
        });

        ArgumentEntity targetArg = new ArgumentEntity("target").onlyPlayers(true);
        ArgumentLong durationArg = ArgumentType.Long("duration");
        ArgumentStringArray reasonArg = ArgumentType.StringArray("reason");

        addSyntax((sender, context) -> {
            final Player player = MinecraftServer.getConnectionManager()
                    .findOnlinePlayer(context.get(targetArg)
                            .findFirstPlayer(sender)
                            .getUsername());
            String reason = "No reason provided";
            PlayerManager.getPlayerSanction(player).addSanction(new PermanentMute(reason) );
            player.sendMessage("You have been permanently muted. Reason: " + reason);
        }, targetArg);

        addConditionalSyntax((sender, commandString) -> {
            if(commandString == null) return true;
            return Long.parseLong(commandString.split(" ")[2]) > 0;
        }, (sender, context) -> {
            final Player player = MinecraftServer.getConnectionManager()
                    .findOnlinePlayer(context.get(targetArg)
                            .findFirstPlayer(sender)
                            .getUsername());
            long duration = context.get(durationArg);
            String[] reasonList = context.get(reasonArg);
            String reason = String.join(" ", reasonList);
            PlayerManager.getPlayerSanction(player).addSanction(new TimedMute(reason, duration) );
            player.sendMessage("You have been muted for " + duration + " milliseconds. Reason: " + reason);

        }, targetArg, durationArg, reasonArg);

        addSyntax((sender, context) -> {
            final Player player = MinecraftServer.getConnectionManager()
                    .findOnlinePlayer(context.get(targetArg)
                            .findFirstPlayer(sender)
                            .getUsername());
            String[] reasonList = context.get(reasonArg);
            String reason = String.join(" ", reasonList);
            PlayerManager.getPlayerSanction(player).addSanction(new PermanentMute(reason) );
            player.sendMessage("You have been permanently muted. Reason: " + reason);
        }, targetArg, reasonArg);
    }
}
