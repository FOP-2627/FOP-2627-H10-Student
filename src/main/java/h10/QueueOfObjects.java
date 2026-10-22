package h10;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Arrays;
import java.util.Collection;
import java.util.Queue;
import java.util.Vector;

/**
 * This class is a student implementation of a queue, which deviates from the standard {@link Queue} class
 * in the Java Collections Framework. It is designed to demonstrate custom queue behavior and does not
 * include all features or optimizations found in the standard implementation.
 * <p>
 * A queue is an extension of {@link Collection} that provides specific methods, such as {@link #add}, to manage a variable number
 * of elements in a first-in-first-out (FIFO) manner. The last index of the internal array represents the top of the queue.
 * </p>
 */
@SuppressWarnings({"ManualArrayCopy", "unused"})
// TODO: H10.1
public class QueueOfObjects<TODO_REPLACE> {

    /**
     * This array contains all objects of the queue.
     * The first index represents the head of the queue.
     */

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    private Object[] objects = new Object[0];

    /**
     * Adds the given object to the end of this queue.
     *
     * @param object the object to add
     */

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    public void add(Object object) {
        Object[] newObjects = new Object[objects.length + 1];
        for (int i = 0; i < objects.length; i++) {
            newObjects[i] = objects[i];
        }
        newObjects[newObjects.length - 1] = object;
        objects = newObjects;
    }

    /**
     * Removes the object at the head of this queue and returns it.
     *
     * @return The object at the head of this queue.
     * @throws IllegalStateException if this queue is empty.
     */

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    public Object remove() {
        checkNotEmpty();
        Object[] newObjects = new Object[objects.length - 1];
        for (int i = 1; i < objects.length; i++) {
            newObjects[i - 1] = objects[i];
        }
        Object removed = objects[0];
        objects = newObjects;
        return removed;
    }

    /**
     * Returns the element at the specified position in this queue.
     *
     * <p>This method does not exist on a native java {@link Queue} but for example on {@link Vector#get(int)}</p>
     *
     * @param index index of the element to return
     * @return object at the specified index
     * @throws ArrayIndexOutOfBoundsException if the index is out of range
     */

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    public Object get(int index) {
        return objects[index];
    }

    /**
     * Replaces the object at the specified position with the specified object.
     *
     * <p>This method does not exist on a native java {@link Queue} but for example on {@link Vector#set(int, Object)}</p>
     *
     * @param index  index of the object to replace
     * @param object to be stored at the specified position
     * @return the object previously at the specified position
     * @throws ArrayIndexOutOfBoundsException if the index is out of range
     * @throws IllegalArgumentException       if the object is null
     */

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    public Object set(int index, Object object) {
        Object oldObj = objects[index];
        objects[index] = object;
        return oldObj;
    }

    /**
     * Swaps the objects at the specified positions in this queue. This helps with sorting.
     *
     * <p>This method does not exist on a native java {@link Queue}</p>
     *
     * @param index1 the index of the first object to be swapped
     * @param index2 the index of the second object to be swapped
     */

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    public void swap(int index1, int index2) {
        Object temp = objects[index1];
        objects[index1] = objects[index2];
        objects[index2] = temp;
    }

    /**
     * Returns a queue containing an arbitrary number of objects.
     * The first object is the head object
     *
     * @param objects the elements to be contained in the list
     * @param <O>     the new queue's element type
     * @return a queue containing the specified objects
     */
    @SafeVarargs

    @StudentImplementationRequired("H10.1") // TODO: H10.1
    public static QueueOfObjects of(Object... objects) {
        QueueOfObjects queue = new QueueOfObjects();
        queue.objects = objects;
        return queue;
    }

    /**
     * Returns the number of components in this queue.
     *
     * <p>This method is modeled after {@link Collection#size()} from the queue's superclass.</p>
     *
     * @return the number of components in this queue
     */
    @DoNotTouch
    public int size() {
        return objects.length;
    }

    /**
     * Checks if the queue is empty.
     *
     * @throws IllegalStateException if the queue is empty
     */
    @DoNotTouch
    private void checkNotEmpty() {
        if (size() <= 0) {
            throw new IllegalStateException("queue is empty");
        }
    }

    @DoNotTouch
    @Override
    public String toString() {
        return "QueueOfObjects{" +
            "objects=" + Arrays.toString(objects) +
            '}';
    }
}
