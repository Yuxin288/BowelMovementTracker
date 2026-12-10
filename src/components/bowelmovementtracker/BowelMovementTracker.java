package components.bowelmovementtracker;

/**
 * Enhanced interface for BowelMovementTracker.
 */
public interface BowelMovementTracker extends BowelMovementTrackerKernel {

    /**
     * Gets the total count.
     *
     * @return the total count
     * @requires the sum of all counts <= Integer.MAX_VALUE
     * @ensures totalFrequency is the sum of all counts
     */
    int totalFrequency();

    /**
     * Gets the average count per recorded day.
     *
     * @return the average count
     * @ensures averageFrequency is the total count divided by size, or 0 if
     *          this is empty
     */
    double averageFrequency();

    /**
     * Changes the count for a date.
     *
     * @param date
     *            the date
     * @param frequency
     *            the new count
     * @updates this
     * @requires date is not null and date is in this and frequency >= 0
     * @ensures the count for date is changed to frequency and all other records
     *          stay the same
     */
    void updateFrequency(String date, int frequency);

}
