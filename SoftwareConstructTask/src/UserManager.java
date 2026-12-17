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


    private static final String STUDENT_ID = "812141131";

    // FIX (Checkstyle naming): constant "max_login_attempts" did not follow
    // UPPER_SNAKE_CASE for static final fields. Renamed to MAX_LOGIN_ATTEMPTS.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // FIX (magic numbers): 5000, 1000 and 500 were hard-coded inside the method
    // with no meaning. Moved them into named constants.
    private static final double GOLD_BALANCE_THRESHOLD = 5000;
    private static final double SILVER_BALANCE_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ADMIN_ROLE = "ADMIN";

    // FIX (Checkstyle naming): "User_List" did not follow camelCase for member
    // variables. Renamed to userList. Also made it final since it is never reassigned.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // FIX (Checkstyle naming): method "process_UserData" and parameter "config_Path"
    // did not follow camelCase. Renamed to processUserData and configPath.
    // FIX (long method smell): the method did too many unrelated things
    // (tier, role, access, email, file reading). Split it into small helper methods.
    public void processUserData(UserAccount account, String configPath) {
        // FIX: no null check on account, so a null argument caused a NullPointerException.
        if (account == null) {
            throw new IllegalArgumentException("account must not be null");
        }

        // FIX (dead code): "Temp_Var" was declared but never used (and had a bad name). Removed it.

        updateTier(account);
        checkRole(account);
        checkAccessLevel(account);
        checkEmail(account);
        readLogCount(configPath);

        userList.add(account);
    }

    private void updateTier(UserAccount account) {
        // FIX (style): if/else without braces is error-prone. Added braces.
        if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
            account.setTier("SILVER");
        }
    }

    private void checkRole(UserAccount account) {
        // FIX (pitfall): Strings were compared with ==, which compares references,
        // not content. Used equals(), with the constant first so it is null-safe.
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }
    }

    private void checkAccessLevel(UserAccount account) {
        // FIX (pitfall): accessLevel was an Integer wrapper. Comparing Integer objects
        // with == only works for cached values (-128..127), and unboxing a null Integer
        // throws NullPointerException. Changed the field to primitive int.
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }
    }

    private void checkEmail(UserAccount account) {
        // FIX (pitfall): calling contains() on a null email threw NullPointerException.
        // Added a null check.
        String email = account.getEmail();
        if (email != null && email.contains("@")) {
            System.out.println("Valid email format.");
        }
    }

    private void readLogCount(String configPath) {
        // FIX (pitfall): the BufferedReader was never closed (resource leak).
        // Used try-with-resources so it is closed automatically.
        try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
            // FIX: readLine() returns null for an empty file, and parseInt(null) fails.
            if (line == null) {
                System.out.println("Log file is empty.");
                return;
            }
            int count = Integer.parseInt(line.trim());
            System.out.println("Log count: " + count);
            // FIX (pitfall): catching the generic Exception hid the real cause of the error.
            // Catch the specific exceptions and print the actual message.
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }
    }

    public List<UserAccount> getUsers() {
        // FIX (pitfall): returning the internal list let callers modify it from outside
        // (broken encapsulation). Return a read-only view instead.
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        for (UserAccount u : userList) {
            // FIX: u.getUsername().equals(...) threw NullPointerException if a stored
            // username was null. Objects.equals is null-safe.
            if (Objects.equals(u.getUsername(), username)) {
                return u;
            }
        }
        return null;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    public static class UserAccount {
        // FIX: fields that never change after construction are now final.
        private final String username;
        private final String role;

        // FIX (Checkstyle naming): "userID" breaks the abbreviation rule
        // (too many capital letters in a row). Renamed to userId.
        private final String userId;
        private final double balance;
        private String tier;
        // FIX: changed from Integer to int (see checkAccessLevel).
        private final int accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userId, double balance,
                           int accessLevel, String email) {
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
            // FIX: userId.equals(...) threw NullPointerException if userId was null.
            return Objects.equals(userId, that.userId);
        }

        // FIX (pitfall): equals() was overridden without hashCode(). This breaks the
        // equals/hashCode contract, so HashSet and HashMap behave incorrectly.
        @Override
        public int hashCode() {
            return Objects.hashCode(userId);
        }
    }
}
