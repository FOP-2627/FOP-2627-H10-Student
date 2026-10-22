package h10.interfaces;

/**
 * Represents a task that can be marked as finished. It provides methods to mark the task as finished
 * and to check if the task is finished.
 */
@SuppressWarnings("unused")
public interface Completable {
    /**
     * Marks the task as finished. Once a task is finished, it cannot be marked as unfinished again.
     */
    void finish();

    /**
     * Checks if the task is finished.
     *
     * @return true if the task is finished, false otherwise
     */
    boolean isFinished();
}
