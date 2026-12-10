import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "811932247";

    // Problem: constant name was max_login_attempts (naming style); constants must be UPPER_CASE
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers (5000, 1000, 500) were hard-coded in the logic; moved to named constants
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;

    // Problem: field name was User_List (naming style); fields must be lowerCamelCase
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Problem: method name process_UserData and parameter config_Path used underscores
    // (naming style); also the method did too many things (long method / code smell),
    // so it is split into small helper methods.
    public void processUserData(UserAccount account, String configPath) {
        // Problem: unused local variable Temp_Var (dead code + bad name); removed

        assignTier(account);
        checkRole(account);
        checkAccessLevel(account);
        checkEmail(account);
        readLogCount(configPath);

        userList.add(account);
    }

    private void assignTier(UserAccount account) {
        // Problem: if/else without braces is error-prone (code smell); added braces
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }
    }

    private void checkRole(UserAccount account) {
        // Problem: Strings were compared with == (compares references, not content);
        // use equals(), with the literal first to avoid NullPointerException
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }
    }

    private void checkAccessLevel(UserAccount account) {
        // Problem: accessLevel was an Integer (wrapper) compared with ==; wrapper objects
        // should not be compared with == (only works by accident for small cached values).
        // Fixed by making accessLevel a primitive int.
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }
    }

    private void checkEmail(UserAccount account) {
        // Problem: getEmail() could be null, which would throw NullPointerException; added null check
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }
    }

    private void readLogCount(String configPath) {
        // Problem: BufferedReader was never closed (resource leak);
        // fixed with try-with-resources so it is closed automatically
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            int count = Integer.parseInt(line);
            System.out.println("Log count: " + count);
        // Problem: catch (Exception e) swallowed every error with no details;
        // now catch specific exceptions and print the real reason
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }
    }

    public List<UserAccount> getUsers() {
        // Problem: returned the internal mutable list (breaks encapsulation);
        // now return a read-only view
        return Collections.unmodifiableList(userList);
    }

    // Problem: method returned null when the user was not found, which forces callers to
    // remember null checks (NullPointerException risk); now returns Optional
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
        // Problem: userID and getUserID broke the naming style (consecutive capitals);
        // renamed to userId and getUserId
        private final String userId;
        private final double balance;
        private String tier;
        // Problem: Integer wrapper was used without need (can be null, and == pitfall); use int
        private final int accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userId,
                           double balance, int accessLevel, String email) {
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
            return userId.equals(that.userId);
        }

        // Problem: equals() was overridden without hashCode(); this breaks the Java contract
        // (equal objects must have equal hash codes) and causes bugs in HashMap/HashSet
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }
}