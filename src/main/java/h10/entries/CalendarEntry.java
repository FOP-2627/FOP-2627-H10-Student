package h10.entries;

/**
 * Represents a calendar entry with a name. This class serves as a base class for different types of calendar entries.
 */
public class CalendarEntry {
    /**
     * The name of the calendar entry.
     */
    private final String name;

    /**
     * Constructs a new {@link CalendarEntry} object with the specified name.
     *
     * @param name the name of the calendar entry
     */
    public CalendarEntry(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the calendar entry.
     *
     * @return the name of the calendar entry
     */
    public String getName() {
        return name;
    }
}
