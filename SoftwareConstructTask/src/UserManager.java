import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    // Student id
    private static final String STUDENT_ID = "811932678";

    // PROBLEM: constant was named max_login_attempts (Checkstyle naming violation).
    // Constants must be UPPER_SNAKE_CASE.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // PROBLEM: magic numbers (5000, 1000, 500, "ADMIN") were hard-coded in the logic.
    // Named constants make the meaning clear and easy to change.
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ROLE_ADMIN = "ADMIN";

    // PROBLEM: field was named User_List (Checkstyle naming violation).
    // Fields must be camelCase. Also made final since it is never reassigned.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ROLE_ADMIN, "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // PROBLEM: method process_UserData and parameter config_Path violated
    // Checkstyle naming. Methods and parameters must be camelCase.
    public void processUserData(UserAccount account, String configPath) {

        // PROBLEM: unused variable Temp_Var (dead code + bad name). Removed.

        // PROBLEM: if/else without braces is error-prone (adding a line later
        // silently breaks the logic). Always use braces.
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // PROBLEM: == on Strings compares references, not content, so it can be
        // false even for equal text. Use equals() with the literal first (null-safe).
        if (ROLE_ADMIN.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // PROBLEM: accessLevel was Integer (wrapper) compared with ==. That only
        // works for cached values (-128..127), so 500 would be false. Field is now
        // a primitive int, so == is safe.
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // PROBLEM: contains("@") is a weak email check (accepts "@" alone) and
        // throws NullPointerException if email is null.
        if (isValidEmail(account.getEmail())) {
            System.out.println("Valid email format.");
        }

        // PROBLEM: BufferedReader was never closed (resource leak).
        // try-with-resources closes it automatically.
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            // PROBLEM: readLine() returns null for an empty file, which made
            // parseInt crash. Check it first.
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
            // PROBLEM: catch (Exception e) swallowed every error and hid the cause.
            // Catch specific exceptions and report the message.
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }

        userList.add(account);
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    }

    // PROBLEM: returned the internal mutable list, so callers could modify it
    // (broken encapsulation). Return an unmodifiable view.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    // PROBLEM: returned null when not found, forcing callers to remember null
    // checks (NullPointerException risk). Return Optional instead.
    public Optional<UserAccount> findUser(String username) {
        for (UserAccount u : userList) {
            if (u.getUsername().equals(username)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private final String username;
        private final String role;
        private final String userID;
        private final double balance;
        // PROBLEM: tier was null by default (hidden NullPointerException risk).
        // Give it a default value.
        private String tier = "STANDARD";
        // PROBLEM: was Integer (see == comparison above).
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

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserID() { return userID; }
        public double getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public int getAccessLevel() { return accessLevel; }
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
            return userID.equals(that.userID);
        }

        // PROBLEM: equals() was overridden without hashCode(), which breaks the
        // Java contract and causes bugs in HashMap/HashSet. Override both.
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}
