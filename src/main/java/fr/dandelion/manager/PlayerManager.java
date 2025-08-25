package fr.dandelion.manager;

import fr.dandelion.filter.PlayerFilter;
import fr.dandelion.player.SanctionPlayer;
import lombok.Getter;
import lombok.Setter;
import net.minestom.server.entity.Player;

import java.util.HashMap;

public class PlayerManager {
    private final static HashMap<String, SanctionPlayer> playerSanction = new HashMap<>();
    @Setter
    private static PlayerFilter playerFilter;

    public static boolean isPlayerAllowed(String username) {
        if(playerFilter == null) return true;
        return playerFilter.isAllowed(username);
    }

    public static SanctionPlayer getPlayerSanction(Player player) {
        return playerSanction.computeIfAbsent(player.getUsername(), p -> new SanctionPlayer());
    }

    public static void printPlayers() {
        System.out.println("Players in PlayerManager:");
        playerSanction.forEach((player, sanctionPlayer) -> {
            System.out.println("Player: " + player + ", Sanctions: " + sanctionPlayer.getSanctions().size());
        });
    }
}
