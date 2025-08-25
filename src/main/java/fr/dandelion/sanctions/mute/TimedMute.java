package fr.dandelion.sanctions.mute;

import fr.dandelion.sanctions.Sanction;
import fr.dandelion.sanctions.Timed;

import java.util.Date;

public class TimedMute extends Sanction implements Timed {
    private final String reason;
    private final Date endDate;

    public TimedMute(String reason, Date endDate) {
        this.reason = reason;
        this.endDate = endDate;
    }

    public TimedMute(String reason, long durationMillis) {
        this.reason = reason;
        this.endDate = new Date(System.currentTimeMillis() + durationMillis);
    }

    @Override
    public String reason() {
        return reason;
    }

    @Override
    public boolean isSanctionActive() {
        return !endDatePassed();
    }

    @Override
    public long getRemainingTimeMillis() {
        long remaining = endDate.getTime() - System.currentTimeMillis();
        return Math.max(remaining, 0);
    }

    @Override
    public boolean endDatePassed() {
        return new Date().after(endDate);
    }

    @Override
    public SanctionType getSanctionType() {
        return SanctionType.MUTE;
    }
}
