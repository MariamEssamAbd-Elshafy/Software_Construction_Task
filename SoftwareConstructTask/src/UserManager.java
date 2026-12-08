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

    private static final String STUDENT_ID = "812583729";

    // PROBLEM: constant name was max_login_attempts (must be UPPER_CASE).
    // It was also never used, so it is now exposed via getMaxLoginAttempts().
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // PROBLEM: magic numbers (5000, 1000, 500, 6000.0) were hard-coded,
    // replaced with named constants.
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final double DEMO_BALANCE = 6000.0;

    // PROBLEM: field name was User_List (must be camelCase).
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1",
                DEMO_BALANCE, HIGH_ACCESS_LEVEL, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // PROBLEM: method name was process_UserData and parameter was
    // config_Path (must be camelCase).
    public void processUserData(UserAccount account, String configPath) {

        // PROBLEM: unused local variable Temp_Var (bad name + never used),
        // removed.

        // PROBLEM: if/else without braces is error-prone, added braces.
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // PROBLEM: Strings were compared with == (compares references),
        // must use equals(). "ADMIN" is on the left to avoid NullPointerException.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // PROBLEM: accessLevel was an Integer (wrapper) compared with a magic
        // number, risking NullPointerException on unboxing. Now it is a
        // primitive int and compared with a named constant.
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // PROBLEM: getEmail() could be null, which would throw
        // NullPointerException. Added a null check.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // PROBLEM: BufferedReader was never closed (resource leak).
        // Fixed with try-with-resources.
        try (BufferedReader br = new BufferedReader(
                new FileReader(configPath))) {
            String line = br.readLine();
            // PROBLEM: line can be null if the file is empty.
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            } else {
                System.out.println("Log file is empty.");
            }
        // PROBLEM: catching generic Exception hid the real error and
        // swallowed it. Now catching specific exceptions and printing
        // the message.
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }

        userList.add(account);
    }

    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    // PROBLEM: returning the internal list exposed it to outside
    // modification (broken encapsulation). Now returns a read-only view.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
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
        private final String username;
        private final String role;
        private final String userID;
        private final double balance;
        private String tier;
        private final int accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userID,
                double balance, int accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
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

        public String getUserID() {
            return userID;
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

        public int getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            // PROBLEM: userID could be null, Objects.equals is null-safe.
            return Objects.equals(userID, that.userID);
        }

        // PROBLEM: equals() was overridden without hashCode(), which breaks
        // the contract (breaks HashMap/HashSet behavior). Added hashCode().
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}