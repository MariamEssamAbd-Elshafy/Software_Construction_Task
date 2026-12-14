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

    // Problem: constant was named "max_login_attempts" (Checkstyle ConstantName warning).
    // Fix: constants use UPPER_SNAKE_CASE.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers (5000, 1000, 500) were written directly inside the logic.
    // Fix: moved them into named constants so their meaning is clear and they change in one place.
    private static final BigDecimal GOLD_BALANCE_THRESHOLD = new BigDecimal("5000");
    private static final BigDecimal SILVER_BALANCE_THRESHOLD = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ADMIN_ROLE = "ADMIN";
    private static final String GOLD_TIER = "GOLD";
    private static final String SILVER_TIER = "SILVER";

    // Problem: field was named "User_List" (Checkstyle MemberName warning) and was not final.
    // Fix: renamed to camelCase "userList" and made it final since the reference never changes.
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
    // Problem: method was named "process_UserData" and parameter "config_Path" (Checkstyle
    // MethodName / ParameterName warnings).
    // Fix: renamed to camelCase "processUserData" and "configPath".
    public void processUserData(UserAccount account, String configPath) {
        // Problem: a null account would crash later with a NullPointerException.
        // Fix: fail fast with a clear message.
        Objects.requireNonNull(account, "account must not be null");

        // Problem: unused local variable "Temp_Var" (dead code + Checkstyle LocalVariableName warning).
        // Fix: removed it.

        // Problem: if/else without braces is error-prone (Checkstyle NeedBraces warning).
        // Fix: added braces to every branch.
        // Problem: balance was a double; floating point is inexact for money (e.g. 0.1 + 0.2).
        // Fix: balance is now a BigDecimal and compared with compareTo().
        if (account.getBalance().compareTo(GOLD_BALANCE_THRESHOLD) > 0) {
            account.setTier(GOLD_TIER);
        } else if (account.getBalance().compareTo(SILVER_BALANCE_THRESHOLD) > 0) {
            account.setTier(SILVER_TIER);
        }

        // Problem: Strings were compared with "==", which compares references, not content.
        // Fix: use equals(), called on the constant so a null role cannot throw a NullPointerException.
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: accessLevel is an Integer, and "==" on Integer objects compares references.
        // Values outside the Integer cache (-128..127) such as 500 are different objects,
        // so the check was false even when the value was 500.
        // Fix: compare by value with equals().
        if (Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Problem: getEmail().contains(...) throws a NullPointerException when the email is null.
        // Fix: check for null first.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem: the BufferedReader was never closed (resource leak).
        // Fix: try-with-resources closes it automatically.
        try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
            // Problem: readLine() returns null for an empty file and parseInt(null) throws.
            // Fix: check the line before parsing it.
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        // Problem: catching the generic Exception hides real bugs and the error details were lost.
        // Fix: catch only the expected exceptions and print the reason.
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
    // Problem: the internal list was returned directly, so callers could modify it from outside.
    // Fix: return an unmodifiable view.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Finds a user by username.
     *
     * @param username the username to search for
     * @return the user if found, otherwise an empty Optional
     */
    // Problem: returning null forces every caller to remember a null check (NullPointerException risk).
    // Fix: return Optional<UserAccount>.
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
    // Problem: MAX_LOGIN_ATTEMPTS was declared but never used (dead code).
    // Fix: exposed it through a getter so it is part of the class API.
    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    /**
     * A single user account.
     */
    public static class UserAccount {
        // Problem: fields that never change were not final.
        // Fix: made them final (only tier changes after construction).
        private final String username;
        private final String role;
        // Problem: "userID" breaks camelCase with two capital letters in a row
        // (Checkstyle AbbreviationAsWordInName warning).
        // Fix: renamed to "userId".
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
            // Problem: userId is used in equals() and hashCode(), so a null id would crash them.
            // Fix: reject a null id in the constructor.
            this.userId = Objects.requireNonNull(userId, "userId must not be null");
            this.username = username;
            this.role = role;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        // Problem: several statements on one line (Checkstyle OneStatementPerLine / LeftCurly warnings).
        // Fix: each getter now has its own normally formatted body.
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

        // Problem: equals() was overridden without hashCode(), which breaks the equals/hashCode
        // contract, so HashMap and HashSet would treat equal accounts as different.
        // Fix: added hashCode() based on the same field used in equals().
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }
}
