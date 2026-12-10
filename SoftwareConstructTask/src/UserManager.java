import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    // Problem: Placeholder student ID was used instead of the actual student ID.
    private static final String STUDENT_ID = "812530482";

    // Problem: Checkstyle ConstantNameCheck violation; constant was snake_case instead of UPPER_SNAKE_CASE.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: Magic numbers and string literals were hardcoded inside business logic instead of named constants.
    private static final double GOLD_BALANCE_THRESHOLD = 5000.0;
    private static final double SILVER_BALANCE_THRESHOLD = 1000.0;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String TIER_GOLD = "GOLD";
    private static final String TIER_SILVER = "SILVER";
    private static final String ROLE_ADMIN = "ADMIN";
    private static final String DEFAULT_CONFIG_PATH = "config.txt";

    // Problem: Checkstyle MemberNameCheck violation; field was Pascal_Snake_Case instead of camelCase.
    private final List<UserAccount> userList = new ArrayList<>();

    /**
     * Runs sample account processing and log reading.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser", ROLE_ADMIN, "u1", 6000.0, HIGH_ACCESS_LEVEL, "test@test.com");

        System.out.println("Running code...");
        // Problem: Checkstyle MethodNameCheck and ParameterNameCheck violations (snake_case names).
        manager.processUserData(user, DEFAULT_CONFIG_PATH);
        System.out.println("Code finished running.");
    }

    /**
     * Evaluates account tier, role, access level, and email, then reads the log count.
     *
     * @param account user account to process
     * @param configPath path to the configuration/log file
     */
    public void processUserData(final UserAccount account, final String configPath) {
        // Problem: Unused local variable ("Temp_Var") with non-camelCase name was dead/smelly code.
        // Removed unused tempVar.

        // Problem: Pitfall/Checkstyle issue - single-line if/else if lacked braces ({}) and used magic numbers.
        if (account.getBalance() > GOLD_BALANCE_THRESHOLD) {
            account.setTier(TIER_GOLD);
        } else if (account.getBalance() > SILVER_BALANCE_THRESHOLD) {
            account.setTier(TIER_SILVER);
        }

        // Problem: Java string comparison pitfall - using == compares object references instead of string values,
        // and calling equals on a potentially null getRole() could throw NullPointerException.
        if (ROLE_ADMIN.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: Magic number 500 was hardcoded directly in the condition.
        if (account.getAccessLevel() != null && account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // Problem: NullPointerException risk if getEmail() is null.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Problem: Resource leak & overly broad catch(Exception) - BufferedReader/FileReader were never closed,
        // and non-numeric file content could throw NumberFormatException without clear context.
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (Exception e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }

        userList.add(account);
    }

    /**
     * Returns all managed user accounts.
     *
     * @return list of user accounts
     */
    public List<UserAccount> getUsers() {
        return userList;
    }

    /**
     * Finds a user account by username.
     *
     * @param username target username
     * @return matching UserAccount or null if not found
     */
    public UserAccount findUser(final String username) {
        for (UserAccount u : userList) {
            // Problem: NullPointerException risk if u.getUsername() is null.
            if (Objects.equals(u.getUsername(), username)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Returns the student ID associated with this submission.
     *
     * @return student ID
     */
    public String getStudentId() {
        return STUDENT_ID;
    }

    /**
     * Represents an individual user account.
     */
    public static class UserAccount {
        private final String username;
        private final String role;
        private final String userID;
        private final double balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        /**
         * Creates a new UserAccount instance.
         *
         * @param username user login name
         * @param role user role
         * @param userID unique user identifier
         * @param balance account balance
         * @param accessLevel numeric access level
         * @param email user email address
         */
        public UserAccount(
                final String username,
                final String role,
                final String userID,
                final double balance,
                final Integer accessLevel,
                final String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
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

        public String getUserID() {
            return userID;
        }

        public double getBalance() {
            return balance;
        }

        public String getTier() {
            return tier;
        }

        public void setTier(final String tier) {
            this.tier = tier;
        }

        public Integer getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        // Problem: Overriding equals() without overriding hashCode() violates Java's general equals/hashCode contract.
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

        // Problem: Missing hashCode() implementation paired with custom equals().
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}
