package fr.dandelion.node;

import fr.dandelion.filter.PlayerFilter;
import fr.dandelion.manager.PlayerManager;
import fr.dandelion.sanctions.Sanction;
import net.minestom.server.event.EventFilter;
import net.minestom.server.event.EventNode;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.event.player.PlayerChatEvent;
import net.minestom.server.event.player.PlayerSpawnEvent;
import net.minestom.server.event.trait.PlayerEvent;

import java.util.Optional;

public class CerberusNode {
    public static EventNode<PlayerEvent> cerberusNode = EventNode.type("player-listener", EventFilter.PLAYER);

    static {
        cerberusNode.addListener(PlayerChatEvent.class, event -> {
            Optional<Sanction> mute = PlayerManager.getPlayerSanction(event.getPlayer().getUsername()).isMuted();
            if(mute.isPresent()) {
                event.setCancelled(true);
                event.getPlayer().sendMessage("You are muted.");
                event.getPlayer().sendMessage("Reason: " + mute.get().reason());
            }
        });

        cerberusNode.addListener(AsyncPlayerConfigurationEvent.class, event -> {
            if(!PlayerManager.isPlayerAllowed(event.getPlayer().getUsername())) {
                event.getPlayer().kick("You are not allowed to join this server.");
            }
            Optional<Sanction> ban = PlayerManager.getPlayerSanction(event.getPlayer().getUsername()).isBanned();
            ban.ifPresent(sanction -> {
                event.getPlayer().kick("You are banned.\nReason: " + sanction.reason());
            });
        });
    }
}
