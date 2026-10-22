package h10;

import h10.entries.CalendarEntry;
import h10.interfaces.Invitable;
import h10.interfaces.Prioritizable;
import h10.interfaces.Schedulable;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Comparator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * An object of a class implementing {@link Calendar} has the ability to contain and manage a stack of {@link CalendarEntry}s.
 * </p>
 * A calendar contains several stream-like methods line {@link #findFirstMatching(Predicate)}, {@link #limit(Supplier, long)},
 * {@link #sortedObj(Comparator)} and {@link #sortedFunc(Supplier, Comparator)}. These allow for looping over the
 * contained {@link CalendarEntry}s in a generic way and thus performing operations on them without having to know the
 * exact type of the {@link CalendarEntry}s.
 *
 * @param <E> the type of {@link CalendarEntry} which is contained in this {@link Calendar}
 */
@SuppressWarnings({"DuplicatedCode", "unused", "ComparatorCombinators", "UseCompareMethod"})
// TODO: H10.2.1
public interface Calendar<TODO_REPLACE> {

    /**
     * @return the stack of entries which is used manage the contained {@link CalendarEntry}s.
     */
    @StudentImplementationRequired("H10.2.1") // TODO: H10.2.1
    QueueOfObjects getEntries();

    /**
     * Returns the first element of this calendar that matches the provided predicate. May not evaluate the predicate on
     * all elements if not necessary for determining the result. If the calendar is empty then null is returned and the
     * predicate is not evaluated.
     *
     * <p>(This method is modeled after {@link Stream#filter(Predicate)} and {@link Stream#findFirst()}.)</p>
     *
     * @param predicate a predicate to apply to elements of this calendar
     * @return the first element matching the provided predicate, null if none can be found
     */
    @StudentImplementationRequired("H10.3.1") // TODO: H10.3.1
    default Object findFirstMatching(Predicate predicate) {
        // test all elements with predicate
        for (int i = 0; i < this.getEntries().size(); i++) {
            Object entry = this.getEntries().get(i);
            if (predicate.test(entry)) return entry; // return first element that passes predicate test
        }

        return null; // return null otherwise
    }

    /**
     * Returns a new {@link Calendar} containing at most the first {@code maxSize} elements of this calendar. If this calendar
     * contains fewer than {@code maxSize} elements, then all elements are returned. As this method follows a
     * functional programming style a new {@link Calendar} is created using the provided {@link Supplier}. Hence,
     * the original {@link Calendar} is not modified.
     *
     * <p>(This method is modeled after {@link Stream#limit(long)}.)</p>
     *
     * @param supp    a {@link Supplier} which is used to create a new {@link Calendar} of the same type as this calendar
     * @param maxSize the maximum number of elements to include in the result
     * @param <C>     the type of the new {@link Calendar}
     * @return a new {@link Calendar} containing at most the first {@code maxSize} elements of this calendar
     */
    @StudentImplementationRequired("H10.3.2")  // TODO: H10.3.2
    default Object limit(Supplier<Calendar> supp, long maxSize) {
        // create new Calendar
        Calendar result = supp.get();

        // calculate maximum index for the elements to be truncated at
        final long maxIndex = Math.min(maxSize, this.getEntries().size());

        // copy only maxIndex elements
        for (int i = 0; i < maxIndex; i++) {
            Object entry = this.getEntries().get(i);
            result.getEntries().add(entry);
        }

        return result;
    }

    /**
     * Sorts the entries in this calendar in-place following the ordering defined by using {@code comparator}.
     * "in-place" in this case refers to an object-oriented programming style where the original object is modified
     * instead of creating a new object.
     * </p>
     * The sorting algorithm used is a simple bubble sort.
     *
     * <p>(This method is modeled after {@link Stream#sorted(Comparator)} but follows OOP.)</p>
     *
     * @param comparator a {@link Comparator} which defines the final ordering of the {@link Calendar}
     */
    @StudentImplementationRequired("H10.3.3")  // TODO: H10.3.3
    default void sortedObj(Comparator comparator) {
        // Sort the entries in-place using bubble sort
        for (int i = 0; i < this.getEntries().size() - 1; i++) {
            for (int j = 0; j < this.getEntries().size() - 1 - i; j++) {

                Object current = this.getEntries().get(j);
                Object next = this.getEntries().get(j + 1);

                if (comparator.compare(current, next) > 0) {
                    // Swap the entries if they are in the wrong order
                    this.getEntries().swap(j, j + 1);
                }
            }
        }
    }

    /**
     * Returns a new {@link Calendar} containing the same elements as this calendar, but sorted following the ordering
     * defined by using {@code comparator}. As this method follows a functional programming style a new {@link Calendar}
     * is created using the provided {@link Supplier}. Hence, the original {@link Calendar} is not modified
     * </p>
     * The sorting algorithm used is a simple bubble sort.
     *
     * <p>(This method is modeled after {@link Stream#sorted(Comparator)}.)</p>
     *
     * @param supp       a {@link Supplier} which is used to create a new {@link Calendar} of the same type as this calendar
     * @param comparator a {@link Comparator} which defines the final ordering of the {@link Calendar}
     * @param <C>        the type of the new {@link Calendar}
     * @return a new {@link Calendar} containing the same elements as this calendar, but sorted following the ordering
     * defined by using {@code comparator}
     */
    @StudentImplementationRequired("H10.3.4")  // TODO: H10.3.4
    default Object sortedFunc(Supplier<Calendar> supp, Comparator comparator) {
        // create new Calendar
        Calendar result = supp.get();

        // copy elements
        for (int i = 0; i < this.getEntries().size(); i++) {
            Object entry = this.getEntries().get(i);
            result.getEntries().add(entry);
        }

        // sort only the result in-place using bubble sort
        for (int i = 0; i < result.getEntries().size() - 1; i++) {
            for (int j = 0; j < result.getEntries().size() - 1 - i; j++) {

                Object current = result.getEntries().get(j);
                Object next = result.getEntries().get(j + 1);

                if (comparator.compare(current, next) > 0) {
                    // Swap the entries if they are in the wrong order
                    result.getEntries().swap(j, j + 1);
                }
            }
        }

        return result;
    }

    /**
     * {@link Predicate} which returns true if an {@link Prioritizable} has {@code Prioritizable.Priority.HIGH} priority
     */
    @DoNotTouch
    Predicate<Prioritizable> IS_PRIORITY_HIGH =
        prioritizable -> prioritizable.getPriority() == Prioritizable.Priority.HIGH;

    /**
     * A {@link Predicate} which returns true if an {@link Invitable} is fully booked, i.e. the current number of
     * invites is equal to the maximum number of people allowed.
     */
    @StudentImplementationRequired("H10.4.1")  // TODO: H10.4.1
    Predicate IS_FULLY_BOOKED = null;

    /**
     * {@link Comparator} which compares two {@link Invitable}s by their current number of invites. The one with the
     * lower number of invites is considered "less than" the other. If both have the same number of invites,
     * they are considered equal.
     *
     * <p>(Note: A {@link Comparator} returns negative values if the first argument is "less than" the second, 0 if
     * they are "equal", and positive values if the first argument is "more than" the second. An element being "lesser"
     * means it comes prior in the list.)</p>
     */
    @StudentImplementationRequired("H10.4.2")  // TODO: H10.4.2
    Comparator BY_PEOPLE_COUNT = null;
    // Note: Using Comparator methods creates neater, more readable, and safer code for comparisons.
    // For example: Comparator.comparingInt(Invitable::getCurrentNumberOfInvites);

    /**
     * Compares two {@link Schedulable} and {@link Invitable} objects first by whether they are fully booked, and then
     * by their start date. Full entries coming later in the list, and then later dates coming later in the list.
     *
     * <p>(Note: A {@link Comparator} returns negative values if the first argument is "less than" the second, 0 if
     * they are "equal", and positive values if the first argument is "more than" the second. An element being "lesser"
     * means it comes prior in the list.)</p>
     */
    @DoNotTouch
    static <D extends Schedulable & Invitable> int byIsNotFullThenDate(D a, D b) {
        // full entries come first
        if (!a.isFull() && b.isFull()) return -1; // a comes before b
        if (a.isFull() && !b.isFull()) return 1; // a comes after b

        // earlier dates come first
        if (a.getStartUnixTime() < b.getStartUnixTime()) return -1;
        if (a.getStartUnixTime() > b.getStartUnixTime()) return 1;
        return 0;
    }

    /**
     * Returns a {@link Comparator} which compares two {@link Schedulable} and {@link Invitable} objects first by
     * whether they are fully booked, and then by their start date. Full entries coming later in the list, and then
     * later dates coming later in the list.
     *
     * <p>(Note: A {@link Comparator} returns negative values if the first argument is "less than" the second, 0 if
     * they are "equal", and positive values if the first argument is "more than" the second. An element being "lesser"
     * means it comes prior in the list.)</p>
     */
    @StudentImplementationRequired("H10.4.3")
    static Comparator byIsNotFullThenDate() {
        // TODO: H10.4.3
        return org.tudalgo.algoutils.student.Student.crash("H10.4.3 - Remove if implemented");
    }

}
