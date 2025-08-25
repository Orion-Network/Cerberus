package fr.dandelion.sanctions.ban;

import fr.dandelion.sanctions.Permanent;
import fr.dandelion.sanctions.Sanction;

import java.util.Date;
import java.util.UUID;

public class PermanentBan extends Sanction implements Permanent {
    private final String reason;

    public PermanentBan(UUID sanctionId, Date sanctionDate, String reason) {
        super(sanctionId, sanctionDate);
        this.reason = reason;
    }

    public PermanentBan(String reason) {
        super(UUID.randomUUID(), new Date());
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
