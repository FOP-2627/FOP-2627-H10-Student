package h10;

import h10.entries.Birthday;
import h10.entries.MilestoneMeeting;
import org.junit.jupiter.api.Test;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * An example JUnit test class.
 */
public class CalendarTest {

    @Test
    @StudentImplementationRequired("H10.5.1")
    public void testFindFirstMatching() {
        // initialization of calendar entries (DO NOT TOUCH)
        MilestoneMeeting kickoff = new MilestoneMeeting("Kickoff", 0, "Maria", "Jens", "Jen", "Robin", "Ann");
        MilestoneMeeting minimumViableProduct = new MilestoneMeeting("Minimum Viable Product", 2324215, "Maria", "Jens", "Jen", "Robin", "Aspen");
        MilestoneMeeting launch = new MilestoneMeeting("Launch", 428343, "Maria", "Robin", "Ann", "Ann's Mom");

        // TODO: H10.5.1
        org.tudalgo.algoutils.student.Student.crash("H10.5.1 - Remove if implemented");
    }


    @Test
    @StudentImplementationRequired("H10.5.2")
    public void testSorted() {
        // initialization of calendar entries (DO NOT TOUCH)
        final Birthday bd1 = new Birthday("Alice", 1);
        final Birthday bd2 = new Birthday("Bob", 12);
        final Birthday bd3 = new Birthday("Charlie", 20);
        final Birthday bd4 = new Birthday("David", 39);

        // TODO: H10.5.2
        org.tudalgo.algoutils.student.Student.crash("H10.5.2 - Remove if implemented");
    }
}
