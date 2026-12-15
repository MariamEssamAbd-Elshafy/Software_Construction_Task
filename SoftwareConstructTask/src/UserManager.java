import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages user accounts, access levels, and system logs.
 *
 * @author Hussain Wael
 */
public class UserManager {


    // غيرت الـ ID للـ ID بتاعي
    private static final String STUDENT_ID = "8812086901";

    // كان اسمه max_login_attempts والثوابت المفروض تتكتب كابيتال
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // الأرقام دي كانت مكتوبة جوه الكود على طول (magic numbers) فطلعتها في ثوابت
    private static final double GOLD_BALANCE = 5000;
    private static final double SILVER_BALANCE = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;

    // كان اسمه User_List
    private List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // الاسم كان process_UserData و config_Path وغيرتهم لـ camelCase
    public void processUserData(UserAccount account, String configPath) {

        // مسحت Temp_Var لأنه مش مستخدم خالص

        // ضفت أقواس للـ if و else if
        if (account.getBalance() > GOLD_BALANCE) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_BALANCE) {
            account.setTier("SILVER");
        }

        // المشكلة: == مع الـ String بتقارن الـ reference مش القيمة، فاستخدمت equals
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // المشكلة: Integer == 500 بترجع false لأن الكاش بتاع Integer من -128 لـ 127 بس
        if (account.getAccessLevel().equals(HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }

        // لو الإيميل null هيضرب NullPointerException
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // المشكلة: الـ reader مكانش بيتقفل (resource leak) فاستخدمت try-with-resources
        // و catch (Exception e) كانت بتمسك أي error وتخبيه، فخليتها على الأخطاء المتوقعة بس
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            int count = Integer.parseInt(line);
            System.out.println("Log count: " + count);
        } catch (IOException | NumberFormatException e) {
            // الرسالة كانت بتقول log file والملف اللي بيتقري هو config
            System.out.println("Error reading config file.");
        }

        userList.add(account);
    }

    public List<UserAccount> getUsers() {
        // كانت بترجع الليست الأصلية فأي حد بره يقدر يعدل فيها، فبرجع نسخة
        return new ArrayList<>(userList);
    }

    public UserAccount findUser(String username) {
        for (UserAccount u : userList) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private String username;
        private String role;

        private String userId; // كان اسمه userID
        private double balance;
        private String tier;
        private Integer accessLevel;
        private String email;

        public UserAccount(String username, String role, String userId, double balance, Integer accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userId = userId;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserId() { return userId; }
        public double getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public Integer getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object o) {
            // ضفت أقواس للـ if
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return userId.equals(that.userId);
        }

        // المشكلة: كان عامل override لـ equals من غير hashCode وده بيبوظ HashMap و HashSet
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }
}