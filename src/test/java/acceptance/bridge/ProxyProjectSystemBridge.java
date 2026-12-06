package acceptance.bridge;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * מימוש זמני של הגשר (stub / proxy bridge).
 *
 * מאפשר לקמפל ולהריץ את הבדיקות לפני שהמערכת האמיתית נכתבה.
 * הוא מחזיר תשובות מוגדרות מראש לתרחישים שנבחרו, ושומר רק את המצב שהבדיקות הכינו.
 * הרצה מוצלחת מולו מאשרת את החיבור ואת תשתית הבדיקות בלבד, ולא את נכונות המערכת.
 */
public class ProxyProjectSystemBridge implements ProjectSystemBridge {

    private static final String STATUS_IN_REVIEW = "בבדיקה";

    private final Set<String> approvedProjects = new HashSet<>();
    private final Map<String, Boolean> students = new HashMap<>();
    private final Map<String, Integer> advisorLoad = new HashMap<>();
    private final Map<String, Set<String>> advisorAgreements = new HashMap<>();
    private final Map<String, String> issuedProjectCodes = new HashMap<>();
    private int nextCode = 1001;

    @Override
    public void reset() {
        approvedProjects.clear();
        students.clear();
        advisorLoad.clear();
        advisorAgreements.clear();
        issuedProjectCodes.clear();
        nextCode = 1001;
    }

    @Override
    public void seedApprovedProject(String projectId, String title) {
        approvedProjects.add(projectId);
    }

    @Override
    public void seedStudent(String studentId, boolean alreadyInProject) {
        students.put(studentId, alreadyInProject);
    }

    @Override
    public void seedAdvisor(String advisorName, int currentProjects, String... agreedProjectIds) {
        advisorLoad.put(advisorName, currentProjects);
        advisorAgreements.put(advisorName, new HashSet<>(List.of(agreedProjectIds)));
    }

    @Override
    public ProjectSubmissionResult addProject(ProjectProposal p) {
        // תשובה מוגדרת מראש: הצעה עם כל שדות החובה מקבלת קוד; הצעה חסרה נדחית.
        if (isBlank(p.name()) || isBlank(p.description()) || isBlank(p.estimatedHours())
                || isBlank(p.firstName()) || isBlank(p.lastName()) || isBlank(p.email())
                || isBlank(p.phone()) || isBlank(p.organization())) {
            return ProjectSubmissionResult.rejected("יש להשלים את שדות החובה");
        }
        String code = "PRJ-" + nextCode++;
        issuedProjectCodes.put(code, STATUS_IN_REVIEW);
        return ProjectSubmissionResult.accepted(code);
    }

    @Override
    public String getProjectStatus(String projectCode) {
        return issuedProjectCodes.get(projectCode);
    }

    @Override
    public RegistrationResult registerToProject(String projectId, List<String> studentIds, String advisorName) {
        // תשובות מוגדרות מראש לתרחישים שבבדיקות: סיבת הכישלון הראשונה שמתאימה לנתונים.
        if (!approvedProjects.contains(projectId)) {
            return RegistrationResult.failed("הפרויקט אינו מאושר לבחירה");
        }
        if (studentIds.isEmpty() || studentIds.size() > 2) {
            return RegistrationResult.failed("בפרויקט יכולים להשתתף שני סטודנטים לכל היותר");
        }
        for (String id : studentIds) {
            if (!students.containsKey(id)) {
                return RegistrationResult.failed("ת.ז. " + id + " אינה של סטודנט.ית בשנה ג'");
            }
            if (students.get(id)) {
                return RegistrationResult.failed("הסטודנט.ית " + id + " כבר רשום.ה לפרויקט אחר");
            }
        }
        if (!advisorAgreements.getOrDefault(advisorName, Set.of()).contains(projectId)) {
            return RegistrationResult.failed("המנחה לא הסכים.ה להנחות את הפרויקט");
        }
        if (advisorLoad.get(advisorName) >= 4) {
            return RegistrationResult.failed("המנחה כבר מנחה ארבעה פרויקטים");
        }
        return RegistrationResult.succeeded("ACC-" + projectId);
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
