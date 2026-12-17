
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    private static final String STUDENT_ID = "808602754";

    // Fixed: Applied Java camelCase naming convention.
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();

        UserAccount user = new UserAccount(
                "testUser", "ADMIN", "u1",
                6000.0, 500, "test@test.com"
        );

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    public void processUserData(UserAccount account, String configPath) {

        // Fixed: Prevented null account errors.
        Objects.requireNonNull(account, "Account cannot be null");

        if (account.getBalance() > 5000) {
            account.setTier("GOLD");
        } else if (account.getBalance() > 1000) {
            account.setTier("SILVER");
        }

        // Fixed: Used equals() instead of == for String comparison.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Fixed: Used null-safe Integer comparison.
        if (Integer.valueOf(500).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Fixed: Added null check for email.
        if (account.getEmail() != null
                && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Fixed: Used try-with-resources to close the file.
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(configPath))) {

            String line = reader.readLine();

            if (line != null) {
                int count = Integer.parseInt(line);
                System.out.println("Log count: " + count);
            } else {
                System.out.println("Config file is empty.");
            }

        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Invalid log count format.");
        }

        userList.add(account);
    }

    public List<UserAccount> getUsers() {

        // Fixed: Returned a defensive copy of the list.
        return new ArrayList<>(userList);
    }

    public UserAccount findUser(String username) {

        // Fixed: Prevented null username errors.
        if (username == null) {
            return null;
        }

        for (UserAccount user : userList) {
            if (username.equals(user.getUsername())) {
                return user;
            }
        }

        return null;
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {

        private final String username;
        private final String role;
        private final String userId;
        private final double balance;
        private final Integer accessLevel;
        private final String email;
        private String tier;

        public UserAccount(
                String username,
                String role,
                String userId,
                double balance,
                Integer accessLevel,
                String email) {

            // Fixed: Validated required fields.
            this.username = Objects.requireNonNull(username);
            this.role = Objects.requireNonNull(role);
            this.userId = Objects.requireNonNull(userId);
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
        public boolean equals(Object obj) {

            // Fixed: Improved equals() implementation.
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof UserAccount)) {
                return false;
            }

            UserAccount other = (UserAccount) obj;

            return userId.equals(other.userId);
        }

        @Override
        public int hashCode() {

            // Fixed: Added hashCode() consistent with equals().
            return Objects.hash(userId);
        }
    }
}
