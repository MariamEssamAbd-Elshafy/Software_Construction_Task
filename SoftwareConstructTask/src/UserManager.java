import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "812086788";

    // Problem: constant named "max_login_attempts" instead of UPPER_SNAKE_CASE
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers (5000, 1000, 500) and strings hard-coded inside the logic
    private static final BigDecimal GOLD_BALANCE_THRESHOLD = new BigDecimal("5000");
    private static final BigDecimal SILVER_BALANCE_THRESHOLD = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ADMIN_ROLE = "ADMIN";
    private static final String GOLD_TIER = "GOLD";
    private static final String SILVER_TIER = "SILVER";

    // Problem: field named "User_List" instead of camelCase, and not final
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Entry point used to run a quick demo of the manager.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1",
                new BigDecimal("6000.0"), HIGH_ACCESS_LEVEL, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    /**
     * Classifies the account, reads the log count from the config file and stores the account.
     *
     * @param account    the account to process
     * @param configPath path of the config file that holds the log count
     */
    // Problem: method "process_UserData" and parameter "config_Path" not in camelCase
    public void processUserData(UserAccount account, String configPath) {
        // Problem: null account was not checked and would cause NullPointerException
        Objects.requireNonNull(account, "account must not be null");

        // Problem: unused variable "Temp_Var" (dead code, bad name) was removed

        // Problem: if/else without braces, and double used for money (inexact)
        if (account.getBalance().compareTo(GOLD_BALANCE_THRESHOLD) > 0) {
            account.setTier(GOLD_TIER);
        } else if (account.getBalance().compareTo(SILVER_BALANCE_THRESHOLD) > 0) {
            account.setTier(SILVER_TIER);
        }

        // Problem: Strings compared with == instead of equals()
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: Integer compared with ==, fails for values outside cache (-128..127) like 500
        if (Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Problem: getEmail() not null-checked before calling contains()
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem: BufferedReader never closed (resource leak)
        try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
            // Problem: readLine() can return null and parseInt(null) throws
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        // Problem: catching generic Exception hid errors and lost the error details
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }

        userList.add(account);
    }

    /**
     * Returns all stored users.
     *
     * @return a read-only view of the users
     */
    // Problem: internal mutable list was returned directly
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Finds a user by username.
     *
     * @param username the username to search for
     * @return the user if found, otherwise an empty Optional
     */
    // Problem: returned null when user not found (NullPointerException risk)
    public Optional<UserAccount> findUser(String username) {
        for (UserAccount user : userList) {
            if (user.getUsername().equals(username)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    /**
     * Returns the student id.
     *
     * @return the student id
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /**
     * Returns the maximum allowed login attempts.
     *
     * @return the maximum login attempts
     */
    // Problem: MAX_LOGIN_ATTEMPTS was declared but never used
    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    /**
     * A single user account.
     */
    public static class UserAccount {
        // Problem: fields that never change were not final
        private final String username;
        private final String role;
        // Problem: field "userID" not in camelCase (abbreviation in capitals)
        private final String userId;
        private final BigDecimal balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        /**
         * Creates a user account.
         *
         * @param username    the username
         * @param role        the role, e.g. ADMIN
         * @param userId      the unique user id
         * @param balance     the account balance
         * @param accessLevel the access level
         * @param email       the email address
         */
        public UserAccount(String username, String role, String userId, BigDecimal balance,
                           Integer accessLevel, String email) {
            // Problem: null userId would crash equals() and hashCode()
            this.userId = Objects.requireNonNull(userId, "userId must not be null");
            this.username = username;
            this.role = role;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        // Problem: getters were written as multiple statements on one line
        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }

        public String getUserId() {
            return userId;
        }

        public BigDecimal getBalance() {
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

        // Problem: equals() was overridden without hashCode()
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }
}
