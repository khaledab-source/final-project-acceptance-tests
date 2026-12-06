package acceptance;

import acceptance.bridge.ProjectProposal;
import acceptance.bridge.ProjectSubmissionResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/** סיפור משתמש 1: הוספת פרויקט. */
class AddProjectStoryTest extends ProjectSystemAcceptanceTest {

    private static ProjectProposal validProposal() {
        return new ProjectProposal(
                "מערכת תורים למרפאה",
                "מערכת לקביעת תורים ותזכורות SMS למרפאה קהילתית",
                "300",
                "דנה", "לוי", "dana.levi@gmail.com", "050-1234567",
                "מכללת ספיר");
    }

    @Test
    @DisplayName("בדיקה 1: הוספת פרויקט עם כל הפרטים התקינים מפיקה קוד, ומצב הפרויקט 'בבדיקה'")
    void addValidProjectIssuesCodeInReview() {
        String code = addProject(validProposal()).projectCode();

        assertNotNull(code, "Expected a project code for a valid proposal");
        assertFalse(code.isBlank(), "The project code must contain a value");
        assertEquals("בבדיקה", projectStatus(code));
    }

    @Test
    @DisplayName("בדיקה 2: פרויקט ללא שם ותיאור נדחה עם הודעה על שדות חובה וללא קוד")
    void addProjectWithMissingRequiredFieldsIsRejected() {
        ProjectProposal missingFields = new ProjectProposal(
                "", "", "300",
                "דנה", "לוי", "dana.levi@gmail.com", "050-1234567",
                "מכללת ספיר");

        ProjectSubmissionResult result = addProject(missingFields);

        assertNull(result.projectCode(), "A rejected proposal must not receive a project code");
        // הדרישות לא מגדירות את נוסח ההודעה, ולכן בודקים רק שמוצגת הודעה.
        assertNotNull(result.failureReason(), "A rejected proposal must show a message");
        assertFalse(result.failureReason().isBlank(), "The rejection message must not be empty");
    }
}
