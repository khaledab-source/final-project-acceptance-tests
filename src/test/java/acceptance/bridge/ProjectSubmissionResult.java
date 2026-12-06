package acceptance.bridge;

/** תוצאה גלויה למציע לאחר שליחת הצעת פרויקט. */
public record ProjectSubmissionResult(String projectCode, String failureReason) {

    public static ProjectSubmissionResult accepted(String code) {
        return new ProjectSubmissionResult(code, null);
    }

    public static ProjectSubmissionResult rejected(String reason) {
        return new ProjectSubmissionResult(null, reason);
    }
}
