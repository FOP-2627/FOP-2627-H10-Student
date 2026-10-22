package h10;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.BasicTypeLink;
import spoon.reflect.declaration.CtInterface;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtParameter;
import spoon.reflect.factory.Factory;
import spoon.reflect.reference.CtTypeParameterReference;
import spoon.reflect.reference.CtTypeReference;

import java.util.Comparator;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H10_3Pub {
    final protected CtInterface<?> elem = (CtInterface<?>) BasicTypeLink.of(Calendar.class).getCtElement();
    final protected Factory factory = elem.getFactory();

    // returns the E
    protected CtTypeParameterReference E() {
        final var params = elem.getFormalCtTypeParameters();
        assertEquals(1, params.size(), emptyContext(), r -> "Calendar should have exactly one type parameter");
        return params.getFirst().getReference();
    }

    // mth by name only
    protected CtMethod<?> getMth(String name) {
        return elem.getMethods().stream().filter(m -> m.getSimpleName().equals(name)).findFirst().orElseGet(() -> fail(emptyContext(), r -> "Method " + name + " not found"));
    }

    // students won't swap parameters for no reason, right?
    protected void assertParameterCount(CtMethod<?> mth, int num) {
        assertEquals(num, mth.getParameters().size(), emptyContext(), r -> mth.getSimpleName() + " has an unexpected number of parameters.");
    }

    // spoon bug: wildcards are considered equal regardless of their bound being upper or lower
    // workaround: one type containing super must imply the other one containing super as well; same for extends
    final protected BiPredicate<CtTypeReference<?>, CtTypeReference<?>> typeEqualPred = (expected, actual) -> {
        // spoon seems to insert spaces around keywords in their toString implementation even if there are none in the original source code
        final String s = " super ";
        final String e = " extends ";
        if (!expected.equals(actual)) return false;
        // expected.contains <-> actual.contains
        return Stream.of(s, e)
            .map(keyword ->
                ((expected.toString().contains(keyword) && actual.toString().contains(keyword)) || (!expected.toString().contains(keyword) && !actual.toString().contains(keyword)))
            ).reduce(true, Boolean::logicalAnd);
    };

    // 1 type param, bound Calendar<E>, return type the param, 1st arg supplier
    protected void commonAssertions2_4(CtMethod<?> mth) {
        final var typeParams = mth.getFormalCtTypeParameters();
        assertEquals(1, typeParams.size(), emptyContext(), r -> "limit should declare exactly one type parameter");
        final var typeParam = typeParams.getFirst().getReference();
        final var expected = factory.Type().createReference(Calendar.class).addActualTypeArgument(E());
        assertEquals(expected, typeParam.getBoundingType(), emptyContext(), r -> "Type parameter's upper bound is incorrect.");
        assertEquals(typeParam, mth.getType(), emptyContext(), r -> "Return type is incorrect.");
        final var options = Stream.of(
            typeParam,
            factory.createWildcardReference().setBoundingType(typeParam).setUpper(true)
        ).map(arg -> (CtTypeReference<?>) factory.Type().createReference(Supplier.class).addActualTypeArgument(arg));
        final var actual = mth.getParameters().getFirst().getType();
        assertTrue(options.anyMatch(x -> typeEqualPred.test(x, actual)), emptyContext(), r -> "Type argument of Supplier should be invariant or covariant.");
    }

    // asserts that the given parameter is of the given class and contravariant with bound E
    protected void assertParamContravariance(CtParameter<?> param, Class<?> clazz) {
        final var wildcard = factory.createWildcardReference().setBoundingType(E()).setUpper(false);
        final var expected = (CtTypeReference<?>) factory.Type().createReference(clazz).addActualTypeArgument(wildcard);
        final var actual = param.getType();
        assertEquals(expected, actual, emptyContext(), r -> "Type was incorrect.");
        assertTrue(typeEqualPred.test(expected, actual), emptyContext(), r -> "Parameter was not contravariant.");
    }

    @Nested
    public class _1 {
        @Test
        void test() {
            final var mth = getMth("findFirstMatching");
            assertParameterCount(mth, 1);
            assertEquals(E(), mth.getType(), emptyContext(), r -> "Return type is incorrect.");
            assertParamContravariance(mth.getParameters().getFirst(), Predicate.class);
        }
    }

    @Nested
    public class _2 {
    }

    @Nested
    public class _3 {
    }

    @Nested
    public class _4 {
        @Test
        void test() {
            final var mth = getMth("sortedFunc");
            assertParameterCount(mth, 2);
            commonAssertions2_4(mth);
            assertParamContravariance(mth.getParameters().get(1), Comparator.class);
        }
    }
}
