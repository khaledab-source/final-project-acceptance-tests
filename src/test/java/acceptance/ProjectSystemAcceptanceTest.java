package acceptance;

import acceptance.bridge.ProjectProposal;
import acceptance.bridge.ProjectSubmissionResult;
import acceptance.bridge.ProjectSystemBridge;
import acceptance.bridge.ProxyProjectSystemBridge;
import acceptance.bridge.RealProjectSystemBridge;
import acceptance.bridge.RegistrationResult;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

/**
 * מחלקת בסיס לכל בדיקות הקבלה.
 *
 * הבדיקות קוראות לפעולות ברמת הסיפור (addProject, registerToProject...).
 * המחלקה מעבירה כל פעולה לאובייקט שמממש את ProjectSystemBridge,
 * והמימוש נבחר לפני ההרצה לפי הגדרת הסביבה: -Dbridge=proxy או -Dbridge=real.
 */
public abstract class ProjectSystemAcceptanceTest {

    private ProjectSystemBridge bridge;
    private boolean fixtureReady;

    /** בחירת המימוש שיועבר לבדיקות. */
    public void setBridge(String type) {
        if ("real".equalsIgnoreCase(type)) {
            bridge = new RealProjectSystemBridge();
        } else if ("proxy".equalsIgnoreCase(type)) {
            bridge = new ProxyProjectSystemBridge();
        } else {
            throw new IllegalArgumentException("Unknown bridge type: " + type);
        }
    }

    @BeforeEach
    void prepareKnownState() {
        setBridge(System.getProperty("bridge", "proxy"));
        bridge.reset();
        fixtureReady = true;
    }

    @AfterEach
    void restoreKnownState() {
        if (fixtureReady) {
            bridge.reset();
        }
    }

    // ---------- הכנת מצב ----------

    protected void approvedProject(String projectId, String title) {
        bridge.seedApprovedProject(projectId, title);
    }

    protected void thirdYearStudent(String studentId) {
        bridge.seedStudent(studentId, false);
    }

    protected void studentAlreadyInProject(String studentId) {
        bridge.seedStudent(studentId, true);
    }

    protected void advisor(String name, int currentProjects, String... agreedProjectIds) {
        bridge.seedAdvisor(name, currentProjects, agreedProjectIds);
    }

    // ---------- פעולות הסיפורים ----------

    protected ProjectSubmissionResult addProject(ProjectProposal proposal) {
        return bridge.addProject(proposal);
    }

    protected String projectStatus(String projectCode) {
        return bridge.getProjectStatus(projectCode);
    }

    protected RegistrationResult register(String projectId, List<String> studentIds, String advisorName) {
        return bridge.registerToProject(projectId, studentIds, advisorName);
    }
}
