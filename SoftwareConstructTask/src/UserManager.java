import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final Logger LOGGER =
            Logger.getLogger(UserManager.class.getName());

    private static final String STUDENT_ID = "811932249";

    // PROBLEM: constant was named max_login_attempts (breaks Java naming
    // convention, Checkstyle ConstantName warning).
    // FIX: renamed to UPPER_SNAKE_CASE.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // PROBLEM: magic numbers (5000, 1000, 500) were written directly inside
    // the code, so nobody knows what they mean.
    // FIX: moved them into named constants.
    private static final BigDecimal GOLD_BALANCE = new BigDecimal("5000");
    private static final BigDecimal SILVER_BALANCE = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;

    // PROBLEM: field was named User_List (breaks camelCase naming rule,
    // Checkstyle MemberName warning).
    // FIX: renamed to userList.
    private List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        // PROBLEM: balance was a double (see UserAccount).
        // FIX: pass a BigDecimal instead.
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1",
                new BigDecimal("6000.00"), 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // PROBLEM: method name process_UserData and parameter config_Path used
    // underscores (Checkstyle MethodName / ParameterName warnings).
    // FIX: renamed to processUserData and configPath (camelCase).
    public void processUserData(UserAccount account, String configPath) {

        // PROBLEM: unused variable Temp_Var (dead code + bad name).
        // FIX: removed it.

        // PROBLEM: no null check, a null account would crash with
        // NullPointerException later.
        // FIX: fail early with a clear message.
        Objects.requireNonNull(account, "account must not be null");

        // PROBLEM: if/else without braces is error-prone (easy to add a line
        // later that is NOT part of the if). Also balance is now BigDecimal,
        // so it is compared with compareTo, not with >.
        // FIX: added braces. Also gave a default tier so tier is never null.
        if (account.getBalance().compareTo(GOLD_BALANCE) > 0) {
            account.setTier("GOLD");
        } else if (account.getBalance().compareTo(SILVER_BALANCE) > 0) {
            account.setTier("SILVER");
        } else {
            account.setTier("BASIC");
        }

        // PROBLEM: Strings were compared with == (compares references, not
        // content, so it can be false even when the text is the same).
        // FIX: use equals(), with the constant first to avoid null problems.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // PROBLEM: accessLevel was an Integer object compared with ==.
        // Integer objects can be null (NullPointerException) and == on two
        // Integer objects compares references. Also 500 was a magic number.
        // FIX: accessLevel is now a primitive int and uses a named constant.
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // PROBLEM: getEmail() could be null, so contains() would throw
        // NullPointerException.
        // FIX: check for null first.
        String email = account.getEmail();
        if (email != null && email.contains("@")) {
            System.out.println("Valid email format.");
        }

        // PROBLEM 1: BufferedReader was never closed (resource leak).
        // PROBLEM 2: catch (Exception e) caught everything and hid the real
        // error. PROBLEM 3: readLine() can return null, and
        // Integer.parseInt(null) crashes.
        // FIX: try-with-resources closes the file automatically, catch only
        // the expected exceptions, log the real error, and check for null.
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            if (line != null) {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException | NumberFormatException e) {
            LOGGER.log(Level.WARNING,
                    "Error reading log file: " + configPath, e);
        }

        userList.add(account);
    }

    // PROBLEM: returned the internal list directly, so any outside code could
    // change or clear it (breaks encapsulation).
    // FIX: return a read-only view.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    // PROBLEM: returned null when the user was not found, so the caller can
    // forget to check and get a NullPointerException.
    // FIX: return Optional so the caller is forced to handle "not found".
    public Optional<UserAccount> findUser(String username) {
        for (UserAccount u : userList) {
            if (u.getUsername().equals(username)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private String username;
        private String role;

        private String userID;
        // PROBLEM: double is inexact for money (rounding errors).
        // FIX: use BigDecimal.
        private BigDecimal balance;
        private String tier;
        // PROBLEM: Integer wrapper can be null and is compared wrongly with ==.
        // FIX: use primitive int.
        private int accessLevel;
        private String email;

        public UserAccount(String username, String role, String userID,
                BigDecimal balance, int accessLevel, String email) {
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

        public BigDecimal getBalance() {
            return balance;
        }

        public String getTier() {
            return tier;
        }

        public void setTier(String tier) {
            this.tier = tier;
        }

        public int getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            // PROBLEM: userID.equals() crashes if userID is null.
            // FIX: Objects.equals() is null-safe.
            return Objects.equals(userID, that.userID);
        }

        // PROBLEM: equals() was overridden without hashCode(). Equal objects
        // must have equal hash codes or HashMap/HashSet will break.
        // FIX: added hashCode() based on the same field as equals().
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}
