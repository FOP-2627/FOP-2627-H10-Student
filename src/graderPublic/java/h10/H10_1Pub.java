package h10;

import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.Matcher;
import org.tudalgo.algoutils.tutor.general.reflections.BasicTypeLink;
import org.tudalgo.algoutils.tutor.general.reflections.MethodLink;
import spoon.reflect.declaration.CtType;
import spoon.reflect.declaration.CtTypeParameter;
import spoon.reflect.reference.CtArrayTypeReference;
import spoon.reflect.reference.CtTypeReference;

import java.lang.reflect.*;
import java.util.List;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H10_1Pub {
    final BasicTypeLink queueLink = BasicTypeLink.of(QueueOfObjects.class);
    final CtType<?> queueType = ((CtType<?>) queueLink.getCtElement());

    protected MethodLink getMthLink(String name) {
        return queueLink.getMethod(Matcher.of(m -> m.name().equals(name)));
    }

    protected Method getMth(String name) {
        return getMthLink(name).reflection();
    }

    protected void assertTypeIsParamType(Type t, String ctx) {
        final Type expected = queueLink.reflection().getTypeParameters()[0];
        assertEquals(expected, t, emptyContext(), r -> ctx + " was not adjusted correctly");
    }

    // assert parameter type at position pos is type param
    protected void assertParam(String name, int pos) {
        assertTypeIsParamType(getMth(name).getParameters()[pos].getParameterizedType(), "Parameter " + pos);
    }

    // assert return type is type param
    protected void assertReturnType(String name) {
        assertTypeIsParamType(getMth(name).getGenericReturnType(), "Return type");
    }

    @Test
    public void testParam() {
        final List<CtTypeParameter> params = queueType.getFormalCtTypeParameters();
        assertEquals(1, params.size(), emptyContext(), r -> "QueueOfObjects declares the wrong number of type variables");
        final CtTypeParameter param = params.getFirst();
        final String expected = "O";
        // we have to check this in a rather blunt way since, after compilation, no bound on a type parameter is indistinguishable from an Object upper boundqueueType.getFormalCtTypeParameters()
        assertEquals(expected, param.toString(), emptyContext(), r -> "Type parameter declaration is incorrect.");
    }

    @Test
    public void testAttr() throws IllegalAccessException {
        // assert type
        // there should be exactly one type parameter
        final CtTypeParameter param = queueType.getFormalCtTypeParameters().getFirst();
        final CtArrayTypeReference<?> expected = param.getFactory().createArrayReference(param.getReference());
        final CtTypeReference<?> actual = queueType.getField("objects").getReference().getType();
        assertEquals(expected, actual, emptyContext(), r -> "objects is declared with incorrect type.");

        // assert value
        final Field field = queueLink.getField(Matcher.of(x -> x.name().equals("objects"))).reflection();
        field.setAccessible(true);
        final Object[] value = (Object[]) field.get(new QueueOfObjects<>());
        assertArrayEquals(new Object[0], value, emptyContext(), r -> "objects is initialized to an incorrect value");
    }

    @Test
    public void testAdd() {
        assertParam("add", 0);
    }

    @Test
    public void testRemove() {
        assertReturnType("remove");
    }
}
