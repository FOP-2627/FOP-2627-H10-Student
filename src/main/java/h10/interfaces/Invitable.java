package h10.interfaces;

/**
 * Represents an object that can invite people to an event.
 */
public interface Invitable {
    /**
     * Invites a person to the event.
     *
     * @param person the name of the person to invite represented as a String
     */
    void invitePerson(String person);

    /**
     * Returns an array of Strings representing the names of the people invited to the event.
     *
     * @return an array of Strings representing the names of the people invited to the event
     */
    String[] getPeople();

    /**
     * Returns the current number of people currently invited to the event.
     *
     * @return the current number of people invited to the event
     */
    int getCurrentNumberOfInvites();

    /**
     * Returns the maximum number of people that can be invited to the event.
     *
     * @return the maximum number of people that can be invited to the event
     */
    int getMaxPeopleCount();

    /**
     * Checks if the event is full, meaning that the current number of invites is equal to the maximum number of people
     * that can be invited.
     *
     * @return true if the event is full, false otherwise
     */
    default boolean isFull() {
        return getCurrentNumberOfInvites() == getMaxPeopleCount();
    }

}

