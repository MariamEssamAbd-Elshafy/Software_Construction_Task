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
public class UserManager {

    /**
     * Fix (Student ID & JavadocVariable): Updated STUDENT_ID to the
     * student's actual ID and added a Javadoc comment.
     */
    private static final String STUDENT_ID = "812140929";

    /*
     * Fix (Dead Code & ConstantName): Removed unused constant
     * 'max_login_attempts' (previously dead code with snake_case naming).
     */

    /** Balance threshold for GOLD tier (replaces magic number 5000). */
    private static final double GOLD_BALANCE_THRESHOLD = 5000.0;

    /** Balance threshold for SILVER tier (replaces magic number 1000). */
    private static final double SILVER_BALANCE_THRESHOLD = 1000.0;

    /** Required access level for privileged access (replaces 500). */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /** Sample initial balance used in main (replaces magic number 6000.0). */
    private static final double SAMPLE_BALANCE = 6000.0;

    /**
     * Fix (MemberName & Immutability): Renamed from 'User_List' to
     * camelCase 'userList' and marked final.
     */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Entry point to demonstrate user processing.
     * Fix (FinalParameters & MagicNumber): Marked args final and extracted
     * sample constants.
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
                HIGH_ACCESS_LEVEL,
                "test@test.com"
        );

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    /**
     * Evaluates a user account, reads log count from config, and stores user.
     * Fix (MethodName, ParameterName & FinalParameters): Renamed
     * 'process_UserData' to 'processUserData', 'config_Path' to 'configPath',
     * and marked parameters final.
     *
     * @param account user account to process
     * @param configPath path to configuration/log file
     */
    public void processUserData(
            final UserAccount account,
            final String configPath) {
        // Fix (NullPointerException): Guard against null account input.
        if (account == null) {
            return;
        }

        // Fix (Dead Code & LocalVariableName): Removed unused variable
        // 'Temp_Var' (dead code with Pascal_Snake_Case naming).

        // Fix (NeedBraces & MagicNumber): Added '{}' braces, named constants,
        // and a default "STANDARD" tier when balance <= SILVER threshold.
        if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
            account.setTier("SILVER");
        } else {
            account.setTier("STANDARD");
        }

        // Fix (String comparison): Replaced '==' (reference comparison) with
        // null-safe '.equals()' to compare String contents properly.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Fix (Integer comparison & unboxing NPE): Replaced '== 500' with
        // '.equals()' on Integer to avoid NullPointerException on null and
        // the Integer caching pitfall outside [-128, 127].
        if (Integer.valueOf(HIGH_ACCESS_LEVEL)
                .equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Fix (NullPointerException): Added null check before calling contains.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Fix (Resource Leak, null readLine, broad catch):
        // 1. Used try-with-resources so BufferedReader is always closed.
        // 2. Checked configPath != null and line != null before parseInt.
        // 3. Caught specific IOException | NumberFormatException instead of
        //    swallowing all exceptions silently.
        if (configPath != null) {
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

        userList.add(account);
    }

    /**
     * Returns an unmodifiable view of registered users.
     * Fix (Encapsulation): Returned Collections.unmodifiableList instead of
     * exposing the mutable internal list directly.
     *
     * @return unmodifiable list of user accounts
     */
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Finds a user account by username.
     * Fix (NullPointerException & FinalParameters): Checked null username,
     * used Objects.equals, and marked parameter final.
     *
     * @param username target username
     * @return matching UserAccount, or null if not found
     */
    public UserAccount findUser(final String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount u : userList) {
            if (Objects.equals(u.getUsername(), username)) {
                return u;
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

    /**
     * Represents an individual user account.
     */
    public static class UserAccount {

        /** Account username (immutable after construction). */
        private final String username;

        /** User role (e.g., ADMIN; immutable after construction). */
        private final String role;

        /** Unique user identifier (immutable after construction). */
        private final String userID;

        /** Account monetary balance (immutable after construction). */
        private final double balance;

        /** Assigned membership tier. */
        private String tier;

        /** Numeric access level (immutable after construction). */
        private final Integer accessLevel;

        /** User email address (immutable after construction). */
        private final String email;

        /**
         * Creates a new UserAccount instance.
         * Fix (FinalParameters, HiddenField & LineLength): Marked parameters
         * final, renamed parameters so they do not hide fields, and wrapped
         * signature within 80 characters.
         *
         * @param initialUsername account username
         * @param initialRole user role
         * @param initialUserID unique user ID
         * @param initialBalance account balance
         * @param initialAccessLevel numeric access level
         * @param initialEmail user email address
         */
        public UserAccount(
                final String initialUsername,
                final String initialRole,
                final String initialUserID,
                final double initialBalance,
                final Integer initialAccessLevel,
                final String initialEmail) {
            this.username = initialUsername;
            this.role = initialRole;
            this.userID = initialUserID;
            this.balance = initialBalance;
            this.accessLevel = initialAccessLevel;
            this.email = initialEmail;
        }

        /** @return account username */
        public String getUsername() {
            return username;
        }

        /** @return user role */
        public String getRole() {
            return role;
        }

        /** @return unique user ID */
        public String getUserID() {
            return userID;
        }

        /** @return account balance */
        public double getBalance() {
            return balance;
        }

        /** @return assigned membership tier */
        public String getTier() {
            return tier;
        }

        /**
         * Updates the membership tier.
         * Fix (FinalParameters, HiddenField & LeftCurly): Marked parameter
         * final, renamed parameter to avoid hiding field, and formatted braces.
         *
         * @param newTier membership tier to assign
         */
        public void setTier(final String newTier) {
            this.tier = newTier;
        }

        /** @return numeric access level */
        public Integer getAccessLevel() {
            return accessLevel;
        }

        /** @return user email address */
        public String getEmail() {
            return email;
        }

        /**
         * Compares this account to another object based on userID.
         * Fix (NeedBraces, NullPointerException & FinalParameters): Added '{}'
         * braces, marked parameter final, and used Objects.equals to avoid NPE.
         *
         * @param o object to compare with
         * @return true if both represent the same userID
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
            return Objects.equals(userID, that.userID);
        }

        /**
         * Fix (EqualsHashCode): Added hashCode() consistent with equals()
         * so UserAccount works correctly in hash-based collections.
         *
         * @return hash code derived from userID
         */
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}
