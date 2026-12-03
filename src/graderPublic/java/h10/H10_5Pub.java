package h10;

import h10.entries.Birthday;
import h10.entries.MilestoneMeeting;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.mockito.MockedConstruction;
import org.mockito.stubbing.Answer;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.Matcher;
import org.tudalgo.algoutils.tutor.general.reflections.BasicMethodLink;
import org.tudalgo.algoutils.tutor.general.reflections.BasicTypeLink;
import spoon.reflect.declaration.CtVariable;
import spoon.reflect.reference.CtTypeReference;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H10_5Pub {
    final static BasicTypeLink link = BasicTypeLink.of(CalendarTest.class);

    protected Field entries = null;
    protected Field objects = null;

    @BeforeEach
    void init() throws NoSuchFieldException {
        entries = MeetingCalendar.class.getDeclaredField("entries");
        entries.setAccessible(true);
        objects = QueueOfObjects.class.getDeclaredField("objects");
        objects.setAccessible(true);
    }

    protected static void assertVarCreation(String name, Class<?> arg) {
        final var mth = ((BasicMethodLink) link.getMethod(Matcher.of(m -> m.name().equals(name)))).getCtElement();
        final var typeFactory = mth.getFactory().Type();
        final var type = (CtTypeReference<?>) typeFactory.createReference(MeetingCalendar.class).addActualTypeArgument(typeFactory.createReference(arg));
        final var declarations = mth.getBody()
            .getStatements()
            .stream()
            .filter(CtVariable.class::isInstance)
            .map(CtVariable.class::cast)
            // we have to resort to the string name due to jagr breaking this predicate of we simply compare types for some reason
            .filter(x -> x.getType().toString().equals(type.toString()))
            .toList();
        assertNotEquals(0, declarations.size(), emptyContext(), r -> "There is no variable declaration of type " + type);
    }

    protected static Object getField(Field field, Object instance) {
        try {
            return field.get(instance);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    protected static <T> T construct(Class<T> clazz, Object... args) {
        try {
            return clazz.getConstructor(Arrays.stream(args).map(Object::getClass).toArray(Class[]::new)).newInstance(args);
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException |
                 InstantiationException e) {
            throw new RuntimeException(e);
        }
    }

    // does nothing if field is not null
    protected static void initField(Field field, Object instance, Supplier<Object> supp) {
        if (getField(field, instance) != null) return;
        initFieldForced(field, instance, supp);
    }

    // unchecked
    protected static void initFieldForced(Field field, Object instance, Supplier<Object> supp) {
        try {
            field.set(instance, supp.get());
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    // should only be called with queue mocks
    protected static Set<Object> getAdded(MockedConstruction<?> mock) {
        return mock.constructed().stream().flatMap(x ->
            mockingDetails(x)
                .getInvocations()
                .stream()
                .filter(i -> i.getMethod().getName().equals("add"))
                .map(i -> i.getArgument(0))
        ).collect(Collectors.toUnmodifiableSet());
    }

    @Nested
    public class _1 {
        protected static final String name = "testFindFirstMatching";

        @Test
        public void testVarCreation() {
            assertVarCreation(name, MilestoneMeeting.class);
        }

        @Test
        public void testEntries() {
            try (
                final var assertionMock = mockStatic(Assertions.class, Answers.CALLS_REAL_METHODS);
                // can't be replaced with setup callback mocks for reasons i can't be bothered to look into
                // never change a running system
                final var calMock = mockConstruction(MeetingCalendar.class, withSettings().defaultAnswer(x -> {
                    initField(entries, x.getMock(), () -> construct(QueueOfObjects.class));
                    return x.callRealMethod();
                }));
                final var queueMock = mockConstruction(QueueOfObjects.class, withSettings().defaultAnswer(x -> {
                    initField(objects, x.getMock(), () -> new Object[0]);
                    return x.callRealMethod();
                }))
            ) {
                Answer<?> answer = x -> {
                    final var cals = calMock.constructed();
                    assertEquals(1, cals.size(), emptyContext(), r -> "Not exactly one MeetingCalendar object constructed before calling assertNull");
                    final var arr = (Object[]) getField(objects, getField(entries, cals.getFirst()));
                    assertEquals(1, arr.length, emptyContext(), r -> "More than one meeting in calendar when calling assertNull");
                    assertTrue(((MilestoneMeeting) arr[0]).isFull(), emptyContext(), r -> "Meeting in calendar is not full when calling assertNull");
                    return x.callRealMethod();
                };
                assertionMock.when(() -> Assertions.assertNull(any())).thenAnswer(answer);
                assertionMock.when(() -> Assertions.assertNull(any(), anyString())).thenAnswer(answer);
                //noinspection unchecked safety: method can only be called with string supplier
                assertionMock.when(() -> Assertions.assertNull(any(), any(Supplier.class))).thenAnswer(answer);
                call(new CalendarTest()::testFindFirstMatching);
                // assert the 3 meetings were added during test
                final var addedObjects = getAdded(queueMock);
                // can't test the meeting directly due to lack of good MilestoneMeeting::equals implementation
                assertEquals(3, addedObjects.size(), emptyContext(), r -> "Test does not add 3 distinct meetings.");
            }
        }
    }

    @Nested
    public class _2 {
        protected static final String name = "testSorted";

        protected static Birthday getBDayByName(MockedConstruction<Birthday> mock, String name) {
            final var constructed = mock.constructed();
            assertEquals(4, constructed.size(), emptyContext(), r -> "Test should construct exactly 4 birthdays.");
            final var birthdays = constructed.stream().filter(x -> x.getBirthdayPerson().equals(name)).toList();
            assertEquals(1, birthdays.size(), emptyContext(), r -> "Test should not construct multiple birthdays with the same name.");
            return birthdays.getFirst();
        }

        @Test
        public void testVarCreation() {
            assertVarCreation(name, Birthday.class);
        }

        @Test
        public void testEntries() {
            try (
                final var queueMock = mockConstruction(QueueOfObjects.class, withSettings().defaultAnswer(Answers.CALLS_REAL_METHODS), (mock, context) -> initFieldForced(objects, mock, () -> new Object[0]))
            ) {
                call(new CalendarTest()::testSorted);

                final var addedObjects = getAdded(queueMock);
                assertEquals(4, addedObjects.size(), emptyContext(), r -> "Test does not add 4 distinct birthdays.");
            }
        }
    }
}
