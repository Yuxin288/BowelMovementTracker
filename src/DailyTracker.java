import components.bowelmovementtracker.BowelMovementTracker;
import components.bowelmovementtracker.BowelMovementTracker1;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Records daily bowel movements.
 */
public final class DailyTracker {

    /**
     * Private constructor.
     */
    private DailyTracker() {
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        BowelMovementTracker tracker = new BowelMovementTracker1();

        out.print("Enter a date or quit: ");
        String date = in.nextLine();

        while (!date.equals("quit")) {
            out.print("Enter the count: ");
            int count = in.nextInteger();

            if (date.length() > 0 && count >= 0) {
                if (tracker.containsDate(date)) {
                    tracker.updateFrequency(date, count);
                } else {
                    tracker.addRecord(date, count);
                }

                out.println("Record saved.");
                out.println("Count: " + tracker.getFrequency(date));
            } else {
                out.println("Invalid record.");
            }

            out.print("Enter a date or quit: ");
            date = in.nextLine();
        }

        out.println("All records: " + tracker);

        in.close();
        out.close();
    }

}
