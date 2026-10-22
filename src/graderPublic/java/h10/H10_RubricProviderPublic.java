package h10;

import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;
import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.graderPrivateOnly;

@SuppressWarnings("unused")
public class H10_RubricProviderPublic implements RubricProvider {
    public static final Rubric RUBRIC = Rubric.builder()
        .title("H10")
        .addChildCriteria(
            Criterion.builder()
                .shortDescription("H10.1 | QueueOfObjects: Bitte hinten anstellen")
                .addChildCriteria(
                    criterion("Der generische Typparameter O wird korrekt deklariert und das Attribut objects wird korrekt initialisiert.", 1,
                        JUnitTestRef.ofMethod(() -> H10_1Pub.class.getMethod("testParam")),
                        JUnitTestRef.ofMethod(() -> H10_1Pub.class.getMethod("testAttr"))
                    ),
                    criterion("add und remove werden korrekt mit generischem Typparameter angepasst.", 1,
                        JUnitTestRef.ofMethod(() -> H10_1Pub.class.getMethod("testAdd")),
                        JUnitTestRef.ofMethod(() -> H10_1Pub.class.getMethod("testRemove"))
                    ),
                    criterionPrivate("get und set werden korrekt mit generischem Typparameter angepasst."),
                    criterionPrivate("swap wird korrekt mit generischem Typparameter angepasst."),
                    criterionPrivate("of wird korrekt mit generischem Typparameter angepasst.")
                ).build(),
            Criterion.builder()
                .shortDescription("H10.2 | Beschränkung: Nur mit gültigem Typausweis")
                .addChildCriteria(
                    Criterion.builder()
                        .shortDescription("H10.2.1 | Interface Calendar - Schranken öffnen Möglichkeiten")
                        .addChildCriteria(
                            criterion("Der generische Typparameter von Calendar wird korrekt deklariert und beschränkt.", 1,
                                JUnitTestRef.ofMethod(() -> H10_2Pub._1.class.getMethod("testParam"))
                            ),
                            criterion("getEntries von Calendar wird korrekt mit generischem Typparameter angepasst und beschränkt.", 1,
                                JUnitTestRef.ofMethod(() -> H10_2Pub._1.class.getMethod("testGetEntries"))
                            )
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.2.2 | Klasse MeetingCalendar - Managen ohne Typendrama ")
                        .addChildCriteria(
                            criterionPrivate("Der Klassenkopf von MeetingCalendar ist korrekt mit generischem Typparameter angepasst und beschränkt."),
                            criterionPrivate("getEntries und entries werden korrekt mit generischem Typparameter angepasst und beschränkt."),
                            criterion("checkForAlert funktioniert korrekt.", 2,
                                JUnitTestRef.ofMethod(() -> H10_2Pub._2.class.getMethod("testCheck"))
                            ),
                            criterionPrivate("bookForNextMeeting funktioniert korrekt", 3)
                        ).build()
                ).build(),
            Criterion.builder()
                .shortDescription("H10.3 | Funktional durch den Kalenderalltag")
                .addChildCriteria(
                    Criterion.builder()
                        .shortDescription("H10.3.1 | findFirstMatching - First come, first serve")
                        .addChildCriteria(
                            criterion("findFirstMatching hat korrekt beschränkte Typparameter.", 1,
                                JUnitTestRef.ofClass(H10_3Pub._1.class)
                            )
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.3.2 | limit - Weniger ist mehr")
                        .addChildCriteria(
                            criterionPrivate("limit hat korrekt beschränkte Typparameter.", 2)
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.3.3 | sortedObj - Ordnung mit Seiteneffekten")
                        .addChildCriteria(
                            criterionPrivate("sortedObj hat korrekt beschränkte Typparameter.", 2)
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.3.4 | sortedFunc - Funktional sortiert, sauber serviert")
                        .addChildCriteria(
                            criterion("sortedFunc hat korrekt beschränkte Typparameter.", 4,
                                JUnitTestRef.ofClass(H10_3Pub._4.class)
                            )
                        ).build()
                ).build(),
            Criterion.builder()
                .shortDescription("H10.4 | Predicates & Comparators: Kleine Lambdas, große Wirkung")
                .addChildCriteria(
                    Criterion.builder()
                        .shortDescription("H10.4.1 | Predicate IS_FULLY_BOOKED - Zu voll, um wahr zu sein ")
                        .addChildCriteria(
                            criterion("IS_FULLY_BOOKED funktioniert korrekt und wurde korrekt beschränkt.", 1,
                                JUnitTestRef.ofClass(H10_4Pub._1.class)
                            )
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.4.2 | Comparator BY_PEOPLE_COUNT - Weniger ist weniger")
                        .addChildCriteria(
                            criterionPrivate("BY_PEOPLE_COUNT funktioniert korrekt und wurde korrekt beschränkt.", 2)
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.4.3 | Comparator byIsNotFullThenDate - Nicht voll, schlägt früh")
                        .addChildCriteria(
                            criterion("Die Methode byIsNotFullThenDate gibt einen korrekten Comparator zurück, welcher korrekt beschränkt ist.", 2,
                                JUnitTestRef.ofClass(H10_4Pub._3.class)
                            )
                        ).build()
                ).build(),
            Criterion.builder()
                .shortDescription("H10.5 | JUnit: Der Tag der Wahrheit")
                .addChildCriteria(
                    Criterion.builder()
                        .shortDescription("H10.5.1 | Test Calendar::findFirstMatching - Freie Plätze finden wie ein Profi")
                        .addChildCriteria(
                            criterion("MeetingCalendar wird mit korrektem Typparameter erstellt und die vorgegebenen Einträge korrekt hinzugefügt.", 1,
                                JUnitTestRef.ofMethod(() -> H10_5Pub._1.class.getMethod("testVarCreation")),
                                JUnitTestRef.ofMethod(() -> H10_5Pub._1.class.getMethod("testEntries"))
                            ),
                            criterionPrivate("Mit assertNull und assertEquals wird korrekt geprüft und findFirstMatching wird korrekt verwendet.")
                        ).build(),
                    Criterion.builder()
                        .shortDescription("H10.5.2 | Test Calendar::sortedFunc - Geburtstage sortiert, Chaos minimiert")
                        .addChildCriteria(
                            criterion("MeetingCalendar wird mit korrektem Typparameter erstellt und die vorgegebenen Einträge korrekt hinzugefügt.", 1,
                                JUnitTestRef.ofMethod(() -> H10_5Pub._2.class.getMethod("testVarCreation")),
                                JUnitTestRef.ofMethod(() -> H10_5Pub._2.class.getMethod("testEntries"))
                            ),
                            criterionPrivate("Die Teilnehmerzahlen werden korrekt verändert, sortedFunc und limit werden korrekt ausgeführt und das Ergebnis mit assertEquals überprüft.")
                        ).build()
                ).build()
        ).build();

    private static Criterion criterionPrivate(String description) {
        return criterionPrivate(description, 1);
    }

    private static Criterion criterionPrivate(String description, int maxPoints) {
        return Criterion.builder()
            .shortDescription(description)
            .minPoints(0)
            .maxPoints(maxPoints)
            .grader(graderPrivateOnly(maxPoints))
            .build();
    }

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }
}
