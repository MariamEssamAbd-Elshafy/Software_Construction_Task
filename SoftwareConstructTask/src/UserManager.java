import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {


    private static final String STUDENT_ID = "811963033";

    // FIX (naming): constants must be UPPER_SNAKE_CASE (was max_login_attempts).
    // Checkstyle: ConstantName warning.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // FIX (magic numbers): numbers with hidden meaning are now named constants.
    private static final BigDecimal GOLD_THRESHOLD = new BigDecimal("5000");
    private static final BigDecimal SILVER_THRESHOLD = new BigDecimal("1000");
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ROLE_ADMIN = "ADMIN";

    // FIX (naming): fields/variables must be lowerCamelCase (was User_List).
    // Checkstyle: MemberName warning.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", new BigDecimal("6000.0"), 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // FIX (naming): method names must be lowerCamelCase (was process_UserData),
    // and parameter names too (was config_Path). Checkstyle: MethodName / ParameterName.
    public void processUserData(UserAccount account, String configPath) {

        // FIX (dead code): "int Temp_Var = 0;" was never used and had a bad name -> removed.

        // FIX (missing braces): if/else without { } is error-prone (easy to add a line that is not really part of the if). Always use braces.
        // FIX (double for money): the balance is now BigDecimal and compared with compareTo.

        if (account.getBalance().compareTo(GOLD_THRESHOLD) > 0) {
            account.setTier("GOLD");
        } else if (account.getBalance().compareTo(SILVER_THRESHOLD) > 0) {
            account.setTier("SILVER");
        } else{
            // FIX (null state): tier stayed null for small balances -> NPE risk later.
            account.setTier("BASIC");
        }

        // FIX (string compared with ==): == compares references, not content, so it can
        // be false even for equal text. Use equals(), with the literal first (null-safe).
        if (ROLE_ADMIN.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }

        // FIX (null check): email could be null -> NullPointerException.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // FIX (resource leak): BufferedReader was never closed. try-with-resources
        // closes it automatically, even if an exception happens.
        // FIX (catching Exception / swallowing it): catch only the specific exceptions
        // and report the real reason instead of a vague message.
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))){
            String line = br.readLine();
            // FIX (null): readLine() returns null for an empty file -> parseInt would crash.
            if (line == null) {
                System.out.println("Error reading log file: file is empty.");
            } else {
                int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
             }
        } catch (IOException e) {
            System.out.println("Error reading log file." + e.getMessage());
        } catch (NumberFormatException e) {
        System.out.println("Error: log count is not a valid number.");
    }

        userList.add(account);
    }

    public List<UserAccount> getUsers() {
        // FIX (exposing internal state): returning the real list lets callers modify it
        // from outside. Return an unmodifiable view instead.
        return Collections.unmodifiableList(userList);
    }

    public Optional<UserAccount> findUser(String username) {
        // FIX (returning null): callers forget null checks -> NPE. Optional makes
        // "might not exist" explicit.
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
        private final String username;
        private final String role;
        private final String userId; // FIX (naming): was userID -> userId (abbreviation rule)
        private final BigDecimal balance; // FIX: double is inaccurate for money -> BigDecimal
        private String tier;
        private final int accessLevel; // FIX: Integer -> int (avoids null and == pitfalls)
        private final String email;

        public UserAccount(String username, String role, String userId, BigDecimal balance, int accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userId = userId;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserId() { return userId; }
        public BigDecimal getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public int getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof UserAccount)) return false;
            UserAccount that = (UserAccount) o;
            return userId.equals(that.userId);
        }

        // FIX (equals without hashCode): if two objects are equal they MUST have the same
        // hashCode, otherwise HashMap / HashSet break. Added hashCode using the same field.
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}