package h10.entries;

import h10.interfaces.Completable;
import h10.interfaces.Invitable;

import java.util.Arrays;

/**
 * Represents a milestone meeting that can be scheduled, completed, and have people invited to it.
 */
@SuppressWarnings("unused")
public class MilestoneMeeting extends UnixDate implements Completable, Invitable {
    /**
     * Indicates whether the milestone meeting has been finished or not.
     */
    private boolean finished = false;
    /**
     * The list of people invited to the milestone meeting.
     */
    private String[] people = new String[0];

    /**
     * The maximum number of people that can be invited to the meeting.
     */
    public static final short MAX_PEOPLE_COUNT = 5;

    /**
     * Constructs a new {@link MilestoneMeeting} object with the specified name and start time.
     *
     * @param name      the name of the milestone meeting
     * @param startTime the start time of the milestone meeting
     */
    public MilestoneMeeting(String name, long startTime) {
        super(name, startTime);
    }

    /**
     * Constructs a new {@link MilestoneMeeting} object with the specified name, start time, and invited people.
     *
     * @param name      the name of the milestone meeting
     * @param startTime the start time of the milestone meeting
     * @param people    the list of people invited to the milestone meeting
     */
    public MilestoneMeeting(String name, long startTime, String... people) {
        super(name, startTime);
        this.people = people;
    }

    @Override
    public void invitePerson(String person) {
        if (people.length < MAX_PEOPLE_COUNT) {
            people = Arrays.copyOf(people, people.length + 1);
            people[people.length - 1] = person;
        } else {
            System.out.println("Cannot invite more than " + MAX_PEOPLE_COUNT + " people to the meeting.");
        }
    }

    @Override
    public String[] getPeople() {
        return people;
    }

    @Override
    public int getCurrentNumberOfInvites() {
        return people.length;
    }

    @Override
    public int getMaxPeopleCount() {
        return MAX_PEOPLE_COUNT;
    }

    @Override
    public void finish() {
        finished = true;
    }

    @Override
    public boolean isFinished() {
        return finished;
    }
}
