# בדיקות קבלה – מערכת ניהול פרויקטי גמר

עבודה 2 בקורס יסודות הנדסת תוכנה: בדיקות קבלה שנכתבו לפני שהמערכת קיימת.
החיבור למערכת נעשה בשיטת Interface Bridge.

## דרישות

- Java 17 ומעלה
- Maven 3.8 ומעלה (JUnit 5 יורד אוטומטית)

## הרצה

הרצה מול המימוש הזמני (stub), ברירת המחדל:

```bash
mvn test
```

בחירת הגשר למערכת האמיתית:

```bash
mvn test -Dbridge=real
```

בגרסה הנוכחית הגשר האמיתי טרם חובר, ולכן הפקודה תסתיים בשגיאה צפויה בשלב האתחול.

## מבנה

| קובץ | תפקיד |
| --- | --- |
| `src/test/java/acceptance/bridge/ProjectSystemBridge.java` | הממשק: הפעולות העסקיות והמידע שהבדיקות צריכות |
| `src/test/java/acceptance/bridge/ProxyProjectSystemBridge.java` | מימוש זמני (stub) עם תשובות מוגדרות מראש |
| `src/test/java/acceptance/bridge/RealProjectSystemBridge.java` | מקום החיבור למערכת האמיתית |
| `src/test/java/acceptance/bridge/ProjectProposal.java`, `ProjectSubmissionResult.java`, `RegistrationResult.java` | נתוני הקלט והתוצאות שעוברים בגשר |
| `src/test/java/acceptance/ProjectSystemAcceptanceTest.java` | מחלקת בסיס: בוחרת מימוש ומעבירה אליו את הפעולות |
| `src/test/java/acceptance/AddProjectStoryTest.java` | סיפור 1: הוספת פרויקט (בדיקות 1–2) |
| `src/test/java/acceptance/RegisterToProjectStoryTest.java` | סיפור 2: רישום לפרויקט (בדיקות 3–4) |

הצלחה מול ה-stub מאשרת רק את החיבור ואת תשתית הבדיקות, ולא את נכונות המערכת.
