package h10;

import h10.entries.CalendarEntry;
import h10.interfaces.Invitable;
import h10.interfaces.Schedulable;
import kotlin.Triple;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.Matcher;
import org.tudalgo.algoutils.tutor.general.reflections.BasicMethodLink;
import org.tudalgo.algoutils.tutor.general.reflections.BasicTypeLink;
import spoon.reflect.declaration.CtClass;
import spoon.reflect.declaration.CtType;
import spoon.reflect.reference.CtTypeParameterReference;

import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.IntStream;

import static org.mockito.Mockito.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H10_2Pub {
    @Nested
    public class _1 {
        @Test
        public void testParam() {
            final var params = Calendar.class.getTypeParameters();
            assertEquals(1, params.length, emptyContext(), r -> "Calendar must have exactly one type parameter.");
            final TypeVariable<?> param = params[0];
            assertEquals("E", param.getName(), emptyContext(), r -> "Type parameter has wrong name.");
            assertArrayEquals(new Class[]{CalendarEntry.class}, param.getBounds(), emptyContext(), r -> "Upper bounds of type variable are incorrect.");
        }

        @Test
        public void testGetEntries() {
            final var link = BasicTypeLink.of(Calendar.class);
            final var retType = ((BasicMethodLink) link.getMethod(Matcher.of(m -> m.name().equals("getEntries")))).getCtElement().getType();
            final var typeParam = ((CtType<?>) link.getCtElement()).getFormalCtTypeParameters().getFirst().getReference();
            final var expected = typeParam.getFactory().Type().createReference(QueueOfObjects.class).addActualTypeArgument(typeParam);
            assertEquals(expected, retType, emptyContext(), r -> "getEntries' return type is incorrect.");
        }
    }

    @Nested
    public class _2 {
        final BasicTypeLink link = BasicTypeLink.of(MeetingCalendar.class);
        final CtClass<?> elem = (CtClass<?>) link.getCtElement();

        protected CtTypeParameterReference getCtParam() {
            final var params = elem.getFormalCtTypeParameters();
            assertEquals(1, params.size(), emptyContext(), r -> "MeetingCalendar should have exactly one type parameter");
            return params.getFirst().getReference();
        }

        protected static <E extends CalendarEntry & Invitable & Schedulable> E mockObj(int curr, int max, long time) {
            //noinspection unchecked cast safety: mockito magic
            final E mock = (E) mock(CalendarEntry.class, withSettings().extraInterfaces(Invitable.class, Schedulable.class).defaultAnswer(Answers.CALLS_REAL_METHODS));
            when(mock.getStartUnixTime()).thenReturn(time);
            when(mock.getMaxPeopleCount()).thenReturn(max);
            when(mock.getPeople()).thenReturn(IntStream.range(0, curr).mapToObj(String::valueOf).toArray(String[]::new));
            when(mock.getCurrentNumberOfInvites()).thenReturn(curr);
            return mock;
        }

        protected static <E extends CalendarEntry & Invitable & Schedulable> E mockObj(long time) {
            return mockObj(0, 0, time);
        }

        protected static <E extends CalendarEntry & Invitable & Schedulable> E mockObj(Triple<Integer, Integer, Long> t) {
            return mockObj(t.component1(), t.component2(), t.component3());
        }

        protected static Object setupMeetingCalendar(Object[] objs) {
            try {
                final var instance = mock(MeetingCalendar.class, Answers.CALLS_REAL_METHODS);
                final var entries = MeetingCalendar.class.getDeclaredField("entries");
                entries.setAccessible(true);
                final var mock = mock(QueueOfObjects.class, Answers.CALLS_REAL_METHODS);
                final var objects = QueueOfObjects.class.getDeclaredField("objects");
                objects.setAccessible(true);
                objects.set(mock, objs);
                entries.set(instance, mock);
                return instance;
            } catch (IllegalAccessException | NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        }

        protected boolean invoke(Object instance, String name, Object... args) {
            try {
                return link.getMethod(Matcher.of(x -> x.name().equals(name))).invoke(instance, args);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }

        @Test
        public void testCheck() {
            final long[][] testCases = {
                {},
                {0},
                {1, 2, 3, 4,},
                {Long.MAX_VALUE,},
                {1, 3, 4, 5, Long.MAX_VALUE, 6, 7,},
                {Schedulable.getCurrentUnixTime(),},
                {1, 2, Schedulable.getCurrentUnixTime(), 1000},
                {Schedulable.getCurrentUnixTime() - 1,},
                {1, 2, Schedulable.getCurrentUnixTime() - 1, 1000},
                {Schedulable.getCurrentUnixTime() + 1,},
                {1, 2, Schedulable.getCurrentUnixTime() + 1, 1000},
                {Schedulable.getCurrentUnixTime(), Schedulable.getCurrentUnixTime(), Schedulable.getCurrentUnixTime(),},
                {Schedulable.getCurrentUnixTime() + 10000, Schedulable.getCurrentUnixTime(),},
                {Schedulable.getCurrentUnixTime(), 213432, 0, 1, 52, 3, 545, 42, 1, 0},
            };

            final String name = "checkForAlert";
            final Predicate<long[]> oracle = arr -> Arrays.stream(arr).anyMatch(l -> l <= Schedulable.getCurrentUnixTime());
            for (var c : testCases) {
                final var instance = setupMeetingCalendar(Arrays.stream(c).mapToObj(_2::mockObj).toArray());
                assertEquals(
                    oracle.test(c),
                    invoke(instance, name),
                    contextBuilder()
                        .add("timestamps", Arrays.toString(c))
                        .build(),
                    r -> name + " returned an incorrect value."
                );
            }
        }
    }
}
