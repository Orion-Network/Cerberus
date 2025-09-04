package fr.dandelion;

import fr.dandelion.commands.BanCommand;
import fr.dandelion.commands.MuteCommand;
import fr.dandelion.commands.PardonCommand;
import fr.dandelion.commands.SanctionCommand;
import fr.dandelion.node.CerberusNode;
import net.minestom.server.MinecraftServer;
import net.minestom.server.event.Event;
import net.minestom.server.event.EventNode;
import net.minestom.server.event.trait.PlayerEvent;

public class Cerberus {
    public static void setup(EventNode<Event> eventNode) {
        eventNode.addChild(CerberusNode.cerberusNode);
    }

    public static void setupCommands() {
        MinecraftServer.getCommandManager().register(new BanCommand());
        MinecraftServer.getCommandManager().register(new MuteCommand());
        MinecraftServer.getCommandManager().register(new PardonCommand());
        MinecraftServer.getCommandManager().register(new SanctionCommand());
    }
}