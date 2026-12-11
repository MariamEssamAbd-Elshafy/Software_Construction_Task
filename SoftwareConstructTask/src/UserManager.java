import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Manages user accounts, access levels, and system logs. */
public class UserManager {

    private static final String STUDENT_ID = "812575098";
    private final List<UserAccount> users = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    public void processUserData(UserAccount account, String configPath) {
        // The original method dereferenced the account without defining null input behavior.
        Objects.requireNonNull(account, "account");

        if (account.getBalance() > 5000) {
            account.setTier("GOLD");
        } else if (account.getBalance() > 1000) {
            account.setTier("SILVER");
        }

        // The original code used == for strings, which compares object identity.
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // The receiver Integer is non-null, so equals safely returns false for a null access level without unboxing.
        if (Integer.valueOf(500).equals(account.getAccessLevel())) {
            System.out.println("High level access granted.");
        }

        // The original code dereferenced email directly and failed when it was null.
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        // try-with-resources closes the file, and the specific catch preserves useful diagnostics.
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(configPath))) {
            String line = reader.readLine();
            int count = Integer.parseInt(line);
            System.out.println("Log count: " + count);
        } catch (IOException | NumberFormatException exception) {
            System.err.println("Could not read a valid log count from " + configPath + ": "
                    + exception.getMessage());
        }

        users.add(account);
    }

    public List<UserAccount> getUsers() {
        // Returning the internal list allowed callers to mutate manager state unexpectedly.
        return Collections.unmodifiableList(new ArrayList<>(users));
    }

    public UserAccount findUser(String username) {
        for (UserAccount user : users) {
            // Null-safe comparison avoids an exception if stored or searched usernames are null.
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
        // Account identity and profile values were mutable despite having no update operations.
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

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserId() { return userId; }
        public double getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public Integer getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof UserAccount)) {
                return false;
            }
            UserAccount other = (UserAccount) object;
            return Objects.equals(userId, other.userId);
        }

        // equals was overridden without hashCode, breaking hash-based collections.
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
