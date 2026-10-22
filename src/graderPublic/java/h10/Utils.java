package h10;

import spoon.reflect.reference.CtTypeParameterReference;

import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.assertEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;

public class Utils {
    // asserts type parameter name and upper bounds. note: no bounds or object bound is not supported.
    public static void assertTypeParam(CtTypeParameterReference param, String name, Class<?>... bounds) {
        assertEquals(name, param.getSimpleName(), emptyContext(), r -> "Type parameter name is incorrect.");
        // using sets since order is irrelevant; class being first is already enforced by the compiler
        final var actual = new HashSet<>(param.getBoundingType().asCtIntersectionTypeReference().getBounds());
        final var expected = Stream.of(bounds).map(param.getFactory().Type()::createReference).collect(Collectors.toUnmodifiableSet());
        assertEquals(expected, actual, emptyContext(), r -> "Bounds on type parameter are incorrect.");
    }
}
