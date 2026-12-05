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

    /** Actual student ID assigned to this submission. */
    private static final String STUDENT_ID = "811959590";

    /**
     * Fix (ConstantName): Renamed from 'max_login_attempts' to
     * UPPER_SNAKE_CASE to follow Java constant naming conventions.
     */
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    /** Balance threshold for GOLD tier (replaces magic number 5000). */
    private static final double GOLD_BALANCE_THRESHOLD = 5000.0;

    /** Balance threshold for SILVER tier (replaces magic number 1000). */
    private static final double SILVER_BALANCE_THRESHOLD = 1000.0;

    /** Required access level for privileged access (replaces 500). */
    private static final int HIGH_ACCESS_LEVEL = 500;

    /** Sample initial balance used in main (replaces magic number 6000.0). */
    private static final double SAMPLE_BALANCE = 6000.0;

    /**
     * Fix (MemberName): Renamed from 'User_List' to camelCase 'userList'.
     */
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Entry point to demonstrate user processing.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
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
     * Fix (MethodName & ParameterName): Renamed 'process_UserData' to
     * 'processUserData' and 'config_Path' to 'configPath' (camelCase).
     *
     * @param account user account to process
     * @param configPath path to configuration/log file
     */
    public void processUserData(UserAccount account, String configPath) {
        // Fix (NullPointerException): Guard against null account input.
        if (account == null) {
            return;
        }

        // Fix (LocalVariableName): Renamed from 'Temp_Var' to camelCase.
        int tempVar = 0;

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
     * Fix (NullPointerException): Used Objects.equals to handle null safely.
     *
     * @param username target username
     * @return matching UserAccount, or null if not found
     */
    public UserAccount findUser(String username) {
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

        /** Account username. */
        private String username;

        /** User role (e.g., ADMIN). */
        private String role;

        /** Unique user identifier. */
        private String userID;

        /** Account monetary balance. */
        private double balance;

        /** Assigned membership tier. */
        private String tier;

        /** Numeric access level. */
        private Integer accessLevel;

        /** User email address. */
        private String email;

        /**
         * Creates a new UserAccount instance.
         *
         * @param username account username
         * @param role user role
         * @param userID unique user ID
         * @param balance account balance
         * @param accessLevel numeric access level
         * @param email user email address
         */
        public UserAccount(
                String username,
                String role,
                String userID,
                double balance,
                Integer accessLevel,
                String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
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

        /** @param tier membership tier to assign */
        public void setTier(String tier) {
            this.tier = tier;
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
         * Fix (NeedBraces & NullPointerException): Added '{}' braces and
         * used Objects.equals to avoid NPE when userID is null.
         *
         * @param o object to compare with
         * @return true if both represent the same userID
         */
        @Override
        public boolean equals(Object o) {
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
