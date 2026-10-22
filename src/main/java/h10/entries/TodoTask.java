package h10.entries;

import h10.interfaces.Completable;
import h10.interfaces.Prioritizable;

/**
 * Represents a to-do task that can be marked as finished and has a priority level.
 */
@SuppressWarnings("unused")
public class TodoTask extends UnixDate implements Completable, Prioritizable {
    /**
     * Indicates whether the {@link TodoTask} has been finished or not.
     */
    private boolean finished;
    /**
     * The priority of the {@link TodoTask}.
     */
    private final Priority priority;

    /**
     * Constructs a new {@link TodoTask} object with the specified name, start time, and priority.
     *
     * @param name      the name of the {@link TodoTask}
     * @param startTime the start time of the {@link TodoTask}
     * @param priority  the priority of the {@link TodoTask}
     */
    public TodoTask(String name, long startTime, Priority priority) {
        super(name, startTime);
        this.priority = priority;
    }

    @Override
    public void finish() {
        this.finished = true;
    }

    @Override
    public boolean isFinished() {
        return finished;
    }

    @Override
    public Priority getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "TodoTask{" +
            "name='" + getName() + '\'' +
            ", startTime=" + super.toString() +
            ", finished=" + finished +
            ", priority=" + priority +
            '}';
    }
}
