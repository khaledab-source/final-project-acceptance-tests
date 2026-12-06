package acceptance.bridge;

import java.util.List;

/**
 * הגשר בין בדיקות הקבלה למערכת ניהול פרויקטי הגמר (Interface Bridge, השיטה השלישית).
 *
 * הממשק מגדיר רק את הפעולות העסקיות מסיפורי המשתמש ואת המידע שהבדיקות צריכות
 * כדי להכין מצב התחלתי ידוע. הוא לא מניח דבר על אופן המימוש של המערכת או על אופן החיבור אליה.
 */
public interface ProjectSystemBridge {

    // ---------- הכנת מצב המערכת לפני בדיקה (fixture) ----------

    /** מחזיר את המערכת למצב התחלתי ידוע: אין פרויקטים, אין מנחים ואין רישומים. */
    void reset();

    /** פרויקט שכבר אושר על ידי ראש חטיבת הפרויקטים ומתפרסם לבחירה. */
    void seedApprovedProject(String projectId, String title);

    /** סטודנט.ית בשנה ג'. alreadyInProject = האם הוא כבר רשום לפרויקט אחר השנה. */
    void seedStudent(String studentId, boolean alreadyInProject);

    /**
     * מנחה אקדמי.ת.
     * @param currentProjects    מספר הפרויקטים שהמנחה כבר מנחה
     * @param agreedProjectIds   פרויקטים שהמנחה הסכים להנחות בתרחיש
     */
    void seedAdvisor(String advisorName, int currentProjects, String... agreedProjectIds);

    // ---------- סיפור 1: הוספת פרויקט ----------

    /**
     * הוספת הצעת פרויקט ואישור הפרטים.
     * @return התוצאה הגלויה למציע: קוד פרויקט בהצלחה או הודעת שגיאה בדחייה
     */
    ProjectSubmissionResult addProject(ProjectProposal proposal);

    /** מצב הפרויקט לפי קוד: בבדיקה / מאושר / נדחה / בביצוע. null אם הקוד לא קיים. */
    String getProjectStatus(String projectCode);

    // ---------- סיפור 2: רישום לפרויקט ----------

    /** רישום לפרויקט עם ת.ז. של כל השותפים ושם המנחה האקדמי.ת. */
    RegistrationResult registerToProject(String projectId, List<String> studentIds, String advisorName);
}
