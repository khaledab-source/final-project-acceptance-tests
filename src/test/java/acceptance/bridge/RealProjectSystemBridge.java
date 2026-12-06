package acceptance.bridge;

import java.util.List;

/**
 * מימוש הגשר שיתחבר למערכת האמיתית.
 *
 * כרגע המערכת טרם נכתבה, ולכן כל פעולה זורקת חריגה.
 * כשהמפתחים יכתבו את המערכת, כל שיטה כאן תתרגם את הפעולה העסקית לקריאה למערכת
 * (למשל ProjectService.submit(...) או בקשת HTTP לשרת), ותחזיר את התוצאה שנצפתה.
 * קוד הבדיקות עצמו לא ישתנה.
 */
public class RealProjectSystemBridge implements ProjectSystemBridge {

    private static UnsupportedOperationException notYet() {
        return new UnsupportedOperationException("The real project system has not been written yet");
    }

    @Override
    public void reset() {
        throw notYet();
    }

    @Override
    public void seedApprovedProject(String projectId, String title) {
        throw notYet();
    }

    @Override
    public void seedStudent(String studentId, boolean alreadyInProject) {
        throw notYet();
    }

    @Override
    public void seedAdvisor(String advisorName, int currentProjects, String... agreedProjectIds) {
        throw notYet();
    }

    @Override
    public ProjectSubmissionResult addProject(ProjectProposal proposal) {
        throw notYet();
    }

    @Override
    public String getProjectStatus(String projectCode) {
        throw notYet();
    }

    @Override
    public RegistrationResult registerToProject(String projectId, List<String> studentIds, String advisorName) {
        throw notYet();
    }
}
