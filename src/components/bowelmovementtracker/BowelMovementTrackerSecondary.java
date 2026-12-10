package components.bowelmovementtracker;

/**
 * Secondary methods for BowelMovementTracker.
 */
public abstract class BowelMovementTrackerSecondary
        implements BowelMovementTracker {

    @Override
    public final int totalFrequency() {
        int total = 0;

        for (String date : this) {
            total += this.getFrequency(date);
        }

        return total;
    }

    @Override
    public final double averageFrequency() {
        double total = 0.0;
        double average = 0.0;

        for (String date : this) {
            total += this.getFrequency(date);
        }

        if (this.size() > 0) {
            average = total / this.size();
        }

        return average;
    }

    @Override
    public final void updateFrequency(String date, int frequency) {
        assert this.containsDate(date) : "Violation of: date is in this";
        assert frequency >= 0 : "Violation of: frequency >= 0";

        this.removeRecord(date);
        this.addRecord(date, frequency);
    }

    @Override
    public final String toString() {
        String result = "{";
        String separator = "";

        for (String date : this) {
            result += separator + date + "=" + this.getFrequency(date);
            separator = ", ";
        }

        return result + "}";
    }

    @Override
    public final boolean equals(Object obj) {
        boolean equal = true;

        if (obj == this) {
            equal = true;
        } else if (obj instanceof BowelMovementTracker) {
            BowelMovementTracker other = (BowelMovementTracker) obj;

            if (this.size() != other.size()) {
                equal = false;
            } else {
                for (String date : this) {
                    if (!other.containsDate(date) || this
                            .getFrequency(date) != other.getFrequency(date)) {
                        equal = false;
                    }
                }
            }
        } else {
            equal = false;
        }

        return equal;
    }

    @Override
    public final int hashCode() {
        int result = 0;

        for (String date : this) {
            result += date.hashCode() + this.getFrequency(date);
        }

        return result;
    }

}
