package fr.dandelion.sanctions.ban;

import fr.dandelion.sanctions.Permanent;
import fr.dandelion.sanctions.Sanction;

public class PermanentBan extends Sanction implements Permanent {
    private final String reason;

    public PermanentBan(String reason) {
        this.reason = reason;
    }

    @Override
    public String reason() {
        return reason;
    }

    @Override
    public boolean isSanctionActive() {
        return true;
    }

    @Override
    public SanctionType getSanctionType() {
        return SanctionType.BAN;
    }
}
