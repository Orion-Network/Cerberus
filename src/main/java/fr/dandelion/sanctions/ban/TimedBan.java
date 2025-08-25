package fr.dandelion.sanctions.ban;

import fr.dandelion.sanctions.Sanction;
import fr.dandelion.sanctions.Timed;

import java.util.Date;

public class TimedBan extends Sanction implements Timed {
    private final String reason;
    private final Date endDate;

    public TimedBan(String reason, Date endDate) {
        this.reason = reason;
        this.endDate = endDate;
    }

    public TimedBan(String reason, long durationMillis) {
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
        return SanctionType.BAN;
    }

}
