package h10;

import h10.interfaces.Invitable;
import h10.interfaces.Schedulable;
import kotlin.Pair;
import kotlin.Triple;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.BasicTypeLink;
import spoon.reflect.declaration.CtInterface;
import spoon.reflect.factory.TypeFactory;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;

import static h10.Utils.assertTypeParam;
import static org.mockito.Mockito.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H10_4Pub {
    final protected CtInterface<?> elem = (CtInterface<?>) BasicTypeLink.of(Calendar.class).getCtElement();
    final protected TypeFactory typeFactory = elem.getFactory().Type();

    // returns the field value
    protected Object assertFieldTypeWithInvArg(String name, Class<?> raw) {
        final var expected = typeFactory.createReference(raw).addActualTypeArgument(typeFactory.createReference(Invitable.class));
        assertEquals(expected, elem.getField(name).getType(), emptyContext(), r -> "Field type is incorrect.");
        try {
            return Calendar.class.getField(name).get(null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    protected static <D extends Schedulable & Invitable> D mockObj(int current, int max, long time) {
        // noinspection unchecked cast safety: mockito magic
        final D mock = (D) mock(Invitable.class, withSettings().extraInterfaces(Schedulable.class).defaultAnswer(Answers.CALLS_REAL_METHODS));
        // inv
        when(mock.getMaxPeopleCount()).thenReturn(max);
        when(mock.getPeople()).thenReturn(IntStream.range(0, current).mapToObj(String::valueOf).toArray(String[]::new));
        when(mock.getCurrentNumberOfInvites()).thenReturn(current);
        // schedule
        when(mock.getStartUnixTime()).thenReturn(time);
        return mock;
    }

    // expects pair
    protected static Invitable mockInv(int[] arr) {
        return mockObj(arr[0], arr[1], 0);
    }

    protected static <D extends Schedulable & Invitable> D mockObj(Triple<Integer, Integer, Long> triple) {
        return mockObj(triple.component1(), triple.component2(), triple.component3());
    }

    protected final int[][][] testCases = {
        {{0, 1}, {1, 1}},
        {{0, 10}, {1, 10}},
        {{10, 10}, {10, 10}},
        {{11, 50000}, {12, 20}},
        {{0, 10}, {0, 10}},
        {{5, 30}, {5, 20}},
        {{5, 30}, {5, 30}},
        {{6, 10}, {7, 10}},
    };

    @Nested
    public class _1 {
        @Test
        void test() {
            final String name = "IS_FULLY_BOOKED";
            //noinspection unchecked cast safety: field type is checked in method
            final var field = (Predicate<Invitable>) assertFieldTypeWithInvArg(name, Predicate.class);
            final Predicate<Invitable> oracle = Invitable::isFull;
            Arrays.stream(testCases).flatMap(Arrays::stream).map(H10_4Pub::mockInv).forEach(inv -> assertEquals(
                oracle.test(inv),
                callObject(() -> field.test(inv)),
                contextBuilder()
                    .add("current number of invites", inv.getCurrentNumberOfInvites())
                    .add("maximum number of people", inv.getMaxPeopleCount())
                    .build(),
                r -> "Predicate stored in field " + name + " returned an incorrect value when invoked."
            ));
        }
    }

    @Nested
    public class _2 {
    }

    @Nested
    public class _3 {
        protected final List<Pair<Triple<Integer, Integer, Long>, Triple<Integer, Integer, Long>>> testCases = List.of(
            new Pair<>(new Triple<>(0, 1, 0L), new Triple<>(0, 1, 0L)),
            new Pair<>(new Triple<>(1, 1, 0L), new Triple<>(0, 1, 0L)),
            new Pair<>(new Triple<>(10, 10, 0L), new Triple<>(2, 2, 0L)),
            new Pair<>(new Triple<>(10, 10, 1L), new Triple<>(10, 10, 0L)),
            new Pair<>(new Triple<>(10, 10, 2384L), new Triple<>(2, 2, 50L)),
            new Pair<>(new Triple<>(5, 10, 1000L), new Triple<>(2, 10, 5000L)),
            new Pair<>(new Triple<>(9, 10, 8321098439827984L), new Triple<>(0, 8321098, 8321098439827985L))
        );

        @Test
        <D extends Schedulable & Invitable> void test() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
            final String name = "byIsNotFullThenDate";
            // get method
            final var mth = elem.getMethod(name);
            assertNotNull(mth, emptyContext(), r -> "There should be exactly one method named " + name + " without arguments in Calendar.");
            // check type param
            final var params = mth.getFormalCtTypeParameters();
            assertEquals(1, params.size(), emptyContext(), r -> name + " should declare exactly one type parameter.");
            final var param = params.getFirst().getReference();
            assertTypeParam(param, "D", Schedulable.class, Invitable.class);
            // check return type
            final var expected = typeFactory.createReference(Comparator.class).addActualTypeArgument(param);
            assertEquals(expected, mth.getType(), emptyContext(), r -> "Return type is incorrect.");

            // functionality
            //noinspection unchecked cast safety: return type is checked above
            final Comparator<D> value = (Comparator<D>) Calendar.class.getMethod(name).invoke(null);
            final Comparator<D> oracle = Comparator.comparing(D::isFull).thenComparingLong(D::getStartUnixTime);
            testCases.stream().map(x -> new Pair<D, D>(mockObj(x.component1()), mockObj(x.component2()))).forEach(pair -> {
                final var x = pair.component1();
                final var y = pair.component2();
                assertEquals(
                    oracle.compare(x, y),
                    callObject(() -> value.compare(x, y)),
                    emptyContext(),
                    r -> "Comparator stored in field " + name + " returned an incorrect value when invoked."
                );
                assertEquals(
                    oracle.compare(y, x),
                    callObject(() -> value.compare(y, x)),
                    emptyContext(),
                    r -> "Comparator stored in field " + name + " returned an incorrect value when invoked."
                );
            });
        }
    }
}
