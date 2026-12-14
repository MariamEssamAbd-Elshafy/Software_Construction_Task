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

    /** The student id. */
    private static final String STUDENT_ID = "812086788";

    // Problem: constant named "max_login_attempts", not UPPER_SNAKE_CASE
    /** Maximum allowed login attempts. */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers and strings were hard-coded inside the logic
    /** Balance above which an account is GOLD. */
    private static final BigDecimal GOLD_LIMIT = new BigDecimal("5000");

    /** Balance above which an account is SILVER. */
    private static final BigDecimal SILVER_LIMIT = new BigDecimal("1000");

    /** Access level that counts as high access. */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /** Admin role name. */
    private static final String ADMIN_ROLE = "ADMIN";

    /** Gold tier name. */
    private static final String GOLD_TIER = "GOLD";

    /** Silver tier name. */
    private static final String SILVER_TIER = "SILVER";

    // Problem: field named "User_List" instead of camelCase, and not final
    /** All stored users. */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Entry point used to run a quick demo of the manager.
     *
     * @param args command line arguments (not used)
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1",
                new BigDecimal("6000.0"), HIGH_ACCESS_LEVEL,
                "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Problem: "process_UserData" and "config_Path" were not camelCase
    /**
     * Sets the account tier, reads the log count and stores the account.
     *
     * @param account    the account to process
     * @param configPath path of the config file that holds the log count
     */
    public void processUserData(final UserAccount account,
                                final String configPath) {
        // Problem: null account was not checked (NullPointerException)
        Objects.requireNonNull(account, "account must not be null");

        // Problem: unused variable "Temp_Var" (dead code) was removed

        // Problem: if/else without braces, and double used for money
        if (account.getBalance().compareTo(GOLD_LIMIT) > 0) {
            account.setTier(GOLD_TIER);
        } else if (account.getBalance().compareTo(SILVER_LIMIT) > 0) {
            account.setTier(SILVER_TIER);
        }

        // Problem: Strings compared with == instead of equals()
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: Integer compared with ==, fails for 500 (outside cache)
        if (Integer.valueOf(HIGH_ACCESS_LEVEL)
                .equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Problem: getEmail() was not null-checked before contains()
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem: BufferedReader was never closed (resource leak)
        // Problem: generic Exception was caught and its details were lost
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
            // Problem: readLine() can return null and parseInt(null) throws
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException e) {
            System.out.println("Error reading log file: "
                    + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file has no valid number: "
                    + e.getMessage());
        }

        userList.add(account);
    }

    // Problem: the internal mutable list was returned directly
    /**
     * Returns all stored users.
     *
     * @return a read-only view of the users
     */
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    // Problem: returned null when the user was not found
    /**
     * Finds a user by username.
     *
     * @param username the username to search for
     * @return the user if found, otherwise an empty Optional
     */
    public Optional<UserAccount> findUser(final String username) {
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

    // Problem: MAX_LOGIN_ATTEMPTS was declared but never used
    /**
     * Returns the maximum allowed login attempts.
     *
     * @return the maximum login attempts
     */
    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    /**
     * A single user account.
     */
    public static final class UserAccount {
        // Problem: fields that never change were not final
        /** The username. */
        private final String username;

        /** The role, e.g. ADMIN. */
        private final String role;

        // Problem: field "userID" was not camelCase
        /** The unique user id. */
        private final String userId;

        /** The account balance. */
        private final BigDecimal balance;

        /** The account tier, e.g. GOLD. */
        private String tier;

        /** The access level. */
        private final Integer accessLevel;

        /** The email address. */
        private final String email;

        /**
         * Creates a user account.
         *
         * @param name         the username
         * @param userRole     the role, e.g. ADMIN
         * @param id           the unique user id
         * @param amount       the account balance
         * @param level        the access level
         * @param emailAddress the email address
         */
        public UserAccount(final String name, final String userRole,
                           final String id, final BigDecimal amount,
                           final Integer level, final String emailAddress) {
            // Problem: a null userId would crash equals() and hashCode()
            this.userId = Objects.requireNonNull(id, "id must not be null");
            this.username = name;
            this.role = userRole;
            this.balance = amount;
            this.accessLevel = level;
            this.email = emailAddress;
        }

        // Problem: getters were written as many statements on one line
        /**
         * Returns the username.
         *
         * @return the username
         */
        public String getUsername() {
            return username;
        }

        /**
         * Returns the role.
         *
         * @return the role
         */
        public String getRole() {
            return role;
        }

        /**
         * Returns the user id.
         *
         * @return the user id
         */
        public String getUserId() {
            return userId;
        }

        /**
         * Returns the balance.
         *
         * @return the balance
         */
        public BigDecimal getBalance() {
            return balance;
        }

        /**
         * Returns the tier.
         *
         * @return the tier
         */
        public String getTier() {
            return tier;
        }

        /**
         * Sets the tier.
         *
         * @param newTier the new tier
         */
        public void setTier(final String newTier) {
            this.tier = newTier;
        }

        /**
         * Returns the access level.
         *
         * @return the access level
         */
        public Integer getAccessLevel() {
            return accessLevel;
        }

        /**
         * Returns the email.
         *
         * @return the email
         */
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

        // Problem: equals() was overridden without hashCode()
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }
}
