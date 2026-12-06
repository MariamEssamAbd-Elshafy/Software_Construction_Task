import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 * Architecture fix: Marked class final (DesignForExtension), extracted
 * UserAccount into its own file, and decomposed processUserData into
 * focused single-responsibility helper methods.
 */
public final class UserManager {

    /** Actual student ID assigned to this submission. */
    private static final String STUDENT_ID = "811959590";

    /*
     * Fix (Dead Code & ConstantName): Removed unused constant
     * 'max_login_attempts' (which also violated UPPER_SNAKE_CASE naming).
     */

    /** Balance threshold for GOLD tier (replaces magic number 5000). */
    private static final double GOLD_BALANCE_THRESHOLD = 5000.0;

    /** Balance threshold for SILVER tier (replaces magic number 1000). */
    private static final double SILVER_BALANCE_THRESHOLD = 1000.0;

    /** Required access level for high-privilege access (replaces 500). */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /** Sample initial balance used in main (replaces magic number 6000.0). */
    private static final double SAMPLE_BALANCE = 6000.0;

    /** Admin role constant used for null-safe content comparison. */
    private static final String ADMIN_ROLE = "ADMIN";

    /** Tier label for accounts exceeding the GOLD balance threshold. */
    private static final String TIER_GOLD = "GOLD";

    /** Tier label for accounts exceeding the SILVER balance threshold. */
    private static final String TIER_SILVER = "SILVER";

    /** Default tier label for remaining accounts. */
    private static final String TIER_STANDARD = "STANDARD";

    /**
     * Fix (MemberName): Renamed from 'User_List' to camelCase 'userList'.
     */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Entry point to demonstrate user processing.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser",
                ADMIN_ROLE,
                "u1",
                SAMPLE_BALANCE,
                HIGH_ACCESS_LEVEL,
                "test@test.com"
        );

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    /**
     * Processes a user account, logs its status, reads log count, and stores
     * unique accounts.
     * Fix (MethodName & ParameterName): Renamed 'process_UserData' to
     * 'processUserData' and 'config_Path' to 'configPath' (camelCase).
     *
     * @param account user account to process
     * @param configPath path to configuration/log file
     */
    public void processUserData(
            final UserAccount account, final String configPath) {
        // Fix (NullPointerException): Guard against null account input.
        if (account == null) {
            return;
        }

        /*
         * Fix (Dead Code & LocalVariableName): Removed unused local variable
         * 'Temp_Var' (which also violated camelCase naming).
         */

        assignTier(account);
        logAccountStatus(account);
        readLogCount(configPath);

        if (!userList.contains(account)) {
            userList.add(account);
        }
    }

    /**
     * Assigns an account tier based on balance thresholds.
     * Fix (NeedBraces & MagicNumber): Added '{}' braces, named constants,
     * and a default "STANDARD" tier when balance <= SILVER threshold.
     *
     * @param account target user account
     */
    private void assignTier(final UserAccount account) {
        if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
            account.setTier(TIER_GOLD);
        } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
            account.setTier(TIER_SILVER);
        } else {
            account.setTier(TIER_STANDARD);
        }
    }

    /**
     * Logs role, access level, and email format checks safely.
     *
     * @param account target user account
     */
    private void logAccountStatus(final UserAccount account) {
        // Fix (String comparison): Replaced '==' (reference equality) with
        // null-safe '.equals()' to compare String contents properly.
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Fix (Integer comparison & unboxing NPE): Replaced '== 500' with
        // '.equals()' on Integer to prevent NullPointerException on null and
        // avoid the Integer cache pitfall outside [-128, 127].
        if (Integer.valueOf(HIGH_ACCESS_LEVEL)
                .equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Fix (NullPointerException): Guarded against null email before check.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }
    }

    /**
     * Reads the log count from the configuration file safely.
     * Fix (Resource Leak, null readLine, broad catch):
     * 1. Checked configPath != null before opening the file.
     * 2. Used try-with-resources so BufferedReader is always closed.
     * 3. Checked line != null before Integer.parseInt(line.trim()).
     * 4. Caught specific IOException | NumberFormatException instead of
     *    swallowing generic Exception silently.
     *
     * @param configPath path to configuration/log file
     */
    private void readLogCount(final String configPath) {
        if (configPath == null) {
            return;
        }
        try (BufferedReader br = new BufferedReader(
                new FileReader(configPath))) {
            String line = br.readLine();
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println(
                    "Error reading log file: " + e.getMessage());
        }
    }

    /**
     * Returns an unmodifiable view of registered users.
     * Fix (Encapsulation): Returned Collections.unmodifiableList instead of
     * exposing the internal mutable list directly.
     *
     * @return unmodifiable list of user accounts
     */
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Finds a user account by username.
     * Fix (NullPointerException): Guarded null input and used Objects.equals.
     *
     * @param username target username
     * @return matching UserAccount, or null if not found
     */
    public UserAccount findUser(final String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount user : userList) {
            if (Objects.equals(user.getUsername(), username)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Returns the student ID associated with this submission.
     *
     * @return student ID string
     */
    public String getStudentId() {
        return STUDENT_ID;
    }
}
