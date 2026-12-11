import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    /** The student's university identification number. */
    private static final String STUDENT_ID = "812583842";

    /** Initial balance for the demonstration account. */
    private static final double DEMO_BALANCE = 6000.0;

    /** Balance threshold for gold membership. */
    private static final double GOLD_THRESHOLD = 5000.0;

    /** Balance threshold for silver membership. */
    private static final double SILVER_THRESHOLD = 1000.0;

    /** Required access level for high-level access. */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /** Stores registered user accounts. */
    private final List<UserAccount> userList = new ArrayList<>();


    /**
     * Starts the program and processes a demonstration account.
     *
     * @param args the command-line arguments
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser",
         "ADMIN", "u1", DEMO_BALANCE, HIGH_ACCESS_LEVEL, "test@test.com");
        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }


    /**
     * Processes an account, updates its tier, and reads system logs.
     *
     * @param account the user account to process
     * @param configPath the configuration file path
     */
    public void processUserData(final UserAccount account,
         final String configPath) {
        Objects.requireNonNull(account, "Account must not be null");
       account.updateTier();
        printAccountStatus(account);
        readLogCount(configPath);
        userList.add(account);
    }


    /**
     * Prints the account status messages.
     *
     * @param account the account to inspect
     */
    private void printAccountStatus(final UserAccount account) {
        if (account.isAdmin()) {
            System.out.println("Admin logged in.");
        }
        if (account.hasHighAccess()) {
            System.out.println("High level access granted.");
        }
        if (account.hasValidEmail()) {
            System.out.println("Valid email format.");
        }
    }


    /**
     * Reads the first line of the log file as an integer.
     *
     * @param configPath the configuration file path
     */
    private void readLogCount(final String configPath) {
        // FIX: Validate the file path instead of dereferencing a null value.
        if (configPath == null || configPath.isBlank()) {
            System.out.println("Error reading log file.");
            return;
        }

        try (BufferedReader reader =
            new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
           if (line == null) {
                System.out.println("Error reading log file.");
                return;
            }
            int count = Integer.parseInt(line.trim());
            System.out.println("Log count: " + count);
        } catch (IOException | NumberFormatException e) {
          System.out.println("Error reading log file.");
        }
    }

    /**
     * Returns a defensive copy of the list of registered accounts.
     *
     * @return a shallow copy of the user list
     */
    public List<UserAccount> getUsers() {
       return new ArrayList<>(userList);
    }


     /**
     * Finds the first account with the given username.
     *
     * @param username the username to find
     * @return the matching account or an empty Optional
     */
    public Optional<UserAccount> findUser(final String username) {
        for (UserAccount user : userList) {
            // FIX: Compare values safely even if the search argument is null.
            if (Objects.equals(user.getUsername(), username)) {
                return Optional.of(user);
            }
        }
         return Optional.empty();
    }

    /**
     * Returns the student identification number.
     *
     * @return the student's university ID
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /** Represents a user account. */
    public static final class UserAccount {
         /** The account username. */
        private final String username;

        /** The account role. */
        private final String role;
        /** The user identifier. */
        private final String userId;
         /** The account balance. */
        private final double balance;
        /** The membership tier, which can be updated. */
        private String tier;
        /** The account access level. */
        private final Integer accessLevel;
        /** The account email address. */
        private final String email;

        /**
         * Creates a user account.
         *
         * @param accountUsername the username
         * @param accountRole the account role
         * @param accountId the user identifier
         * @param accountBalance the account balance
         * @param accountAccessLevel the access level
         * @param accountEmail the email address
         */
        public UserAccount(final String accountUsername,
            final String accountRole, final String accountId,
            final double accountBalance, final Integer accountAccessLevel,
            final String accountEmail) {
            username = Objects.requireNonNull(accountUsername,
                "Username must not be null");
            role = accountRole;
            userId = Objects.requireNonNull(accountId,
                "User ID must not be null");
            balance = accountBalance;
            accessLevel = accountAccessLevel;
            email = accountEmail;
        }

        /** Updates the membership tier according to the balance. */
        private void updateTier() {
            if (balance > GOLD_THRESHOLD) {
                setTier("GOLD");
            } else if (balance > SILVER_THRESHOLD) {
                setTier("SILVER");
            }
        }

        /**
         * Checks whether the account has the administrator role.
         *
         * @return true if the account is an administrator
         */
        private boolean isAdmin() {
           return "ADMIN".equals(role);
        }

         /**
         * Checks whether the account has high-level access.
         *
         * @return true if the required access level is present
         */
        private boolean hasHighAccess() {
            return Objects.equals(accessLevel, HIGH_ACCESS_LEVEL);
        }

         /**
         * Checks the basic format of the account email address.
         *
         * @return true if the email passes the basic format check
         */
        private boolean hasValidEmail() {
            return email != null && email.matches(
                "[^\\s@]+@[^\\s@]+\\.[^\\s@]+");
        }

        /**
         * Returns the username.
         *
         * @return the username
         */
        public String getUsername() {
                        return username;
        }

        /**
         * Returns the account role.
         *
         * @return the account role
         */
        public String getRole() {
            return role;
        }

         /**
         * Returns the user identifier.
         *
         * @return the user identifier
         */
        public String getUserId() {
            return userId;
        }

        /**
         * Returns the account balance.
         *
         * @return the account balance
         */
        public double getBalance() {
            return balance;
        }

         /**
         * Returns the membership tier.
         *
         * @return the tier or null if no tier is assigned
         */
        public String getTier() {
            return tier;
        }

        /**
         * Updates the membership tier.
         *
         * @param newTier the new membership tier
         */
        public void setTier(final String newTier) {
            tier = newTier;
        }

        /**
         * Returns the access level.
         *
         * @return the account access level
         */
        public Integer getAccessLevel() {
            return accessLevel;
        }

        /**
         * Returns the email address.
         *
         * @return the email address
         */
        public String getEmail() {
            return email;
        }

        /**
         * Compares accounts using their user identifiers.
         *
         * @param other the object to compare
         * @return true if both accounts have the same identifier
         */
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) other;
            return userId.equals(that.userId);
        }

        /**
         * Returns the hash code of the account identifier.
         *
         * @return the hash code consistent with equals
         */
        @Override
        public int hashCode() {
            return userId.hashCode();
        }
    }

}
