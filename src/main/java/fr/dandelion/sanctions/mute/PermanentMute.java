package fr.dandelion.sanctions.mute;

import fr.dandelion.sanctions.Permanent;
import fr.dandelion.sanctions.Sanction;

import java.util.Objects;

public final class PermanentMute extends Sanction implements Permanent {
    private final String reason;

    public PermanentMute(String reason) {
        this.reason = reason;
    }

    @Override
    public boolean isSanctionActive() {
        return true;
    }

    @Override
    public SanctionType getSanctionType() {
        return SanctionType.MUTE;
    }

    @Override
    public String reason() {
        return reason;
    }

}
