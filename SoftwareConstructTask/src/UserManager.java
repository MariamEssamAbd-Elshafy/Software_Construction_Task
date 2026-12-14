import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "812579847";

    // Fix: Renamed constant from max_login_attempts to UPPER_SNAKE_CASE to follow Java naming conventions.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Fix: Extracted magic numbers into named constants for better readability and maintainability.
    private static final double GOLD_TIER_THRESHOLD = 5000.0;
    private static final double SILVER_TIER_THRESHOLD = 1000.0;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final double SAMPLE_INITIAL_BALANCE = 6000.0;

    // Fix: Renamed field from User_List to camelCase (userList) to follow Java naming conventions and made it final.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser", "ADMIN", "u1", SAMPLE_INITIAL_BALANCE, HIGH_ACCESS_LEVEL, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Fix: Renamed method (process_UserData -> processUserData) and parameter (config_Path -> configPath) to camelCase.
    public void processUserData(UserAccount account, String configPath) {
        // Fix: Added null check for account to prevent NullPointerException.
        if (account == null) {
            return;
        }

        // Fix: Removed unused local variable Temp_Var (dead code that also violated camelCase naming).

        // Fix: Added curly braces to if/else-if statements and replaced magic numbers with constants.
        if (account.getBalance() > GOLD_TIER_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // Fix: Used .equals() instead of == for String comparison because == compares references, not values, and this avoids NPE.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Fix: Used null-safe .equals() for Integer comparison to avoid NullPointerException on auto-unboxing and Integer cache pitfalls.
        if (Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Fix: Added null check before calling contains("@") on email to avoid NullPointerException.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Fix: Used try-with-resources to close BufferedReader (fixes resource leak), checked for null path/line,
        // and caught specific exceptions instead of catching generic Exception.
        if (configPath != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
                String line = br.readLine();
                if (line != null) {
                    int count = Integer.parseInt(line.trim());
                    System.out.println("Log count: " + count);
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Error reading log file: " + e.getMessage());
            }
        }

        userList.add(account);
    }

    // Fix: Returned an unmodifiable list instead of exposing the internal mutable userList directly.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        for (UserAccount u : userList) {
            // Fix: Used Objects.equals() to safely compare usernames and prevent NullPointerException.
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
        private String username;
        private String role;

        // Fix: Renamed userID to userId to follow camelCase and avoid consecutive uppercase letters warning.
        private String userId;
        private double balance;
        private String tier;
        private Integer accessLevel;
        private String email;

        public UserAccount(String username, String role, String userId,
                           double balance, Integer accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userId = userId;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }

        // Fix: Renamed getUserID() to getUserId() to match userId and follow Checkstyle naming conventions.
        public String getUserId() {
            return userId;
        }

        public double getBalance() {
            return balance;
        }

        public String getTier() {
            return tier;
        }

        public void setTier(String tier) {
            this.tier = tier;
        }

        public Integer getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        // Fix: Added braces to if statements and used Objects.equals() to avoid NullPointerException if userId is null.
        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return Objects.equals(userId, that.userId);
        }

        // Fix: Overrode hashCode() because equals() was overridden without hashCode(), breaking the equals/hashCode contract.
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
