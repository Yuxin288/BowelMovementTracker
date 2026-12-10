package components.bowelmovementtracker;

import java.util.Iterator;

import components.standard.Standard;

/**
 * Kernel interface for BowelMovementTracker.
 *
 * @mathmodel A map from non-empty dates to nonnegative integer counts
 */
public interface BowelMovementTrackerKernel
        extends Standard<BowelMovementTracker>, Iterable<String> {

    /**
     * Adds a new record.
     *
     * @param date
     *            the date
     * @param frequency
     *            the number of bowel movements
     * @updates this
     * @requires date is not null and is not empty and date is not in this and
     *           frequency >= 0
     * @ensures the new record is added to this and all old records stay the
     *          same
     */
    void addRecord(String date, int frequency);

    /**
     * Removes a record.
     *
     * @param date
     *            the date
     * @return the count of the removed record
     * @updates this
     * @requires date is not null and date is in this
     * @ensures the record for date is removed and all other records stay the
     *          same and removeRecord is the old count for date
     */
    int removeRecord(String date);

    /**
     * Gets the count for a date.
     *
     * @param date
     *            the date
     * @return the count for the date
     * @requires date is not null and date is in this
     * @ensures getFrequency is the count for date
     */
    int getFrequency(String date);

    /**
     * Checks if a date is in this.
     *
     * @param date
     *            the date
     * @return true if the date is in this
     * @requires date is not null
     * @ensures containsDate is true if and only if date is in this
     */
    boolean containsDate(String date);

    /**
     * Gets the number of records.
     *
     * @return the number of records
     * @ensures size is the number of records in this
     */
    int size();

    /**
     * Goes through all dates.
     *
     * @return an iterator for the dates
     * @ensures iterator returns each date once without changing this
     */
    @Override
    Iterator<String> iterator();

}
