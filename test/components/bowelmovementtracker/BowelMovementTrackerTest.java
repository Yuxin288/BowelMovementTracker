package components.bowelmovementtracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for the secondary and common methods.
 */
public class BowelMovementTrackerTest {

    /**
     * Test count.
     */
    private static final int THREE = 3;

    /**
     * Expected average.
     */
    private static final double AVG = 1.5;

    /**
     * Allowed difference for double values.
     */
    private static final double DELTA = 0.001;

    /**
     * Tests the total count of an empty tracker.
     */
    @Test
    public void testTotalEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertEquals(0, t.totalFrequency());
        assertEquals(0, t.size());
    }

    /**
     * Tests the total count with one record.
     */
    @Test
    public void testTotalOneRecord() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        assertEquals(2, t.totalFrequency());
        assertEquals(1, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
    }

    /**
     * Tests the total count with two records.
     */
    @Test
    public void testTotalMultipleRecords() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        assertEquals(THREE, t.totalFrequency());
        assertEquals(2, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests the average of an empty tracker.
     */
    @Test
    public void testAverageEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertEquals(0.0, t.averageFrequency(), DELTA);
        assertEquals(0, t.size());
    }

    /**
     * Tests an average with a decimal value.
     */
    @Test
    public void testAverage() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        assertEquals(AVG, t.averageFrequency(), DELTA);
        assertEquals(2, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests changing a count.
     */
    @Test
    public void testUpdateFrequency() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 1);
        t.addRecord("2026-12-02", 2);

        t.updateFrequency("2026-12-01", THREE);

        assertEquals(THREE, t.getFrequency("2026-12-01"));
        assertEquals(2, t.getFrequency("2026-12-02"));
        assertEquals(2, t.size());
    }

    /**
     * Tests changing a count to zero.
     */
    @Test
    public void testUpdateZero() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        t.updateFrequency("2026-12-01", 0);

        assertEquals(0, t.getFrequency("2026-12-01"));
        assertEquals(1, t.size());
    }

    /**
     * Tests changing a count to the same value.
     */
    @Test
    public void testUpdateSameValue() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        t.updateFrequency("2026-12-01", 2);

        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.size());
    }

    /**
     * Tests the string of an empty tracker.
     */
    @Test
    public void testToStringEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertEquals("{}", t.toString());
    }

    /**
     * Tests the string of one record.
     */
    @Test
    public void testToStringOneRecord() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        assertEquals("{2026-12-01=2}", t.toString());
        assertEquals(1, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
    }

    /**
     * Tests the string of two records.
     */
    @Test
    public void testToStringTwoRecords() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        String result = t.toString();

        assertTrue(result.equals("{2026-12-01=2, 2026-12-02=1}")
                || result.equals("{2026-12-02=1, 2026-12-01=2}"));
        assertEquals(2, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests two empty trackers.
     */
    @Test
    public void testEqualsEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        assertTrue(t.equals(other));
    }

    /**
     * Tests two trackers with the same records.
     */
    @Test
    public void testEqualsSameRecords() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        other.addRecord("2026-12-02", 1);
        other.addRecord("2026-12-01", 2);

        assertTrue(t.equals(other));
        assertTrue(other.equals(t));
    }

    /**
     * Tests two different counts.
     */
    @Test
    public void testEqualsDifferentCounts() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 1);
        other.addRecord("2026-12-01", 2);

        assertFalse(t.equals(other));
    }

    /**
     * Tests two different dates.
     */
    @Test
    public void testEqualsDifferentDates() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 1);
        other.addRecord("2026-12-02", 1);

        assertFalse(t.equals(other));
    }

    /**
     * Tests two different sizes.
     */
    @Test
    public void testEqualsDifferentSizes() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 2);

        assertFalse(t.equals(other));
    }

    /**
     * Tests comparing a tracker to itself.
     */
    @Test
    public void testEqualsSelf() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertTrue(t.equals(t));
    }

    /**
     * Tests comparing a tracker to null.
     */
    @Test
    public void testEqualsNull() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertFalse(t.equals(null));
    }

    /**
     * Tests comparing a tracker to a different type.
     */
    @Test
    public void testEqualsDifferentType() {
        BowelMovementTracker t = new BowelMovementTracker1();
        Object other = new Object();

        assertFalse(t.equals(other));
    }

    /**
     * Tests hash codes of two equal trackers.
     */
    @Test
    public void testHashCode() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        other.addRecord("2026-12-02", 1);
        other.addRecord("2026-12-01", 2);

        assertEquals(t.hashCode(), other.hashCode());
    }

    /**
     * Tests hash codes of empty trackers.
     */
    @Test
    public void testHashCodeEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker other = new BowelMovementTracker1();

        assertEquals(t.hashCode(), other.hashCode());
    }

}
