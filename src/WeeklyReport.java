import components.bowelmovementtracker.BowelMovementTracker;
import components.bowelmovementtracker.BowelMovementTracker1;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Shows a weekly report.
 */
public final class WeeklyReport {

    /**
     * Private constructor.
     */
    private WeeklyReport() {
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();

        BowelMovementTracker tracker = new BowelMovementTracker1();

        tracker.addRecord("2026-12-01", 2);
        tracker.addRecord("2026-12-02", 1);
        tracker.addRecord("2026-12-03", 2);
        tracker.addRecord("2026-12-04", 0);
        tracker.addRecord("2026-12-05", 1);
        tracker.addRecord("2026-12-06", 1);
        tracker.addRecord("2026-12-07", 0);

        out.println("Weekly Report");
        out.println("-------------");

        for (String date : tracker) {
            out.println(date + ": " + tracker.getFrequency(date));
        }

        out.println("Days recorded: " + tracker.size());
        out.println("Total count: " + tracker.totalFrequency());
        out.println("Average count: " + tracker.averageFrequency());

        out.close();
    }

}
