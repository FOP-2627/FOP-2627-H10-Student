package h10.interfaces;

/**
 * Represents an object that can be scheduled. It defines a method to get the start time of the object in Unix time.
 */
public interface Schedulable {

    /**
     * Returns the start time of the date in seconds.
     *
     * @return the start time of the date in seconds
     */
    long getStartUnixTime();

    /**
     * Returns the current Unix time in seconds.
     * (For this task this is just Christmas of 2026)
     *
     * @return the current Unix time in seconds
     */
    static long getCurrentUnixTime() {
        return 1798193036; //  Fri Dec 25 2026 11:03:56 GMT+0100 (Central European Standard Time)
    }

}
