import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public final class UserManager {

    /** The actual student ID of the project owner. */
    private static final String STUDENT_ID = "811960207";

    /** Maximum number of login attempts allowed. */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    /** Threshold for the GOLD account tier. */
    private static final double GOLD_THRESHOLD = 5000.0;

    /** Threshold for the SILVER account tier. */
    private static final double SILVER_THRESHOLD = 1000.0;

    /** Required access level for high-level access. */
    private static final int REQUIRED_ACCESS_LEVEL = 500;

    /** Sample account balance used by the main method. */
    private static final double SAMPLE_BALANCE = 6000.0;

    /** Stores the user accounts managed by this class. */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Application entry point.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();

        UserAccount user = new UserAccount(
                "testUser",
                "ADMIN",
                "u1",
                SAMPLE_BALANCE,
                REQUIRED_ACCESS_LEVEL,
                "test@test.com"
        );

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    /**
     * Processes account data and reads the supplied configuration file.
     *
     * @param account account to process
     * @param configPath path of the configuration file
     */
    public void processUserData(
            final UserAccount account,
            final String configPath) {

        if (account == null) {
            return;
        }

        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }

        // Fixed String comparison: use equals() instead of ==.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Fixed Integer comparison to avoid reference comparison.
        if (Integer.valueOf(REQUIRED_ACCESS_LEVEL).equals(
                account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Added null checking before accessing the email.
        if (account.getEmail() != null
                && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Fixed resource handling with try-with-resources.
        // Replaced the broad Exception catch with specific exceptions.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(configPath))) {

            String line = reader.readLine();

            if (line != null) {
                int count = Integer.parseInt(line);
                System.out.println("Log count: " + count);
            }

        } catch (IOException | NumberFormatException exception) {
            System.out.println(
                    "Error reading log file: " + exception.getMessage()
            );
        }

        userList.add(account);
    }

    /**
     * Returns a copy of the stored user accounts.
     *
     * @return a copy of the user list
     */
    public List<UserAccount> getUsers() {
        // Fixed encapsulation: do not expose the original internal list.
        return new ArrayList<>(userList);
    }

    /**
     * Searches for a user by username.
     *
     * @param username username to search for
     * @return matching account, or null if not found
     */
    public UserAccount findUser(final String username) {
        for (UserAccount user : userList) {
            if (Objects.equals(user.getUsername(), username)) {
                return user;
            }
        }

        return null;
    }

    /**
     * Returns the student ID.
     *
     * @return student ID
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /**
     * Returns the maximum allowed login attempts.
     *
     * @return maximum login attempts
     */
    public static int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    /**
     * Represents a user account.
     */
    public static final class UserAccount {

        /** Account username. */
        private final String username;

        /** Account role. */
        private final String role;

        /** Unique account identifier. */
        private final String userID;

        /** Account balance. */
        private final double balance;

        /** Account membership tier. */
        private String tier;

        /** Account access level. */
        private final Integer accessLevel;

        /** Account email address. */
        private final String email;

        /**
         * Creates a user account.
         *
         * @param accountUsername account username
         * @param accountRole account role
         * @param accountUserID unique account identifier
         * @param accountBalance account balance
         * @param accountAccessLevel account access level
         * @param accountEmail account email address
         */
        public UserAccount(
                final String accountUsername,
                final String accountRole,
                final String accountUserID,
                final double accountBalance,
                final Integer accountAccessLevel,
                final String accountEmail) {

            this.username = accountUsername;
            this.role = accountRole;
            this.userID = accountUserID;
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
         * Returns the account role.
         *
         * @return account role
         */
        public String getRole() {
            return role;
        }

        /**
         * Returns the unique account identifier.
         *
         * @return account identifier
         */
        public String getUserID() {
            return userID;
        }

        /**
         * Returns the account balance.
         *
         * @return account balance
         */
        public double getBalance() {
            return balance;
        }

        /**
         * Returns the account tier.
         *
         * @return account tier
         */
        public String getTier() {
            return tier;
        }

        /**
         * Updates the account tier.
         *
         * @param newTier new account tier
         */
        public void setTier(final String newTier) {
            this.tier = newTier;
        }

        /**
         * Returns the account access level.
         *
         * @return access level
         */
        public Integer getAccessLevel() {
            return accessLevel;
        }

        /**
         * Returns the account email.
         *
         * @return email address
         */
        public String getEmail() {
            return email;
        }

        /**
         * Checks whether two accounts have the same identifier.
         *
         * @param object object to compare
         * @return true if both accounts have the same identifier
         */
        @Override
        public boolean equals(final Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof UserAccount)) {
                return false;
            }

            UserAccount other = (UserAccount) object;
            return Objects.equals(userID, other.userID);
        }

        /**
         * Generates the hash code using the account identifier.
         *
         * @return account hash code
         */
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}
