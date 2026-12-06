package acceptance.bridge;

/** פרטי הצעת פרויקט כפי שהם מופיעים בסיפור המשתמש "הוספת פרויקט". */
public record ProjectProposal(
        String name,
        String description,
        String estimatedHours,
        String firstName,
        String lastName,
        String email,
        String phone,
        String organization) {
}
