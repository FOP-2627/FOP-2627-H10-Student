package h10.interfaces;

/**
 * Represents an object that can be prioritized. It defines a method to get the priority of the object.
 */
public interface Prioritizable {
    /**
     * Enum representing the priority levels of a Prioritizable object.
     */
    enum Priority {
        LOW,
        MID,
        HIGH
    }

    /**
     * Returns the priority of the Prioritizable object.
     *
     * @return the priority of the Prioritizable object
     */
    Priority getPriority();
}

