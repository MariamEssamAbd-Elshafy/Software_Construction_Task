import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class UserManager {

    private static final String STUDENT_ID = "811975404";

    // الاسم ده كان مكتوب small وهو constant فخليته capital
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // كان فيه أرقام مرمية في الكود كده فحطيتها في constants
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ADMIN_ROLE = "ADMIN";

    // الاسم كان User_List فظبطته وخليته final
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // ظبطت الأسامي ومسحت Temp_Var عشان مكناش بنستخدمه خالص
    // والـ method كانت بتعمل كل حاجة لوحدها فقسمتها
    public void processUserData(UserAccount account, String configPath) {
        updateTier(account);
        printAccountInfo(account);
        printLogCount(configPath);
        userList.add(account);
    }

    private void updateTier(UserAccount account) {
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }
    }

    private void printAccountInfo(UserAccount account) {
        // هنا == مش بتقارن الكلام نفسه، عشان كده استخدمت equals
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // لو الـ level طلع null البرنامج كان هيضرب
        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }

        // لازم أتأكد إن الإيميل مش null الأول
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }
    }

    private void printLogCount(String configPath) {
        // الملف كان بيفضل مفتوح ومش بيتقفل، كده بيتقفل لوحده
        try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
            int count = Integer.parseInt(reader.readLine());
            System.out.println("Log count: " + count);
            // بدل ما أمسك أي Exception وخلاص، حددت النوع وطبعت إيه اللي حصل
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }
    }

    public List<UserAccount> getUsers() {
        // عشان محدش من بره يلعب في الليستة
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        for (UserAccount u : userList) {
            // كده لو الاسم null مش هيحصل error
            if (Objects.equals(u.getUsername(), username)) {
                return u;
            }
        }
        return null;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private final String username;
        private final String role;
        private final String userID;
        private final double balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userID,
                           double balance, Integer accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserID() { return userID; }
        public double getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public Integer getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            // ونفس الكلام هنا لو الـ userID بـ null
            return Objects.equals(userID, that.userID);
        }

        // كان عامل equals من غير hashCode وده بيبوظ الـ HashMap والـ HashSet
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}