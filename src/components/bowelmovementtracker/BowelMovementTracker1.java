package components.bowelmovementtracker;

import java.util.Iterator;

import components.map.Map;
import components.map.Map1L;
import components.set.Set;
import components.set.Set1L;

/**
 * Kernel implementation of BowelMovementTracker.
 *
 * @convention $this.rep is not null, all dates are not empty, and all counts
 *             are at least 0
 * @correspondence this = $this.rep
 */
public final class BowelMovementTracker1 extends BowelMovementTrackerSecondary {

    /**
     * Stores dates and counts.
     */
    private Map<String, Integer> rep;

    /**
     * Creates an empty map.
     */
    private void createNewRep() {
        this.rep = new Map1L<>();
    }

    /**
     * Creates an empty tracker.
     */
    public BowelMovementTracker1() {
        this.createNewRep();
    }

    @Override
    public BowelMovementTracker newInstance() {
        return new BowelMovementTracker1();
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(BowelMovementTracker source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof BowelMovementTracker1 : "Wrong source type";

        BowelMovementTracker1 localSource = (BowelMovementTracker1) source;

        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    @Override
    public void addRecord(String date, int frequency) {
        assert date != null : "Violation of: date is not null";
        assert date.length() > 0 : "Violation of: date is not empty";
        assert !this.rep.hasKey(date) : "Violation of: date is not in this";
        assert frequency >= 0 : "Violation of: frequency >= 0";

        this.rep.add(date, frequency);
    }

    @Override
    public int removeRecord(String date) {
        assert date != null : "Violation of: date is not null";
        assert this.rep.hasKey(date) : "Violation of: date is in this";

        return this.rep.remove(date).value();
    }

    @Override
    public int getFrequency(String date) {
        assert date != null : "Violation of: date is not null";
        assert this.rep.hasKey(date) : "Violation of: date is in this";

        return this.rep.value(date);
    }

    @Override
    public boolean containsDate(String date) {
        assert date != null : "Violation of: date is not null";

        return this.rep.hasKey(date);
    }

    @Override
    public int size() {
        return this.rep.size();
    }

    @Override
    public Iterator<String> iterator() {
        Set<String> dates = new Set1L<>();

        for (Map.Pair<String, Integer> pair : this.rep) {
            dates.add(pair.key());
        }

        return dates.iterator();
    }

}
