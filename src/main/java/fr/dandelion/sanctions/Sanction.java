package fr.dandelion.sanctions;

import lombok.Getter;

import java.util.Date;
import java.util.UUID;

@Getter
public abstract class Sanction {
    private final UUID sanctionId;
    private final Date sanctionDate;

    public Sanction(UUID sanctionId, Date sanctionDate) {
        this.sanctionId = sanctionId;
        this.sanctionDate = sanctionDate;
    }

    public String displayString() {
        return "[" + getSanctionType() + "] " + reason() + " (ID: " + sanctionId + ", Until: " + sanctionDate + ")";
    }

    public abstract String reason();
    public abstract boolean isSanctionActive();
    public abstract SanctionType getSanctionType();

    public enum SanctionType {
        BAN,
        MUTE,
        JAIL
    }
}
