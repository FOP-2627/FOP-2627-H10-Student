package h10;

import h10.entries.CalendarEntry;
import h10.interfaces.Completable;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * A {@link TodoCalendar} is a calendar that can hold entries of type {@link CalendarEntry} that are also {@link Completable}.
 * It provides a method to get a list of uncompleted entries in the calendar.
 *
 * @param <E> the type of entries in the calendar, which must extend {@link CalendarEntry} and implement {@link Completable}
 */
@SuppressWarnings("unused")
public class TodoCalendar<E extends CalendarEntry & Completable> implements Calendar<E> {

    /**
     * The queue of entries in the calendar.
     * This queue is used to store the entries in the order they were added to the calendar.
     * The entries can be accessed and manipulated using the methods provided by the {@link QueueOfObjects} class.
     */
    private final QueueOfObjects<E> entries = new QueueOfObjects<>();

    /**
     * Returns the queue of entries in the calendar.
     * The entries are stored in the order they were added to the calendar.
     *
     * @return the queue of entries in the calendar
     */
    @Override
    public QueueOfObjects<E> getEntries() {
        return entries;
    }

    /**
     * Returns a list of all uncompleted entries in the calendar.
     *
     * @return a string containing the names of all uncompleted entries
     */
    @DoNotTouch
    public String getUncompletedList() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < getEntries().size(); i++) {
            E entry = (E) getEntries().get(i);
            if (!entry.isFinished()) {
                sb.append("- ").append(entry.getName()).append("\n");
            }
        }
        return sb.toString();
    }
}
