package h10;

import h10.entries.CalendarEntry;
import h10.interfaces.Invitable;
import h10.interfaces.Schedulable;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A {@link MeetingCalendar} is a calendar that can hold entries of type {@link CalendarEntry} that are
 * also {@link Invitable} and {@link Schedulable}.
 *
 * @param <E> the type of entries in the calendar, which must extend {@link CalendarEntry} and implement {@link Invitable} and {@link Schedulable}
 */
@SuppressWarnings("unused")
// TODO: H10.2.2
public class MeetingCalendar<TODO_REPLACE> {

    /**
     * The queue of entries in the calendar.
     * This queue is used to store the entries in the order they were added to the calendar.
     * The entries can be accessed and manipulated using the methods provided by the {@link QueueOfObjects} class.
     */
    @StudentImplementationRequired("H10.2.2")
    // TODO: H10.2.2
    private final QueueOfObjects entries = null;

    /**
     * Returns the queue of entries in the calendar.
     * The entries are stored in the order they were added to the calendar.
     *
     * @return the queue of entries in the calendar
     */
    @StudentImplementationRequired("H10.2.2")
    // @Override
    public QueueOfObjects getEntries() {
        // TODO: H10.2.2
        return org.tudalgo.algoutils.student.Student.crash("H10.2.2 - Remove if implemented");
    }

    /**
     * Checks if there is an alert for any entry in the calendar.
     * An alert is triggered if the start time of any entry is less than or equal to the current Unix time.
     *
     * @return {@code true} if there is an alert for any entry, {@code false} otherwise
     */
    @StudentImplementationRequired("H10.2.2")
    public boolean checkForAlert() {
        // TODO: H10.2.2
        return org.tudalgo.algoutils.student.Student.crash("H10.2.2 - Remove if implemented");
    }

    /**
     * Books the next available meeting for the specified person.
     * The next available meeting is the one with the earliest start time that has not reached its maximum number of people.
     * If a suitable meeting is found, the person is invited to that meeting and the method returns {@code true}. If no suitable meeting is found, the method returns {@code false}.
     *
     * @param person the name of the person to be invited to the next available meeting
     * @return {@code true} if a suitable meeting is found and the person is invited, {@code false} otherwise
     */
    @StudentImplementationRequired("H10.2.2")
    public boolean bookForNextMeeting(String person) {
        // TODO: H10.2.2
        return org.tudalgo.algoutils.student.Student.crash("H10.2.2 - Remove if implemented");
    }
}
