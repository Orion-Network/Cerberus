package fr.dandelion.sanctions;

public abstract class Sanction {
    public abstract String reason();
    public abstract boolean isSanctionActive();
    public abstract SanctionType getSanctionType();

    public enum SanctionType {
        BAN,
        MUTE,
        JAIL
    }
}
