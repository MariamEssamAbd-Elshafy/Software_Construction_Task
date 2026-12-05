package SoftwareConstructTask.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "812087656";

    // Fixed FieldNamingConventions & UnusedPrivateField: removed unused 'max_login_attempts'
    // (bad constant naming and dead code) and renamed 'User_List' to camelCase 'userList'.
    private final List<UserAccount> userList;

    // Fixed AtLeastOneConstructor & UnnecessaryConstructor (PMD code style):
    // added explicit constructor that initializes userList.
    public UserManager() {
        this.userList = new ArrayList<>();
    }

    public static void main(final String[] args) {
        final UserManager manager = new UserManager();
        final UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Fixed Long Method : extracted account checks and log file reading into focused helper methods.
    // Fixed Feature Envy : delegated tier assignment and account checks to UserAccount.
    public void processUserData(final UserAccount account, final String configPath) {
        // Fixed Precondition Checking / Fail Fast (Week 4): validate inputs before processing.
        Objects.requireNonNull(account, "account must not be null");
        if (configPath == null || configPath.isBlank()) {
            throw new IllegalArgumentException("configPath must not be null or blank");
        }

        account.assignTier();
        logAccountChecks(account);
        readLogCount(configPath);
        userList.add(account);
    }

    private void logAccountChecks(final UserAccount account) {
        if (account.isAdmin()) {
            System.out.println("Admin logged in.");
        }
        if (account.hasHighAccess()) {
            System.out.println("High level access granted.");
        }
        if (account.hasValidEmail()) {
            System.out.println("Valid email format.");
        }
    }

    private void readLogCount(final String configPath) {
        // Fixed Resource Leak  & CloseResource/RelianceOnDefaultCharset/AvoidFileStream (PMD):
        // use try-with-resources with Files.newBufferedReader and explicit UTF-8 charset.
        try (BufferedReader reader = Files.newBufferedReader(Path.of(configPath), StandardCharsets.UTF_8)) {
            final String line = reader.readLine();
            if (line == null) {
                System.out.println("Log file is empty.");
            } else {
                final int count = Integer.parseInt(line.trim());
                System.out.println("Log count: " + count);
            }
        } catch (IOException | NumberFormatException exception) {
            // Fixed AvoidCatchingGenericException (PMD design): catch specific exceptions instead of generic Exception.
            System.out.println("Error reading log file: " + exception.getMessage());
        }
    }

    // Fixed Mutable Objects / Encapsulation : return an unmodifiable defensive copy
    // so external callers cannot mutate the internal userList.
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(new ArrayList<>(userList));
    }

    // Fixed Avoid Returning Null : return Optional<UserAccount> instead of null.
    // Fixed NPE risk: handle null username safely using Objects.equals.
    public Optional<UserAccount> findUser(final String username) {
        Optional<UserAccount> matchedAccount = Optional.empty();
        if (username != null) {
            for (final UserAccount account : userList) {
                if (Objects.equals(account.getUsername(), username)) {
                    matchedAccount = Optional.of(account);
                    break;
                }
            }
        }
        return matchedAccount;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    // Fixed DataClass (PMD design) & Feature Envy : moved account-specific behavior into UserAccount.
    public static class UserAccount {
        // Fixed ImmutableField (PMD design): fields that do not change after construction are marked final.
        private final String username;
        private final String role;

        // Fixed camelCase naming: renamed 'userID' to 'userId'.
        private final String userId;
        private final double balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        public UserAccount(final String username, final String role, final String userId,
                final double balance, final Integer accessLevel, final String email) {
            // Fixed Precondition Checking / Fail Fast : validate required identity fields and non-negative balance.
            this.username = Objects.requireNonNull(username, "username must not be null");
            this.role = role;
            this.userId = Objects.requireNonNull(userId, "userId must not be null");
            if (balance < 0) {
                throw new IllegalArgumentException("balance must not be negative");
            }
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
            this.tier = "STANDARD";
        }

        /**
         * Assigns the account tier based on current balance (moved from UserManager to fix Feature Envy).
         */
        public void assignTier() {
            if (balance > 5000) {
                tier = "GOLD";
            } else if (balance > 1000) {
                tier = "SILVER";
            } else {
                tier = "STANDARD";
            }
        }

        public boolean isAdmin() {
            // Fixed String Comparison  & UseEqualsToCompareStrings (PMD):
            // use null-safe .equals() instead of '==' reference equality.
            return "ADMIN".equals(role);
        }

        public boolean hasHighAccess() {
            // Fixed Autoboxing / Integer Cache Pitfall  & CompareObjectsWithEquals (PMD):
            // 500 is outside [-128, 127] cache, and unboxing null Integer throws NPE; use Objects.equals().
            return Objects.equals(accessLevel, 500);
        }

        public boolean hasValidEmail() {
            // Fixed NPE Pitfall : check email for null before calling contains("@").
            return email != null && email.contains("@");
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

        public void setTier(final String tier) {
            this.tier = tier;
        }

        public Integer getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        // Fixed ShortVariable ('o' -> 'other'), ControlStatementBraces, OnlyOneReturn, and ConfusingTernary.
        @Override
        public boolean equals(final Object other) {
            final boolean isEqual;
            if (this == other) {
                isEqual = true;
            } else if (other instanceof UserAccount) {
                final UserAccount that = (UserAccount) other;
                // Fixed NPE-safe comparison using Objects.equals.
                isEqual = Objects.equals(userId, that.userId);
            } else {
                isEqual = false;
            }
            return isEqual;
        }

        // Fixed Equals & hashCode Contract  & OverrideBothEqualsAndHashcode (PMD):
        // overriding equals() requires overriding hashCode() consistently.
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}