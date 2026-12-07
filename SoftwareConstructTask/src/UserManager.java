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

    // Replace this placeholder with your actual student ID before submitting.
    private static final String STUDENT_ID = "811979251";

    // Naming-style fix: constants use uppercase letters with underscores.
    private final List<UserAccount> userList = new ArrayList<>();س

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount(
                "testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    public void processUserData(UserAccount account, String configPath) {
        // Bug fix: reject a null account before trying to read its properties.
        if (account == null) {
            throw new IllegalArgumentException("User account must not be null.");
        }

        if (account.getBalance() > 5000) {
            account.setTier("GOLD");
        } else if (account.getBalance() > 1000) {
            account.setTier("SILVER");
        }

        // Bug fix: use equals() to compare String values, not == (references).
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // Bug fix: accessLevel is an Integer and may be null; equals() avoids unboxing NPE.
        if (Integer.valueOf(500).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // Bug fix: check for null before calling contains(). This is a basic format check only.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // Bug fix: handle an empty path and malformed/empty file content safely.
        if (configPath == null || configPath.trim().isEmpty()) {
            System.out.println("Error reading log file.");
        } else {
            // Bug fix: try-with-resources closes the reader even if reading/parsing fails.
            try (BufferedReader reader = new BufferedReader(new FileReader(configPath))) {
                String line = reader.readLine();
                if (line == null || line.trim().isEmpty()) {
                    throw new NumberFormatException("The log count is missing.");
                }

                int count = Integer.parseInt(line.trim());
                if (count < 0) {
                    throw new NumberFormatException("The log count cannot be negative.");
                }
                System.out.println("Log count: " + count);
            } catch (IOException | NumberFormatException e) {
                // Bug fix: catch only the expected file and number-format errors.
                System.out.println("Error reading log file.");
            }
        }

        userList.add(account);
    }

    public List<UserAccount> getUsers() {
        // Bug fix: return a read-only snapshot so callers cannot change the internal list.
        return Collections.unmodifiableList(new ArrayList<>(userList));
    }

    public UserAccount findUser(String username) {
        for (UserAccount user : userList) {
            // Bug fix: Objects.equals() safely handles a null search value.
            if (Objects.equals(user.getUsername(), username)) {
                return user;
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
        // Naming-style fix: use lower camel case for fields and methods.
        private final String userId;
        private double balance;
        private String tier;
        private Integer accessLevel;
        private String email;

        public UserAccount(
                String username,
                String role,
                String userId,
                double balance,
                Integer accessLevel,
                String email) {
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
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) other;
            // Bug fix: Objects.equals() avoids a NullPointerException for a null user ID.
            return Objects.equals(userId, that.userId);
        }

        @Override
        public int hashCode() {
            // Bug fix: equals() is overridden, so hashCode() must follow the same userId rule.
            return Objects.hash(userId);
        }
    }
}
