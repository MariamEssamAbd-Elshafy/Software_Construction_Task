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
    private static final String STUDENT_ID = "812130941";

    // Problem: constant was named 'max_login_attempts' (breaks naming rules).
    // Fix: renamed to UPPER_SNAKE_CASE and exposed through a getter.
    /** Maximum number of login attempts allowed. */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers (5000, 1000, 500, 6000.0) hidden in the logic.
    // Fix: replaced them with named constants.
    /** Threshold for the GOLD account tier. */
    private static final double GOLD_THRESHOLD = 5000.0;

    /** Threshold for the SILVER account tier. */
    private static final double SILVER_THRESHOLD = 1000.0;

    /** Required access level for high-level access. */
    private static final int REQUIRED_ACCESS_LEVEL = 500;

    /** Sample account balance used by the main method. */
    private static final double SAMPLE_BALANCE = 6000.0;

    // Problem: field was named 'User_List' (breaks camelCase).
    // Fix: renamed to 'userList' and made it final.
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
                "test@test.com");

        System.out.println("Running code...");
        // Problem: 'process_UserData' broke Java naming conventions.
        // Fix: renamed to 'processUserData'.
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Problem: names 'process_UserData' and 'config_Path' broke camelCase.
    // Fix: renamed to 'processUserData' and 'configPath'.
    /**
     * Processes account data and reads the supplied configuration file.
     *
     * @param account account to process
     * @param configPath path of the configuration file
     */
    public void processUserData(final UserAccount account, final String configPath) {

        // Problem: 'Temp_Var' was an unused variable with a bad name.
        // Fix: removed it.

        // Problem: a null account caused a NullPointerException.
        // Fix: added a null check.
        if (account == null) {
            return;
        }

        // Problem: if/else without braces is error-prone, and the tier
        // stayed null when the balance was 1000 or less.
        // Fix: added braces and a default tier "BRONZE" (intentional behavior change).
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        } else {
            account.setTier("BRONZE");
        }

        // Problem: Strings were compared with '==' (compares references).
        // Fix: used a null-safe equals() with the literal first.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: Integer was compared with '==' (reference comparison, and it can be null).
        // Fix: used a null-safe equals() comparison.
        if (Integer.valueOf(REQUIRED_ACCESS_LEVEL).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Problem: email may be null (NullPointerException).
        // Fix: added a null check before calling contains().
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem: the reader was never closed (resource leak), the generic Exception
        // catch hid the real cause, and an empty file was ignored.
        // Fix: try-with-resources, specific exceptions, an explicit message for an
        // empty file, and trim() to ignore extra spaces.
        try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
            String line = reader.readLine();
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException exception) {
            System.out.println("Error reading log file: " + exception.getMessage());
        } catch (NumberFormatException exception) {
            System.out.println("Log file does not contain a valid number.");
        }

        userList.add(account);
    }

    /**
     * Returns a copy of the stored user accounts.
     *
     * @return a copy of the user list
     */
    public List<UserAccount> getUsers() {
        // Problem: returned the internal mutable list (broken encapsulation).
        // Fix: return a copy instead.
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
            // Problem: u.getUsername().equals(...) throws an NPE when a stored username is null.
            // Fix: Objects.equals() is null-safe.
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

        // Problem: fields never change after construction.
        // Fix: made them final (tier stays mutable because of setTier).

        /** Account username. */
        private final String username;

        /** Account role. */
        private final String role;

        // Problem: 'userID' has consecutive capital letters, which breaks the Google
        // naming style (MemberName / AbbreviationAsWordInName).
        // Fix: renamed to 'userId'.
        /** Unique account identifier. */
        private final String userId;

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
         * @param accountUserId unique account identifier
         * @param accountBalance account balance
         * @param accountAccessLevel account access level
         * @param accountEmail account email address
         */
        public UserAccount(
                final String accountUsername,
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
         * Returns the account role.
         *
         * @return account role
         */
        public String getRole() {
            return role;
        }

        // Problem: 'getUserID' has consecutive capital letters, which breaks the Google
        // naming style (AbbreviationAsWordInName and GoogleMethodName).
        // Fix: renamed to 'getUserId'.
        /**
         * Returns the unique account identifier.
         *
         * @return account identifier
         */
        public String getUserId() {
            return userId;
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
            // Problem: ifs without braces.
            // Fix: added braces.
            if (this == object) {
                return true;
            }

            if (!(object instanceof UserAccount)) {
                return false;
            }

            UserAccount other = (UserAccount) object;
            // Problem: userId.equals(...) throws an NPE if userId is null.
            // Fix: Objects.equals() is null-safe.
            return Objects.equals(userId, other.userId);
        }

        // Problem: equals() was overridden without hashCode(), which breaks HashMap and HashSet.
        // Fix: added hashCode() based on the same field.
        /**
         * Generates the hash code using the account identifier.
         *
         * @return account hash code
         */
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}