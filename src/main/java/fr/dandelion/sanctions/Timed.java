package fr.dandelion.sanctions;

public interface Timed {
    long getRemainingTimeMillis();
    boolean endDatePassed();
}
