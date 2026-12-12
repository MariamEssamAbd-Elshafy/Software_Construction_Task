import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "811979655";

    // Problem: constant name was not UPPER_SNAKE_CASE and it was never used.
    // Renamed and now used in isLoginAllowed().
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers were hard-coded in the conditions. Extracted into
    // named constants.
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;

    // Problem: field name "User_List" violated camelCase naming. Renamed to
    // userList.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Login allowed: " + manager.isLoginAllowed(2));
        System.out.println("Code finished running.");
    }

    // Problem: method and parameter names (process_UserData, config_Path) violated
    // camelCase.
    public void processUserData(UserAccount account, String configPath) {

        // Problem: unused local variable "Temp_Var" (also bad name). Removed.

        // Problem: missing braces on if/else are error-prone. Added braces.
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // Problem: used == to compare Strings (compares references, not content). Fixed
        // using equals().
        // Constant on the left also avoids NullPointerException.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: used == on Integer objects (compares references; fails outside the
        // -128..127 cache).
        // Fixed using Objects.equals().
        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }

        // Problem: getEmail() could be null -> NullPointerException. Added a null
        // check.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem: BufferedReader was never closed (resource leak). Fixed with
        // try-with-resources.
        // Problem: catch (Exception e) swallowed everything silently. Now catching
        // specific exceptions.
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            // Problem: line can be null if the file is empty -> NPE/NumberFormatException.
            // Added check.
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }

        userList.add(account);
    }

    // Problem: MAX_LOGIN_ATTEMPTS was declared but never used (unused field
    // warning).
    // Fixed by using it here to validate the number of login attempts.
    public boolean isLoginAllowed(int attempts) {
        return attempts < MAX_LOGIN_ATTEMPTS;
    }

    public List<UserAccount> getUsers() {
        // Problem: returning the internal mutable list breaks encapsulation. Return an
        // unmodifiable copy.
        return List.copyOf(userList);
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
        // Problem: name "userID" had consecutive capital letters, violating camelCase.
        // Renamed to userId.
        private final String userId;
        private final double balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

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

        // Problem: method name "getUserID" had consecutive capital letters, violating
        // camelCase. Renamed to getUserId.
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

        // Problem: equals() was overridden without hashCode(), breaking the
        // equals/hashCode contract
        // (breaks HashMap/HashSet behavior). Added hashCode() based on the same field.
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}