package h10.entries;

import h10.interfaces.Invitable;
import h10.interfaces.Schedulable;

import java.util.Arrays;

/**
 * Represents a birthday event for a specific person with the ability to invite friends.
 */
@SuppressWarnings("unused")
public class Birthday extends UnixDate implements Invitable {
    /**
     * The person whose birthday it is.
     */
    private final String birthdayPerson;

    /**
     * The maximum number of friends that can be invited to the birthday.
     */
    public static final short MAX_BIRTHDAY_FRIENDS = 6;

    /**
     * The list of friends invited to the birthday.
     */
    private String[] friends = new String[0];

    /**
     * Constructs a new Birthday object with the specified person's name and the number of days until their birthday.
     *
     * @param person            the name of the person whose birthday it is
     * @param daysUntilBirthday the number of days until the person's birthday
     */
    public Birthday(String person, int daysUntilBirthday) {
        super(
            person + "'s Birthday",
            Schedulable.getCurrentUnixTime() + (long) daysUntilBirthday * 24 * 60 * 60
        );
        this.birthdayPerson = person;
        invitePerson(person);
    }

    /**
     * Returns the name of the person whose birthday it is.
     *
     * @return the name of the person whose birthday it is
     */
    public String getBirthdayPerson() {
        return birthdayPerson;
    }

    @Override
    public void invitePerson(String friend) {
        if (friends.length < MAX_BIRTHDAY_FRIENDS) {
            friends = Arrays.copyOf(friends, friends.length + 1);
            friends[friends.length - 1] = friend;
        } else {
            System.out.println("Cannot invite more than " + MAX_BIRTHDAY_FRIENDS + " friends to the birthday. Anyway, who has that many friends?");
        }
    }

    @Override
    public String[] getPeople() {
        return friends;
    }

    @Override
    public int getCurrentNumberOfInvites() {
        return friends.length;
    }

    @Override
    public int getMaxPeopleCount() {
        return MAX_BIRTHDAY_FRIENDS;
    }

    @Override
    public String toString() {
        return "Birthday of '" + birthdayPerson + "' {on=" + super.toString() + ", " +
            "invited=" + Arrays.toString(friends) + "}";
    }
}
