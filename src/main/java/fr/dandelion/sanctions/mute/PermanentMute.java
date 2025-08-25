package fr.dandelion.sanctions.mute;

import fr.dandelion.sanctions.Permanent;
import fr.dandelion.sanctions.Sanction;

import java.util.Date;
import java.util.Objects;
import java.util.UUID;

public final class PermanentMute extends Sanction implements Permanent {
    private final String reason;

    public PermanentMute(UUID sanctionId, Date sanctionDate, String reason) {
        super(sanctionId, sanctionDate);
        this.reason = reason;
    }

    public PermanentMute(String reason) {
        super(UUID.randomUUID(), new Date());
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
