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

    private static final String STUDENT_ID = "811979352";

    // Fixed naming convention to UPPER_CASE for constant
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // Changed variable name to camelCase
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // Fixed method and parameter names to follow camelCase
    public void processUserData(UserAccount account, String configPath) {
        // Added null check to avoid NullPointerException
        if (account == null) {
            return;
        }

        // Removed unused variable Temp_Var

        // Added braces for if-else blocks
        if (account.getBalance() > 5000) {
            account.setTier("GOLD");
        } else if (account.getBalance() > 1000) {
            account.setTier("SILVER");
        }

        // Used .equals() instead of == for String comparison
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Used .equals() instead of == because 500 is outside Integer cache range
        if (Integer.valueOf(500).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Checked for null before calling .contains()
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Used try-with-resources to close BufferedReader and prevent resource leak
        if (configPath != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
                String line = br.readLine();
                if (line != null) {
                    int count = Integer.parseInt(line.trim());
                    System.out.println("Log count: " + count);
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Error reading log file.");
            }
        }

        userList.add(account);
    }

    // Returned unmodifiable list so internal list cannot be modified from outside
    public List<UserAccount> getUsers() {
        return Collections.unmodifiableList(userList);
    }

    public UserAccount findUser(String username) {
        if (username == null) {
            return null;
        }
        for (UserAccount u : userList) {
            // Used Objects.equals to avoid NullPointerException if username is null
            if (Objects.equals(u.getUsername(), username)) {
                return u;
            }
        }
        return null;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private String username;
        private String role;
        // Fixed naming style from userID to userId
        private String userId;
        private double balance;
        private String tier;
        private Integer accessLevel;
        private String email;

        public UserAccount(String username, String role, String userId, double balance, Integer accessLevel, String email) {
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

        // Fixed getter name to match userId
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

        // Used Objects.equals to avoid NullPointerException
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

        // Overrode hashCode because equals was overridden
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}