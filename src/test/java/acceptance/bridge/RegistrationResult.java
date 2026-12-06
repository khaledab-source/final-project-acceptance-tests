package acceptance.bridge;

/**
 * תוצאת ניסיון רישום לפרויקט.
 * בהצלחה: accessCode מכיל את קוד הגישה לאתר הפרויקט.
 * בכישלון: failureReason מכיל את סיבת הכישלון שהמערכת מציגה.
 */
public record RegistrationResult(boolean success, String accessCode, String failureReason) {

    public static RegistrationResult succeeded(String accessCode) {
        return new RegistrationResult(true, accessCode, null);
    }

    public static RegistrationResult failed(String reason) {
        return new RegistrationResult(false, null, reason);
    }
}
