import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "812601222";

    // Problem: constant name was not UPPER_SNAKE_CASE (max_login_attempts).
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Problem: magic numbers 5000, 1000, 500 and "ADMIN" were hard-coded.
    private static final double GOLD_THRESHOLD = 5000;
    private static final double SILVER_THRESHOLD = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;
    private static final String ADMIN_ROLE = "ADMIN";

    // Problem: field name was not camelCase (User_List).
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Problem: method/parameter names were not camelCase (process_UserData, config_Path).
    // Problem: long method doing many jobs, split into smaller methods.
    // Problem: unused variable Temp_Var removed.
    public void processUserData(UserAccount account, String configPath) {
        // Problem: account was used without a null check.
        Objects.requireNonNull(account, "account must not be null");

        assignTier(account);
        checkRoleAndAccess(account);
        validateEmail(account);
        readLogCount(configPath);

        userList.add(account);
    }

    private void assignTier(UserAccount account) {
        // Problem: if/else without braces.
        if (account.getBalance() > GOLD_THRESHOLD) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_THRESHOLD) {
            account.setTier("SILVER");
        }
    }

    private void checkRoleAndAccess(UserAccount account) {
        // Problem: Strings were compared with == (reference) instead of equals().
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Problem: Integer compared with == (Integer cache / NPE on null).
        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }
    }

    private void validateEmail(UserAccount account) {
        // Problem: getEmail() could be null, causing NullPointerException.
        String email = account.getEmail();
        if (email != null && email.contains("@")) {
            System.out.println("Valid email format.");
        }
    }

    private void readLogCount(String configPath) {
        // Problem: BufferedReader was never closed (resource leak).
        // Problem: generic Exception was caught instead of specific exceptions.
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            if (line == null) {
                System.out.println("Log file is empty.");
                return;
            }
            int count = Integer.parseInt(line.trim());
            System.out.println("Log count: " + count);
        } catch (IOException e) {
            System.out.println("Error reading log file.");
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number.");
        }
    }

    // Problem: returned the internal mutable list, exposing internal state.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    // Problem: returned null when the user was not found.
    public Optional<UserAccount> findUser(String username) {
        for (UserAccount u : userList) {
            if (Objects.equals(u.getUsername(), username)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        // Problem: fields that never change were not final.
        // Problem: name userID broke camelCase abbreviation rule, renamed to userId.
        private final String username;
        private final String role;
        private final String userId;
        private final double balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userId, double balance,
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

        public double getBalance() {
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

        // Problem: equals() was overridden without hashCode().
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
