package h10.entries;


import h10.interfaces.Schedulable;

import java.util.Date;

/**
 * Represents a date in UNIX time format, which is the number of seconds since January 1st, 1970 (the Unix epoch).
 */
public class UnixDate extends CalendarEntry implements Schedulable {
    /**
     * The start time of the date in (non-leap) seconds since 1970-01-01T00:00:00Z (January 1st of 1970).
     * This is called UNIX time and widely used in computing and originates from the Unix operating systems.
     */
    private final long startTime;

    /**
     * Constructs a new {@link UnixDate} object with the specified name and start time in UNIX time.
     *
     * @param name          the name of the {@link UnixDate}
     * @param startUnixTime the start time of the {@link UnixDate} in UNIX time
     */
    public UnixDate(String name, long startUnixTime) {
        super(name);
        this.startTime = startUnixTime;
    }

    /**
     * Returns the start time of the date in (non-leap) seconds since 1970-01-01T00:00:00Z (January 1st of 1970).
     * This is called UNIX time and widely used in computing and originates from the Unix operating systems.
     *
     * @return the start time of the date in UNIX time
     */
    public long getStartUnixTime() {
        return startTime;
    }


    @Override
    public String toString() {
        return "UnixDate {" +
            "startTime=" + unixTime2Str(startTime) +
            "}";
    }

    /**
     * Converts a UNIX time in seconds to a human-readable string representation of the date and time.
     *
     * @param unixTime Unix time in seconds to be converted
     * @return human-readable string representation of {@code unixTime}
     */
    public static String unixTime2Str(long unixTime) {
        Date javaDate = new Date(unixTime * 1000); // Convert to java internal date datatype
        return javaDate.toString();
    }
}

