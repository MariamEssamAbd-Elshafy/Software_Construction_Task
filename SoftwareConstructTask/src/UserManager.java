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
public final class UserManager {

    // FIX: STUDENT_ID was a placeholder, it must be the student's real id.
    private static final String STUDENT_ID = "811964757";

    // FIX (naming): 'max_login_attempts' is a constant, so it must be
    // UPPER_SNAKE_CASE -> MAX_LOGIN_ATTEMPTS (Checkstyle ConstantName).
    // NOTE: it was also never used (dead code); it is now used in isLockedOut().
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // FIX (magic numbers): bare literals 5000 / 1000 / 500 were unexplained.
    // They are now named constants.
    private static final BigDecimal GOLD_THRESHOLD = new BigDecimal("5000");
    private static final BigDecimal SILVER_THRESHOLD = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;

    // FIX (magic strings): repeated string literals replaced with constants.
    private static final String ROLE_ADMIN = "ADMIN";
    private static final String TIER_GOLD = "GOLD";
    private static final String TIER_SILVER = "SILVER";
    private static final String TIER_STANDARD = "STANDARD";

    // FIX (naming): 'User_List' -> 'userList' (Checkstyle MemberName).
    // FIX: field is final because the reference never changes.
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Entry point used to demonstrate the class.
     *
     * @param args command line arguments (unused)
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ROLE_ADMIN, "u1",
                new BigDecimal("6000.00"), 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // FIX (naming): 'process_UserData' -> 'processUserData' (MethodName) and
    // 'config_Path' -> 'configPath' (ParameterName).
    // FIX (code smell - long method / does too much): the original method did
    // tiering, role checks, email validation and file reading all in one place.
    // It is split into small single-purpose methods.
    /**
     * Processes an account: assigns a tier, prints access info, reads the
     * log count from a config file and stores the account.
     *
     * @param account    the account to process
     * @param configPath path of the config file containing the log count
     */
    public void processUserData(final UserAccount account,
                                final String configPath) {
        // FIX (missing null check): a null account caused a NullPointerException.
        Objects.requireNonNull(account, "account must not be null");

        // FIX (naming + dead code): 'Temp_Var' was an unused local variable
        // with an invalid name; it has been removed.

        assignTier(account);

        // FIX (string comparison pitfall): '==' compares references, not
        // contents, so it can be false for equal strings. Use equals(), with
        // the literal first so it is also null-safe.
        if (ROLE_ADMIN.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // FIX (Integer comparison pitfall): 'Integer == int' unboxes and throws
        // NullPointerException when null (and Integer == Integer compares
        // references). accessLevel is now a primitive int.
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        if (isValidEmail(account.getEmail())) {
            System.out.println("Valid email format.");
        }

        readLogCount(configPath);

        userList.add(account);
    }

    // FIX (missing braces): the original if / else-if had no braces, which is
    // error-prone (easy to add a line that is not part of the branch).
    // FIX (logic gap): tier stayed null for balances <= 1000; now has a default.
    // FIX (double for money): comparisons use BigDecimal.
    private void assignTier(final UserAccount account) {
        if (account.getBalance().compareTo(GOLD_THRESHOLD) > 0) {
            account.setTier(TIER_GOLD);
        } else if (account.getBalance().compareTo(SILVER_THRESHOLD) > 0) {
            account.setTier(TIER_SILVER);
        } else {
            account.setTier(TIER_STANDARD);
        }
    }

    // FIX (weak validation / NPE): contains("@") alone accepts "@" and throws
    // NullPointerException when email is null. Check null and basic structure.
    private boolean isValidEmail(final String email) {
        if (email == null) {
            return false;
        }
        int at = email.indexOf('@');
        return at > 0 && at == email.lastIndexOf('@')
                && email.indexOf('.', at) > at + 1
                && !email.endsWith(".");
    }

    // FIX (resource leak): the BufferedReader was never closed. Use
    // try-with-resources so it is always closed, even on exceptions.
    // FIX (catching generic Exception): catching 'Exception' hides unrelated
    // bugs. Catch only the specific expected exceptions.
    // FIX (null line): readLine() returns null on an empty file, which made
    // Integer.parseInt throw; this case is now handled.
    private void readLogCount(final String configPath) {
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            if (line == null) {
                System.out.println("Log file is empty.");
                return;
            }
            int count = Integer.parseInt(line.trim());
            System.out.println("Log count: " + count);
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number.");
        }
    }

    // FIX (MAX_LOGIN_ATTEMPTS was unused): gives the constant a real purpose.
    /**
     * Checks whether the number of failed attempts reached the limit.
     *
     * @param failedAttempts number of failed login attempts
     * @return true if the account should be locked
     */
    public boolean isLockedOut(final int failedAttempts) {
        return failedAttempts >= MAX_LOGIN_ATTEMPTS;
    }

    // FIX (exposing internal state): returning the internal mutable list lets
    // callers modify it behind the class's back. Return an unmodifiable view.
    /**
     * Returns the registered users.
     *
     * @return read-only list of users
     */
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    // FIX (returning null): callers could forget to check and hit an NPE.
    // Return Optional to make "not found" explicit.
    /**
     * Finds a user by username.
     *
     * @param username the username to look for
     * @return the matching account, or empty if none exists
     */
    public Optional<UserAccount> findUser(final String username) {
        for (UserAccount u : userList) {
            if (u.getUsername().equals(username)) {
                return Optional.of(u);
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
     * A single user account.
     */
    public static final class UserAccount {
        private final String username;
        private final String role;

        // FIX (naming): 'userID' -> 'userId' (Google AbbreviationAsWordInName).
        private final String userId;
        // FIX (double for money): double has rounding errors; use BigDecimal.
        private final BigDecimal balance;
        private String tier;
        // FIX (Integer wrapper): primitive int avoids null / '==' pitfalls.
        private final int accessLevel;
        private final String email;

        /**
         * Creates a user account.
         *
         * @param username    the username
         * @param role        the role, e.g. ADMIN
         * @param userId      the unique id
         * @param balance     the account balance
         * @param accessLevel the access level
         * @param email       the email address
         */
        public UserAccount(final String username, final String role,
                           final String userId, final BigDecimal balance,
                           final int accessLevel, final String email) {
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

        public BigDecimal getBalance() {
            return balance;
        }

        public String getTier() {
            return tier;
        }

        public void setTier(final String tier) {
            this.tier = tier;
        }

        public int getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return userId.equals(that.userId);
        }

        // FIX (equals without hashCode): overriding equals() without hashCode()
        // breaks the contract and causes bugs in HashMap / HashSet.
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
