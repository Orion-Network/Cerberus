package fr.dandelion.player;

import fr.dandelion.sanctions.Sanction;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class SanctionPlayer {
    public ArrayList<Sanction> sanctions = new ArrayList<>();

    public void addSanction(Sanction sanction) {
        sanctions.add(sanction);
    }

    public List<Sanction> getSanctionsOf(Sanction.SanctionType sanctionType) {
        return sanctions.stream()
                .filter(s -> s.getSanctionType() == sanctionType).toList();
    }

    public Optional<Sanction> isBanned() {
        return getSanctionsOf(Sanction.SanctionType.BAN).stream().filter(Sanction::isSanctionActive).findFirst();
    }

    public Optional<Sanction> isMuted() {
        return getSanctionsOf(Sanction.SanctionType.MUTE).stream().filter(Sanction::isSanctionActive).findFirst();
    }
}
