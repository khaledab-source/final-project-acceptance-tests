package acceptance;

import acceptance.bridge.RegistrationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** סיפור משתמש 2: רישום לפרויקט. */
class RegisterToProjectStoryTest extends ProjectSystemAcceptanceTest {

    private static final String PROJECT = "P-17";
    private static final String ADVISOR = "ד\"ר רונית כהן";
    private static final String FULL_ADVISOR = "ד\"ר אבי מזרחי";
    private static final String STUDENT_A = "123456782";
    private static final String STUDENT_B = "204567895";
    private static final String STUDENT_C = "314159260";
    private static final String STUDENT_IN_OTHER_PROJECT = "271828188";

    @BeforeEach
    void knownProjectState() {
        approvedProject(PROJECT, "מערכת תורים למרפאה");
        thirdYearStudent(STUDENT_A);
        thirdYearStudent(STUDENT_B);
        thirdYearStudent(STUDENT_C);
        studentAlreadyInProject(STUDENT_IN_OTHER_PROJECT);
        advisor(ADVISOR, 2, PROJECT);
        advisor(FULL_ADVISOR, 4, PROJECT);
    }

    @Test
    @DisplayName("בדיקה 3: זוג סטודנטים עם מנחה שהסכים ומנחה פחות מ-4 פרויקטים נרשם בהצלחה ומקבל קוד גישה")
    void validPairWithAgreeingAdvisorGetsAccessCode() {
        RegistrationResult result = register(PROJECT, List.of(STUDENT_A, STUDENT_B), ADVISOR);

        assertTrue(result.success(), "Registration should succeed");
        assertNotNull(result.accessCode(), "A successful registration returns an access code");
        assertFalse(result.accessCode().isBlank(), "The access code must contain a value");
    }

    @Test
    @DisplayName("בדיקה 4: רישום שמפר כלל נכשל ומחזיר הודעה עם הסיבה")
    void registrationBreakingARuleFailsWithReason() {
        assertAll(
                () -> assertRejected(
                        register(PROJECT, List.of(STUDENT_A, STUDENT_B, STUDENT_C), ADVISOR),
                        "More than two students must be rejected"),
                () -> assertRejected(
                        register(PROJECT, List.of(STUDENT_A, STUDENT_IN_OTHER_PROJECT), ADVISOR),
                        "A student already in another project must be rejected"),
                () -> assertRejected(
                        register(PROJECT, List.of(STUDENT_A, STUDENT_B), FULL_ADVISOR),
                        "An advisor who already guides four projects must be rejected"));
    }

    /**
     * הדרישות קובעות שבכישלון מוצגת הודעה עם הסיבה, אבל לא את נוסח ההודעה.
     * לכן בודקים שהרישום נדחה, שלא ניתן קוד גישה ושמוצגת סיבה.
     */
    private static void assertRejected(RegistrationResult result, String brokenRule) {
        assertFalse(result.success(), brokenRule);
        assertNull(result.accessCode(), "A rejected registration must not receive an access code");
        assertNotNull(result.failureReason(), "A rejected registration must show a reason");
        assertFalse(result.failureReason().isBlank(), "The failure reason must not be empty");
    }
}
