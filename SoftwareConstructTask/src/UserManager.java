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
public final class UserManager {

    /** Student identifier updated to actual student ID. */
    private static final String STUDENT_ID = "811969617";

    /**
     * Maximum allowed login attempts.
     * Problem: 'max_login_attempts' violated UPPER_SNAKE_CASE (ConstantName).
     */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    /**
     * Balance threshold for GOLD tier.
     * Problem: Magic numbers (5000, 1000, 500, 6000.0) were hardcoded.
     */
    private static final double GOLD_TIER_THRESHOLD = 5000.0;

    /** Balance threshold for SILVER tier. */
    private static final double SILVER_TIER_THRESHOLD = 1000.0;

    /** Access level threshold for high-level access. */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /** Demo balance used in main. */
    private static final double DEMO_BALANCE = 6000.0;

    /**
     * List of registered user accounts.
     * Problem: 'User_List' violated lowerCamelCase (MemberName).
     */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Application entry point for testing UserManager.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser",
                "ADMIN",
                "u1",
                DEMO_BALANCE,
                HIGH_ACCESS_LEVEL,
                "test@test.com"
        );

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    /**
     * Processes a user account, sets tier, checks access, and reads logs.
     *
     * <p>Problem: 'process_UserData' (MethodName) and 'config_Path'
     * (ParameterName) violated lowerCamelCase naming convention.
     *
     * @param account    the user account to process
     * @param configPath the path to the configuration/log file
     */
    public void processUserData(final UserAccount account,
                                final String configPath) {
        // Problem: No null check on 'account' could cause NullPointerException.
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        // Problem: 'int Temp_Var = 0;' was dead code (unused) and violated
        // lowerCamelCase (LocalVariableName). Removed it.

        // Problem: Missing braces '{}' (NeedBraces), magic numbers, and
        // missing 'else' left tier as null for balances <= 1000.
        if (account.getBalance() > GOLD_TIER_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_TIER_THRESHOLD) {
            account.setTier("SILVER");
        } else {
            account.setTier("STANDARD");
        }

        // Problem: '==' compared String references instead of content.
        // Fix: "ADMIN".equals(...) compares content and is null-safe.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: Unboxing a null Integer throws NPE, and '==' on boxed
        // Integers fails outside the [-128, 127] cache.
        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }

        // Problem: Calling .contains("@") on a null email throws NPE.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem:
        // 1. BufferedReader/FileReader were never closed (resource leak).
        // 2. No null checks on configPath or 'line' before parseInt.
        // 3. Catching generic 'Exception' hid specific errors.
        if (configPath != null && !configPath.isBlank()) {
            try (BufferedReader br = new BufferedReader(
                    new FileReader(configPath))) {
                String line = br.readLine();
                if (line != null) {
                    int count = Integer.parseInt(line.trim());
                    System.out.println("Log count: " + count);
                } else {
                    System.err.println("Log file is empty: " + configPath);
                }
            } catch (IOException e) {
                System.err.println("Error reading log file: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.err.println(
                        "Invalid number in log file: " + e.getMessage());
            }
        }

        userList.add(account);
    }

    /**
     * Returns an unmodifiable view of the user accounts list.
     *
     * <p>Problem: Returning 'User_List' directly broke encapsulation
     * (representation exposure), letting callers mutate internal state.
     *
     * @return unmodifiable list of user accounts
     */
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Finds a user account by username.
     *
     * @param username the username to search for
     * @return the matching UserAccount, or null if not found
     */
    public UserAccount findUser(final String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount u : userList) {
            // Problem: u.getUsername().equals() throws NPE if username is null.
            if (Objects.equals(u.getUsername(), username)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Returns the student ID.
     *
     * @return student ID string
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /**
     * Returns the maximum allowed login attempts.
     *
     * @return maximum login attempts
     */
    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    /**
     * Represents a user account with credentials, balance, tier, and access.
     */
    public static final class UserAccount {

        /** Username of the account. */
        private final String username;

        /** Role assigned to the account. */
        private final String role;

        /**
         * Unique user identifier.
         * Problem: Renamed 'userID' to 'userId' for camelCase consistency.
         */
        private final String userId;

        /** Account monetary balance. */
        private final double balance;

        /** Account tier (GOLD, SILVER, STANDARD). */
        private String tier;

        /** Numeric access level. */
        private final Integer accessLevel;

        /** Email address of the account holder. */
        private final String email;

        /**
         * Constructs a new UserAccount.
         *
         * @param accountUsername    the username
         * @param accountRole        the user role
         * @param accountUserId      the unique user ID
         * @param accountBalance     the initial balance
         * @param accountAccessLevel the access level
         * @param accountEmail       the email address
         */
        public UserAccount(final String accountUsername,
                           final String accountRole,
                           final String accountUserId,
                           final double accountBalance,
                           final Integer accountAccessLevel,
                           final String accountEmail) {
            this.username = accountUsername;
            this.role = accountRole;
            this.userId = accountUserId;
            this.balance = accountBalance;
            this.accessLevel = accountAccessLevel;
            this.email = accountEmail;
        }

        /**
         * Returns the username.
         *
         * @return username
         */
        public String getUsername() {
            return username;
        }

        /**
         * Returns the role.
         *
         * @return role
         */
        public String getRole() {
            return role;
        }

        /**
         * Returns the user ID.
         *
         * @return user ID
         */
        public String getUserId() {
            return userId;
        }

        /**
         * Returns the balance.
         *
         * @return balance
         */
        public double getBalance() {
            return balance;
        }

        /**
         * Returns the account tier.
         *
         * @return tier
         */
        public String getTier() {
            return tier;
        }

        /**
         * Updates the account tier.
         *
         * @param newTier the new tier value
         */
        public void setTier(final String newTier) {
            this.tier = newTier;
        }

        /**
         * Returns the access level.
         *
         * @return access level
         */
        public Integer getAccessLevel() {
            return accessLevel;
        }

        /**
         * Returns the email address.
         *
         * @return email
         */
        public String getEmail() {
            return email;
        }

        /**
         * Compares two UserAccount instances by userId.
         *
         * <p>Problem:
         * 1. Missing braces '{}' on if statements (NeedBraces).
         * 2. userID.equals() throws NPE if userID is null.
         * 3. equals() overridden without hashCode() (EqualsHashCode).
         *
         * @param o the object to compare with
         * @return true if both accounts have the same userId
         */
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return Objects.equals(userId, that.userId);
        }

        /**
         * Computes hash code consistent with equals().
         *
         * <p>Problem: Missing hashCode() violated the Java equals/hashCode
         * contract and breaks HashSet/HashMap behavior.
         *
         * @return hash code based on userId
         */
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
