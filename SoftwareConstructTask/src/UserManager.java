// Fix: Changed 'Import' to lowercase 'import' (Java keywords are case-sensitive).
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final int STUDENT_ID = 812131345;

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private static final BigDecimal GOLD_TIER_THRESHOLD = new BigDecimal("5000.0");
    private static final BigDecimal SILVER_TIER_THRESHOLD = new BigDecimal("1000.0");
    private static final int HIGH_ACCESS_LEVEL = 500;

    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser",
                "ADMIN",
                "u1",
                new BigDecimal("6000.0"),
                HIGH_ACCESS_LEVEL,
                "test@test.com"
        );

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    public void processUserData(UserAccount account, String configPath) {
        if (account == null) {
            System.err.println("Account cannot be null.");
            return;
        }


        if (account.getBalance() != null) {
            if (account.getBalance().compareTo(GOLD_TIER_THRESHOLD) > 0) {
                account.setTier("GOLD");
            } else if (account.getBalance().compareTo(SILVER_TIER_THRESHOLD) > 0) {
                account.setTier("SILVER");
            } else {
                account.setTier("STANDARD");
            }
        }

        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        if (Objects.equals(account.getAccessLevel(), HIGH_ACCESS_LEVEL)) {
            System.out.println("High level access granted.");
        }

        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        if (configPath != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
                String line = br.readLine();
                if (line != null) {
                    int count = Integer.parseInt(line.trim());
                    System.out.println("Log count: " + count);
                } else {
                    System.err.println("Config file is empty.");
                }
            } catch (IOException | NumberFormatException e) {
                System.err.println("Error reading log file: " + e.getMessage());
            }
        }

        userList.add(account);
    }

    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount u : userList) {
            // Fix (Java Pitfall): Used Objects.equals() to avoid NullPointerException.
            if (Objects.equals(u.getUsername(), username)) {
                return u;
            }
        }
        return null;
    }

    public int getStudentId() {
        return STUDENT_ID;
    }

    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }

    public static class UserAccount {
        private final String username;
        private final String role;
        private final String userId;
        private final BigDecimal balance;
        private String tier;
        private final Integer accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userId,
            BigDecimal balance, Integer accessLevel, String email) {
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

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            // Fix (Java Pitfall): Used Objects.equals() to prevent NullPointerException.
            return Objects.equals(userId, that.userId);
        }

        
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}