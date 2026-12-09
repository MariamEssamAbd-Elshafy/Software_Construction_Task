import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 *
 * @author Ahmed Eid
 */
public final class UserManager {

    /** Student ID. */
    private static final String STUDENT_ID = "811979251";

    // Problem: magic numbers and strings were hard-coded. Fix: constants.
    // Problem: "max_login_attempts" had a bad name and was unused. Removed.
    /** Balance above which an account is GOLD. */
    private static final BigDecimal GOLD_LIMIT = BigDecimal.valueOf(5000L);
    /** Balance above which an account is SILVER. */
    private static final BigDecimal SILVER_LIMIT = BigDecimal.valueOf(1000L);
    /** Balance of the demo account. */
    private static final BigDecimal DEMO_BALANCE = BigDecimal.valueOf(6000L);
    /** Access level treated as high. */
    private static final int HIGH_ACCESS_LEVEL = 500;
    /** Administrator role name. */
    private static final String ADMIN_ROLE = "ADMIN";

    // Problem: "User_List" was not camelCase and not final.
    /** Processed accounts. */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Runs a small demo.
     *
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1",
                DEMO_BALANCE, HIGH_ACCESS_LEVEL, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Problem: "process_UserData" and "config_Path" broke naming style.
    // Problem: unused variable "Temp_Var" (removed).
    // Problem: one long method did too much. Fix: split into small methods.
    /**
     * Processes an account and adds it to the list.
     *
     * @param account the account to process
     * @param configPath path of the log count file
     */
    public void processUserData(final UserAccount account,
            final String configPath) {
        // Problem: a null account caused an unclear error later.
        Objects.requireNonNull(account, "account must not be null");
        assignTier(account);
        printAccountChecks(account);
        printLogCount(configPath);
        userList.add(account);
    }

    // Problem: if/else without braces is error-prone.
    private void assignTier(final UserAccount account) {
        if (account.getBalance().compareTo(GOLD_LIMIT) > 0) {
            account.setTier("GOLD");
        } else if (account.getBalance().compareTo(SILVER_LIMIT) > 0) {
            account.setTier("SILVER");
        }
    }

    private void printAccountChecks(final UserAccount account) {
        // Problem: == compares String references, not values.
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }
        // Problem: unboxing a null Integer throws NullPointerException.
        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }
        // Problem: email could be null before calling contains().
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }
    }

    // Problem: the reader was never closed. Fix: try-with-resources.
    // Problem: catching Exception hides bugs. Fix: catch expected ones.
    private void printLogCount(final String configPath) {
        Objects.requireNonNull(configPath, "configPath must not be null");
        Path path = Path.of(configPath);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            // An empty file gives null, reported as NumberFormatException.
            int count = Integer.parseInt(reader.readLine());
            System.out.println("Log count: " + count);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }
    }

    // Problem: callers could modify the internal list. Fix: read-only copy.
    /**
     * Returns the processed accounts.
     *
     * @return a read-only copy of the accounts
     */
    public List<UserAccount> getUsers() {
        return List.copyOf(userList);
    }

    // Problem: returning null forces callers to remember a check.
    /**
     * Finds a user by username.
     *
     * @param username name to search for
     * @return the account, if found
     */
    public Optional<UserAccount> findUser(final String username) {
        return userList.stream()
                .filter(user -> Objects.equals(user.getUsername(), username))
                .findFirst();
    }

    /**
     * Returns the student ID.
     *
     * @return the student ID
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /** A single user account. */
    public static final class UserAccount {
        /** Username. */
        private final String username;
        /** Role. */
        private final String role;
        // Problem: "userID" broke camelCase for abbreviations.
        /** User ID. */
        private final String userId;
        // Problem: double is inaccurate for money. Fix: BigDecimal.
        /** Balance. */
        private final BigDecimal balance;
        /** Tier. */
        private String tier;
        /** Access level. */
        private final Integer accessLevel;
        /** Email address. */
        private final String email;

        /**
         * Creates an account.
         *
         * @param name username
         * @param userRole role
         * @param id user ID
         * @param amount balance
         * @param level access level
         * @param mail email address
         */
        public UserAccount(final String name, final String userRole,
                final String id, final BigDecimal amount,
                final Integer level, final String mail) {
            username = name;
            role = userRole;
            userId = Objects.requireNonNull(id, "id must not be null");
            balance = Objects.requireNonNull(amount, "amount is required");
            accessLevel = level;
            email = mail;
        }

        /**
         * Gets the username.
         *
         * @return username
         */
        public String getUsername() {
            return username;
        }

        /**
         * Gets the role.
         *
         * @return role
         */
        public String getRole() {
            return role;
        }

        /**
         * Gets the user ID.
         *
         * @return user ID
         */
        public String getUserId() {
            return userId;
        }

        /**
         * Gets the balance.
         *
         * @return balance
         */
        public BigDecimal getBalance() {
            return balance;
        }

        /**
         * Gets the tier.
         *
         * @return tier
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
            tier = newTier;
        }

        /**
         * Gets the access level.
         *
         * @return access level
         */
        public Integer getAccessLevel() {
            return accessLevel;
        }

        /**
         * Gets the email address.
         *
         * @return email address
         */
        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserAccount)) {
                return false;
            }
            return userId.equals(((UserAccount) other).userId);
        }

        // Problem: equals() without hashCode() breaks HashMap and HashSet.
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }
}
