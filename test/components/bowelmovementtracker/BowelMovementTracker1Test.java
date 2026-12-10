package components.bowelmovementtracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Iterator;

import org.junit.Test;

/**
 * Tests for the kernel methods.
 */
public class BowelMovementTracker1Test {

    /**
     * Tests an empty tracker.
     */
    @Test
    public void testConstructor() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertEquals(0, t.size());
    }

    /**
     * Tests adding one record.
     */
    @Test
    public void testAddRecord() {
        BowelMovementTracker t = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 2);

        assertEquals(1, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
    }

    /**
     * Tests adding more than one record.
     */
    @Test
    public void testAddMultipleRecords() {
        BowelMovementTracker t = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        assertEquals(2, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests adding a record with a count of zero.
     */
    @Test
    public void testAddZero() {
        BowelMovementTracker t = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 0);

        assertEquals(1, t.size());
        assertEquals(0, t.getFrequency("2026-12-01"));
    }

    /**
     * Tests removing the only record.
     */
    @Test
    public void testRemoveOnlyRecord() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        assertEquals(2, t.removeRecord("2026-12-01"));
        assertEquals(0, t.size());
    }

    /**
     * Tests removing one of two records.
     */
    @Test
    public void testRemoveRecord() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        assertEquals(2, t.removeRecord("2026-12-01"));
        assertFalse(t.containsDate("2026-12-01"));
        assertEquals(1, t.size());
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests getting a count.
     */
    @Test
    public void testGetFrequency() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.size());
        assertTrue(t.containsDate("2026-12-01"));
    }

    /**
     * Tests finding a date in an empty tracker.
     */
    @Test
    public void testContainsDateEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();

        assertFalse(t.containsDate("2026-12-01"));
        assertEquals(0, t.size());
    }

    /**
     * Tests finding a date.
     */
    @Test
    public void testContainsDate() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        assertTrue(t.containsDate("2026-12-01"));
        assertFalse(t.containsDate("2026-12-02"));
        assertEquals(1, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
    }

    /**
     * Tests the number of records.
     */
    @Test
    public void testSize() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        assertEquals(2, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests an empty iterator.
     */
    @Test
    public void testIteratorEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();
        Iterator<String> it = t.iterator();

        assertFalse(it.hasNext());
    }

    /**
     * Tests an iterator with two dates.
     */
    @Test
    public void testIterator() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);
        t.addRecord("2026-12-02", 1);

        Iterator<String> it = t.iterator();

        assertTrue(it.hasNext());
        String first = it.next();

        assertTrue(it.hasNext());
        String second = it.next();

        assertTrue(t.containsDate(first));
        assertTrue(t.containsDate(second));
        assertFalse(first.equals(second));
        assertFalse(it.hasNext());
        assertEquals(2, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
        assertEquals(1, t.getFrequency("2026-12-02"));
    }

    /**
     * Tests clearing a tracker.
     */
    @Test
    public void testClear() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        t.clear();

        assertEquals(0, t.size());
        assertFalse(t.containsDate("2026-12-01"));
    }

    /**
     * Tests creating a new instance.
     */
    @Test
    public void testNewInstance() {
        BowelMovementTracker t = new BowelMovementTracker1();
        t.addRecord("2026-12-01", 2);

        BowelMovementTracker other = t.newInstance();

        assertEquals(0, other.size());
        assertTrue(other instanceof BowelMovementTracker1);
        assertTrue(t != other);
        assertEquals(1, t.size());
        assertEquals(2, t.getFrequency("2026-12-01"));
    }

    /**
     * Tests moving records from another tracker.
     */
    @Test
    public void testTransferFrom() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker source = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 1);
        source.addRecord("2026-12-02", 2);

        t.transferFrom(source);

        assertEquals(1, t.size());
        assertEquals(2, t.getFrequency("2026-12-02"));
        assertFalse(t.containsDate("2026-12-01"));
        assertEquals(0, source.size());
    }

    /**
     * Tests moving an empty tracker.
     */
    @Test
    public void testTransferFromEmpty() {
        BowelMovementTracker t = new BowelMovementTracker1();
        BowelMovementTracker source = new BowelMovementTracker1();

        t.addRecord("2026-12-01", 2);
        t.transferFrom(source);

        assertEquals(0, t.size());
        assertEquals(0, source.size());
    }

}
