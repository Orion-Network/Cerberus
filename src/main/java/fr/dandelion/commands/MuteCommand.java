package fr.dandelion.commands;

import fr.dandelion.Utils;
import fr.dandelion.manager.PlayerManager;
import fr.dandelion.sanctions.ban.PermanentBan;
import fr.dandelion.sanctions.ban.TimedBan;
import fr.dandelion.sanctions.mute.PermanentMute;
import fr.dandelion.sanctions.mute.TimedMute;
import net.minestom.server.MinecraftServer;
import net.minestom.server.command.builder.Command;
import net.minestom.server.command.builder.arguments.ArgumentStringArray;
import net.minestom.server.command.builder.arguments.ArgumentType;
import net.minestom.server.command.builder.arguments.ArgumentWord;
import net.minestom.server.command.builder.arguments.minecraft.ArgumentEntity;
import net.minestom.server.command.builder.arguments.number.ArgumentLong;
import net.minestom.server.entity.Player;

public class MuteCommand extends Command {
    public MuteCommand() {
        super("mute");
        setDefaultExecutor((sender, context) -> {
            sender.sendMessage("Mute command executed.");
        });

        ArgumentWord playerNameArg = new ArgumentWord("playerName");
        ArgumentLong durationArg = ArgumentType.Long("duration");
        ArgumentStringArray reasonArg = ArgumentType.StringArray("reason");

        addSyntax((sender, context) -> {
            String playerName = context.get("playerName");
            String reason = "No reason provided";
            PlayerManager.getPlayerSanction(playerName).addSanction(new PermanentMute(reason) );
            final Player player = MinecraftServer.getConnectionManager().getOnlinePlayerByUsername(playerName);
            if(player != null)
                player.sendMessage("You have been permanently muted. Reason: " + reason);
        }, playerNameArg);

        addConditionalSyntax((sender, commandString) -> {
            if(commandString == null) return true;
            return Long.parseLong(commandString.split(" ")[2]) > 0;
        }, (sender, context) -> {
            String playerName = context.get("playerName");
            long duration = context.get(durationArg) * 1000;
            String[] reasonList = context.get(reasonArg);
            String reason = String.join(" ", reasonList);
            PlayerManager.getPlayerSanction(playerName).addSanction(new TimedMute(reason, duration) );
            final Player player = MinecraftServer.getConnectionManager().getOnlinePlayerByUsername(playerName);
            if(player != null)
                player.sendMessage("You have been muted for " + Utils.millisToString(duration) + " milliseconds. Reason: " + reason);

        }, playerNameArg, durationArg, reasonArg);

        addSyntax((sender, context) -> {
            String playerName = context.get("playerName");
            String[] reasonList = context.get(reasonArg);
            String reason = String.join(" ", reasonList);
            PlayerManager.getPlayerSanction(playerName).addSanction(new PermanentMute(reason) );
            final Player player = MinecraftServer.getConnectionManager().getOnlinePlayerByUsername(playerName);
            if(player != null) {
                player.sendMessage("You have been permanently muted. Reason: " + reason);
            }
        }, playerNameArg, reasonArg);
    }
}
