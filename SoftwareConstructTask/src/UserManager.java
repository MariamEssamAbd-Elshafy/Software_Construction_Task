import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    // FIX: STUDENT_ID was a placeholder ("123245657"); replaced with my real student ID.
    private static final String STUDENT_ID = "806152324";

    // FIX (naming): constant "max_login_attempts" -> MAX_LOGIN_ATTEMPTS
    // (constants must be UPPER_SNAKE_CASE - Checkstyle ConstantName).
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // FIX (smell - magic numbers): 5000, 1000 and 500 were hard-coded inside the logic.
    // They are now named constants so their meaning is clear and they are changed in one place.
    // FIX (pitfall - double for money): balances are compared as BigDecimal, not double,
    // because double cannot represent decimal amounts exactly (e.g. 0.1 + 0.2 != 0.3).
    private static final BigDecimal GOLD_THRESHOLD = new BigDecimal("5000");
    private static final BigDecimal SILVER_THRESHOLD = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ADMIN_ROLE = "ADMIN";

    // FIX (naming): field "User_List" -> userList (camelCase - Checkstyle MemberName).
    // FIX (smell): field made final, the reference is never reassigned.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", ADMIN_ROLE, "u1",
                new BigDecimal("6000.0"), 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // FIX (naming): method "process_UserData" -> processUserData and parameter
    // "config_Path" -> configPath (camelCase - Checkstyle MethodName / ParameterName).
    public void processUserData(UserAccount account, String configPath) {
        // FIX (pitfall): a null account caused a NullPointerException on the first getter call.
        if (account == null) {
            throw new IllegalArgumentException("account must not be null");
        }

        // FIX (naming + smell): local variable "Temp_Var" violated camelCase AND was never used
        // (dead code), so it was removed completely.

        // FIX (smell): if/else without braces is error-prone (adding a line later breaks the logic).
        // FIX (bug): accounts with balance <= 1000 were left with tier = null; they now get "STANDARD".
        // FIX (pitfall): BigDecimal compared with compareTo(), not with > on doubles.
        if (account.getBalance().compareTo(GOLD_THRESHOLD) > 0) {
            account.setTier("GOLD");
        } else if (account.getBalance().compareTo(SILVER_THRESHOLD) > 0) {
            account.setTier("SILVER");
        } else {
            account.setTier("STANDARD");
        }

        // FIX (pitfall): Strings were compared with == which compares references, not content.
        // A role built at runtime (e.g. read from a file) would never match. Use equals(),
        // with the constant first so a null role does not throw NullPointerException.
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // FIX (pitfall - Integer caching): accessLevel is an Integer object. "== 500" compares
        // references, and Java only caches Integer values from -128 to 127, so 500 == 500
        // returned false. Compare the values with equals() (also null-safe this way).
        if (Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // FIX (pitfall): getEmail() could be null -> NullPointerException on contains().
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // FIX (pitfall - resource leak): the BufferedReader was never closed.
        // try-with-resources now closes it automatically, even when an exception is thrown.
        // FIX (pitfall): FileReader used the platform default charset; the file is now read as UTF-8.
        // FIX (smell): "catch (Exception e)" swallowed every error (even programming bugs) and
        // hid the reason. Now only the expected exceptions are caught and the cause is printed.
        // FIX (pitfall): readLine() returns null for an empty file -> parseInt(null) failed;
        // the null case is now handled explicitly.
        try (BufferedReader br = Files.newBufferedReader(Paths.get(configPath), StandardCharsets.UTF_8)) {
            String line = br.readLine();
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number: " + e.getMessage());
        }

        userList.add(account);
    }

    // FIX (smell - exposing internal state): the internal mutable list was returned directly,
    // so any caller could add/remove users from outside. Return a read-only view instead.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    // FIX (smell): returning null forces every caller to remember a null check
    // (NullPointerException risk). Optional makes "user not found" explicit.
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

    public static int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    // FIX (smell): class made final - it is not designed to be subclassed and it overrides equals().
    public static final class UserAccount {
        // FIX (smell): fields that never change after construction are now final (immutability).
        private final String username;
        private final String role;

        // FIX (naming): "userID" -> userId (abbreviations written as normal words - Checkstyle
        // AbbreviationAsWordInName). Getter renamed getUserID() -> getUserId().
        private final String userId;
        private final BigDecimal balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userId, BigDecimal balance,
                           Integer accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userId = userId;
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

        public String getUserId() {
            return userId;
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

        public Integer getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        // FIX (pitfall): userID.equals(...) threw NullPointerException when userId was null;
        // Objects.equals() is null-safe.
        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            return Objects.equals(userId, that.userId);
        }

        // FIX (pitfall): equals() was overridden WITHOUT hashCode(). Two equal accounts then had
        // different hash codes, which breaks HashMap / HashSet (duplicates, failed lookups).
        @Override
        public int hashCode() {
            return Objects.hashCode(userId);
        }
    }
}
